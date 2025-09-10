package com.social.social.media.controller;

import com.social.social.media.Model.SocialUser;
import com.social.social.media.service.UserService.SocialUserImp;
import com.social.social.media.service.UserService.SocialUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class SocialUserController {

    @Autowired
    private SocialUserService socialUserService;
@GetMapping("/social/users")
    public ResponseEntity<List<SocialUser>> getAllUsers(){
       return new ResponseEntity<>(socialUserService.getAllUsers(), HttpStatus.OK);
   }
@PostMapping("/social/users")
    public ResponseEntity<SocialUser> createUser( @RequestBody SocialUser socialUser){
   return new ResponseEntity<>(socialUserService.createUser(socialUser), HttpStatus.CREATED);
    }

    @DeleteMapping("/social/users/{userId}")
    public ResponseEntity<String>deleteUser(@PathVariable Long userId){
       socialUserService.deleteUser(userId);
     return new  ResponseEntity<String>("User deleted successfully", HttpStatus.OK);
    }

}
