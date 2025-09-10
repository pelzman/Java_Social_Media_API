package com.social.social.media.service.UserService;


import com.social.social.media.Model.SocialUser;

import java.util.List;

public interface SocialUserService {
    List<SocialUser> getAllUsers();
    SocialUser createUser(SocialUser socialUser);

    void deleteUser(Long id);
}
