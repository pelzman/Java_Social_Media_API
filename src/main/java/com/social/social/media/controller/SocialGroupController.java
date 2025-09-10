package com.social.social.media.controller;


import com.social.social.media.Model.SocialGroup;
import com.social.social.media.service.GroupService.SocialGroupInt;
import com.social.social.media.service.GroupService.SocialGroupImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class SocialGroupController  {

    //get the service
    @Autowired
    private SocialGroupImpl socialGroupImpl ;

    @GetMapping("/social/groups")
    public ResponseEntity<List<SocialGroup>> getSocialGroups() {

        return new ResponseEntity<>(socialGroupImpl.getSocialGroups(), HttpStatus.OK);
    }

}
