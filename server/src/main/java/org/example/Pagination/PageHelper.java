package org.example.Pagination;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public final class PageHelper {
    private PageHelper() {}

    public static Pageable toPageable(int page, int size) {
        return PageRequest.of(page - 1, size, Sort.by("id"));
    }

    public static Pageable toPageable(int page, int size, Sort sort) {
        return PageRequest.of(page - 1, size, sort);
    }
}
