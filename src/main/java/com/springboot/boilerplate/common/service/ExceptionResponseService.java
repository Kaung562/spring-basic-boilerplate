package com.springboot.boilerplate.common.service;


import com.springboot.boilerplate.common.dto.ErrorResponseDto;
import com.springboot.boilerplate.common.error.CustomException;
import com.springboot.boilerplate.common.error.ErrorCode;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExceptionResponseService {
    private final MessageSource messageSource;
    private final ObjectMapper objectMapper;

    /**
     * ErrorResponseDto
     */
    public ErrorResponseDto createErrorResponse(ErrorCode errorCode) {
        return new ErrorResponseDto(
                errorCode.getCode(),
                messageSource.getMessage(errorCode.getMessageKey(), null, LocaleContextHolder.getLocale()),
                errorCode.getStatus().value()
        );
    }

    /**
     * ErrorResponseDto
     */
    public ErrorResponseDto createErrorResponse(ErrorCode errorCode, String message) {
        return new ErrorResponseDto(
                errorCode.getCode(),
                message,
                errorCode.getStatus().value()
        );
    }

    /**
     * AccessDeniedException
     */
    public void logAccessDenied(String requestMethod, String requestURI) {
        log.error("Access denied for request: {} {}", requestMethod, requestURI);

        // 현재 인증된 사용자 정보 및 권한 로깅
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            String username = authentication.getName();
            List<String> authorities = authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toList());

            log.error("Access denied for user '{}' with authorities: {}", username, authorities);

            // 사용자 주체(Principal) 객체의 상세 정보 로깅
            Object principal = authentication.getPrincipal();
            log.error("User principal type: {}", principal.getClass().getName());
            log.error("User principal details: {}", principal);

            // toString 메서드를 통한 상세 정보 출력
            if (principal != null) {
                log.error("User principal toString: {}", principal);
                // 추가 정보가 있다면 JSON으로 변환하여 출력
                try {
                    log.error("User principal JSON: {}", objectMapper.writeValueAsString(principal));
                } catch (Exception e) {
                    log.error("Failed to convert principal to JSON: {}", e.getMessage());
                }
            }
        } else {
            log.error("Access denied for unauthenticated request");
        }
    }

    /**
     * AuthenticationException
     */
    public void writeAuthenticationErrorResponse(HttpServletResponse response,
                                                 String requestMethod, String requestURI,
                                                 AuthenticationException exception) throws IOException {
        log.error("Authentication failed for request: {} {}", requestMethod, requestURI);
        log.error("Authentication exception details: {}", exception.getMessage());

        ErrorResponseDto errorResponse = createErrorResponse(ErrorCode.UNAUTHORIZED);
        writeErrorResponse(response, errorResponse, HttpStatus.UNAUTHORIZED);
    }

    /**
     * AccessDeniedException
     */
    public void writeAccessDeniedErrorResponse(HttpServletResponse response,
                                               String requestMethod, String requestURI,
                                               AccessDeniedException exception) throws IOException {
        logAccessDenied(requestMethod, requestURI);

        ErrorResponseDto errorResponse = createErrorResponse(ErrorCode.FORBIDDEN);
        writeErrorResponse(response, errorResponse, HttpStatus.FORBIDDEN);
    }

    /**
     * CustomException
     */
    public void writeCustomErrorResponse(HttpServletResponse response,
                                         String requestMethod, String requestURI,
                                         CustomException exception) throws IOException {

        String message = messageSource.getMessage(
                exception.getMessageKey(),
                exception.getArgs(),
                LocaleContextHolder.getLocale()
        );

        ErrorResponseDto errorResponse = new ErrorResponseDto(
                exception.getErrorCode(),
                message,
                exception.getStatus()
        );

        HttpStatus status = HttpStatus.valueOf(exception.getStatus());
        writeErrorResponse(response, errorResponse, status);
    }

    /**
     * Generic Exception
     */
    public void writeGenericErrorResponse(HttpServletResponse response,
                                          String requestMethod, String requestURI,
                                          Exception exception) throws IOException {
        log.error("Unexpected error for request: {} {}", requestMethod, requestURI);
        log.error("Exception details: {}", exception.getMessage(), exception);

        ErrorResponseDto errorResponse = createErrorResponse(ErrorCode.INTERNAL_SERVER_ERROR);
        writeErrorResponse(response, errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * CustomException
     */
    public ResponseEntity<ErrorResponseDto> handleCustomException(CustomException e) {
        String message = messageSource.getMessage(
                e.getMessageKey(),
                e.getArgs(),
                LocaleContextHolder.getLocale()
        );

        ErrorResponseDto response = createErrorResponse(
                ErrorCode.valueOf(e.getErrorCode()), message
        );
        return ResponseEntity.status(e.getStatus()).body(response);
    }

    /**
     * NoResourceFoundException
     */
    public ResponseEntity<ErrorResponseDto> handleNoResourceFoundException(NoResourceFoundException e) {
        log.error("Resource not found: ", e);

        String message = messageSource.getMessage(
                "error.not.found",
                null,
                LocaleContextHolder.getLocale()
        );

        ErrorResponseDto response = createErrorResponse(ErrorCode.NOT_FOUND, message);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    /**
     * AccessDeniedException
     */
    public ResponseEntity<ErrorResponseDto> handleAccessDeniedException(AccessDeniedException exception) {
        // 현재 인증된 사용자 정보 가져오기
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null) {
            String username = authentication.getName();
            List<String> authorities = authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toList());

            log.error("Access denied for user '{}' with authorities: {}. Error: {}",
                    username, authorities, exception.getMessage());

            // 사용자 주체(Principal) 객체 로깅 - 상세 정보 출력
            Object principal = authentication.getPrincipal();
            log.error("User principal type: {}", principal.getClass().getName());
            log.error("User principal details: {}", principal);

            // 필드별 더 자세한 정보 출력
            if (principal != null) {
                log.error("User principal toString: {}", principal);
            }
        } else {
            log.error("Access denied for unauthenticated request. Error: {}", exception.getMessage());
        }

        ErrorResponseDto response = createErrorResponse(ErrorCode.FORBIDDEN);
        return ResponseEntity.status(ErrorCode.FORBIDDEN.getStatus()).body(response);
    }

    /**
     * Generic Exception 처리 (컨트롤러용)
     */
    public ResponseEntity<ErrorResponseDto> handleGenericException(Exception e) {
        log.error("Unhandled exception occurred: ", e);

        ErrorResponseDto response = createErrorResponse(ErrorCode.INTERNAL_SERVER_ERROR);
        return ResponseEntity.status(ErrorCode.INTERNAL_SERVER_ERROR.getStatus()).body(response);
    }

    /**
     * MethodArgumentNotValidException 처리 (컨트롤러용)
     */
    public ResponseEntity<ErrorResponseDto> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();

        String message = fieldErrors.stream()
                .map(error -> {
                    String defaultMessage = error.getDefaultMessage();
                    // defaultMessage가 메시지 키 형식인지 확인 ('{}'로 시작하고 끝나는지)
                    if (defaultMessage.startsWith("{") && defaultMessage.endsWith("}")) {
                        // 중괄호 제거하고 메시지 키 추출
                        String messageKey = defaultMessage.substring(1, defaultMessage.length() - 1);
                        try {
                            // 메시지 소스에서 메시지 조회 시도
                            return messageSource.getMessage(
                                    messageKey,
                                    null,
                                    LocaleContextHolder.getLocale()
                            );
                        } catch (Exception ex) {
                            // 메시지 키에 해당하는 메시지가 없을 경우 기본 메시지 반환
                            log.warn("Message key '{}' not found in message source", messageKey);
                            return messageSource.getMessage(
                                    "error.invalid.input",
                                    null,
                                    LocaleContextHolder.getLocale()
                            );
                        }
                    } else {
                        // 메시지 키 형식이 아니면 defaultMessage 그대로 사용
                        return defaultMessage;
                    }
                })
                .collect(Collectors.joining(", "));

        ErrorResponseDto response = createErrorResponse(ErrorCode.INVALID_INPUT_VALUE, message);
        return ResponseEntity.status(ErrorCode.INVALID_INPUT_VALUE.getStatus()).body(response);
    }

    /**
     * IllegalArgumentException
     */
    public ResponseEntity<ErrorResponseDto> handleIllegalArgumentException(IllegalArgumentException e) {
        String message = e.getMessage(); // or extract message key if localized

        ErrorResponseDto response = createErrorResponse(ErrorCode.INVALID_INPUT_VALUE, message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    /**
     * AuthenticationCredentialsNotFoundException
     */
    public ResponseEntity<Map<String, Object>> handleAuthenticationCredentialsNotFoundException(AuthenticationCredentialsNotFoundException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("error", "Unauthorized");
        body.put("message", ex.getMessage());
        body.put("status", HttpStatus.UNAUTHORIZED.value());
        return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
    }

    /**
     * HttpServletResponse
     */
    public void writeErrorResponse(HttpServletResponse response, ErrorResponseDto errorResponse, HttpStatus status) throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
    }
}