package com.yahyacodes.controller;

import com.yahyacodes.jsonplaceholder.JsonPlaceHolderService;
import com.yahyacodes.post.Post;
import com.yahyacodes.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/posts")
public class PostController {
    private final PostService postService;
    private final JsonPlaceHolderService jsonPlaceHolderService;

    public PostController(PostService postService, JsonPlaceHolderService jsonPlaceHolderService) {
        this.postService = postService;
        this.jsonPlaceHolderService = jsonPlaceHolderService;
    }

/*   @GetMapping
//    public List<Post> getAllPosts() {
//        return postService.getAllPosts();
//    }
//
//    @GetMapping("{id}")
//    public Post getPostById(@PathVariable("id")Integer id){
//        return postService.getPostById(id);
//    }
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public void createPost(Post post){
//        postService.createPost(post);
//    }
//    @PutMapping("{id}")
//    public void updatePost(@PathVariable("id") Integer id, @RequestBody Post post){
//        postService.updatePost(post,id);
//    }
//    @DeleteMapping("{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    public void deletePost(@PathVariable("id") Integer id){
//        postService.deletePost(id);}
*/

    // using JSONPLACEHOLDER SERVICE WHICH USES   AN INTERFACE WITH EXCHANGE METHODS

    @GetMapping
    public List<Post> getAllPosts() {
        return jsonPlaceHolderService.getAllPosts();
    }

    @GetMapping("{id}")
    public Post getPostById(@PathVariable("id")Integer id){
        return jsonPlaceHolderService.getPostById(id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createPost(Post post){
        jsonPlaceHolderService.createPost(post);
    }
    @PutMapping("{id}")
    public void updatePost(@PathVariable("id") Integer id, @RequestBody Post post){
        jsonPlaceHolderService.updatePost(id, post);
    }
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePost(@PathVariable("id") Integer id){
        jsonPlaceHolderService.deletePost(id);
    }
}