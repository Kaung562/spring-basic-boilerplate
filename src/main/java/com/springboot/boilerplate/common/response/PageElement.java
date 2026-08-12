package com.springboot.boilerplate.common.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class PageElement implements Serializable {
    private int pageSize;
    private int pageNumber;
    private int totalElements;
    private Long totalPages;
}
