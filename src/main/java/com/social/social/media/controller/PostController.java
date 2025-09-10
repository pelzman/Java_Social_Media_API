package com.social.social.media.controller;

import com.social.social.media.Model.Post;
import com.social.social.media.service.PostService.PostImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class PostController {

    @Autowired
    private PostImpl postImpl;

    @GetMapping("/social/posts")

    public ResponseEntity<List<Post>> getPosts() {
       return new ResponseEntity<>(postImpl.getPosts(), HttpStatus.OK);
    }
}
