package com.social.social.media.service.GroupService;


import com.social.social.media.Model.SocialGroup;
import com.social.social.media.repository.SocialGroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialGroupImpl implements SocialGroupInt {

    @Autowired
    private SocialGroupRepository socialGroupRepository;

    public List<SocialGroup> getSocialGroups() {
        return socialGroupRepository.findAll();
    }
}
