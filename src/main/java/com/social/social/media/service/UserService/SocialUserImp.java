package com.social.social.media.service.UserService;

import com.social.social.media.Model.SocialUser;
import com.social.social.media.repository.SocialUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class SocialUserImp  implements SocialUserService {
   @Autowired
  private  SocialUserRepository socialUserRepository;

   @Override
   public List<SocialUser> getAllUsers(){
       return socialUserRepository.findAll();
   }
    @Override
    public SocialUser createUser(SocialUser socialUser) {
        return  socialUserRepository.save(socialUser);
    }

    @Override
    public void  deleteUser( Long id){
       SocialUser socialUser = socialUserRepository.findById(id)
               .orElseThrow(() -> new Error("User not found"));
       socialUserRepository.delete(socialUser);
    }
}
