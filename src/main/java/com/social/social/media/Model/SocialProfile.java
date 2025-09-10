package com.social.social.media.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SocialProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;
    private  String FirstName;
    private  String LastName;
    private  String Email;


     @OneToOne
     @JsonIgnore
     @JoinColumn(name= "user_id")
    private SocialUser socialUser;

  public void setSocialUser(SocialUser socialUser){
      this.socialUser = socialUser;
      // this check if the set profile of the user is not equal to the current profile, set the profile for the user
          //setting the instance of the current profile for the user
if(socialUser.getSocialProfile() != null){
    socialUser.setSocialProfile(this);
}

  }



}
