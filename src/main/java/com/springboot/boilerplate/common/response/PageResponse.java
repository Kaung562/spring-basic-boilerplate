package com.springboot.boilerplate.common.response;


import com.springboot.boilerplate.common.dto.PaginationDto;
import lombok.*;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class PageResponse<T> implements Serializable {
    private PageElement page;
    private List<T> content;

    @Builder
    public PageResponse(PageElement page, List<T> content) {
        this.page = page;
        this.content = content;
    }

    public static <T> PageResponse<T> empty(PaginationDto paginationDto) {
        PageElement pageElement = new PageElement();
        pageElement.setPageSize(paginationDto.getSize());
        pageElement.setPageNumber(paginationDto.getPage() + 1);
        pageElement.setTotalElements(0);
        pageElement.setTotalPages(0L);

        return new PageResponse<>(pageElement, Collections.emptyList());
    }

    public static <T> PageResponse<T> empty() {
        PageElement pageElement = new PageElement();
        pageElement.setPageSize(0);
        pageElement.setPageNumber(0);
        pageElement.setTotalElements(0);
        pageElement.setTotalPages(0L);

        return new PageResponse<>(pageElement, Collections.emptyList());
    }

}
