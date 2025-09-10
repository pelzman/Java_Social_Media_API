package com.social.social.media.repository;

import com.social.social.media.Model.SocialUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface SocialUserRepository extends JpaRepository<SocialUser, Long> {
    
}
