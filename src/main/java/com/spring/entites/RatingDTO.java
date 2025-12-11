package com.spring.entites;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RatingDTO {
    private Long id;
    private Integer stars;
    private Long productId;
    private String productName;
    private Long userId;
    private String username;
    private String userPictureBase64;
    private LocalDateTime createdAt;
}
