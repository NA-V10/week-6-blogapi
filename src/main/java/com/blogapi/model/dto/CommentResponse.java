package com.blogapi.model.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class CommentResponse {
    private Long id;
    private String content;
    private String author;
    private Long postId;
    private LocalDateTime createdAt;
}
