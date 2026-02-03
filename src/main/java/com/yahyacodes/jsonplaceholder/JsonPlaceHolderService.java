package com.yahyacodes.jsonplaceholder;

import com.yahyacodes.post.Post;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.springframework.web.service.annotation.PutExchange;

import java.util.List;


public interface JsonPlaceHolderService {

    @GetExchange("/posts")
   List<Post> getAllPosts();

    @GetExchange("/posts/{id}")
     Post getPostById(@PathVariable("id")Integer id);
    @PostExchange("/posts")
    @ResponseStatus(HttpStatus.CREATED)
     void createPost(Post post);
    @PutExchange("/posts/{id}")
    public void updatePost(@PathVariable("id") Integer id, @RequestBody Post post);

    @DeleteExchange("/posts/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePost(@PathVariable("id") Integer id);
}
