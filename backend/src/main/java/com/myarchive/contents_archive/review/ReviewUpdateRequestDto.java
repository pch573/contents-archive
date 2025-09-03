package com.myarchive.contents_archive.review;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ReviewUpdateRequestDto {
    private String reviewTitle;
    private String reviewText;
    private double rating;
    private boolean isSpoiler;
    private boolean isPublic;
}
