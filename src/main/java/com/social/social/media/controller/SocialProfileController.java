package com.social.social.media.controller;

import com.social.social.media.Model.SocialProfile;
import com.social.social.media.service.ProfileService.SocialProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class SocialProfileController {

    @Autowired
    private SocialProfileService socialProfileService;
    @GetMapping("/public/profile")
    public SocialProfile getProfile(){
        return null;
    }
}
