package com.social.social.media.service.PostService;

import com.social.social.media.Model.Post;
import com.social.social.media.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostImpl implements PostInt {

    @Autowired
    private PostRepository postRepository;

    @Override
    public List<Post> getPosts() {

        return postRepository.findAll();
    }

}
