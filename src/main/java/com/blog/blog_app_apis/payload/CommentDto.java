package com.blog.blog_app_apis.payload;

import com.blog.blog_app_apis.entities.Post;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CommentDto {

    private int id;

    private String content;

}
