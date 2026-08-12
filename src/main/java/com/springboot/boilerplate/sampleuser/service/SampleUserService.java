package com.springboot.boilerplate.sampleuser.service;

import com.springboot.boilerplate.common.repo.SampleUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class SampleUserService {

    private final SampleUserRepository simpleUserRepository;

}
