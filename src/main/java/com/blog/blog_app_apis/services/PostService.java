package com.blog.blog_app_apis.services;

import com.blog.blog_app_apis.entities.Post;
import com.blog.blog_app_apis.payload.PostDto;
import com.blog.blog_app_apis.payload.PostResponse;

import java.util.List;

public interface PostService {

    // create
    PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);

    // update
    PostDto updatePost(PostDto postDto, Integer postId);

    //delete
    void deletePost(Integer postId);

    // get all posts
    PostResponse getAllPost(Integer pageNumber, Integer pageSize, String sortBy, String sortDir);

    // get single post
    PostDto getPostById(Integer postId);

    // get all post by category
    List<PostDto> getPostsByCategory(Integer categoryId);

    // get all posts by user
    List<PostDto> getPostsByUser(Integer userId);

    // search posts
    List<PostDto> searchPost(String keyword);

}
