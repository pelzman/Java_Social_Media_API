package com.social.social.media.repository;

import com.social.social.media.Model.SocialProfile;
import com.social.social.media.Model.SocialUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialProfileRepository extends JpaRepository<SocialProfile, Long> {
}
