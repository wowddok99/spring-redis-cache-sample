package com.example.spring_redis_cache_sample.dto;

import lombok.Builder;

import java.io.Serializable;

public record BoardDto() {

    @Builder
    public record BoardResponseDto(
            Long id,
            String title,
            String content,
            String author
    ) implements Serializable {}

    @Builder
    public record CreateBoardRequestDto(
            String title,
            String content,
            String author
    ) {}

    @Builder
    public record UpdateBoardRequestDto(
            String title,
            String content
    ) {}
}
