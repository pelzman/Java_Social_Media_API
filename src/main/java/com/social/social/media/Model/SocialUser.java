package com.social.social.media.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.*;

@Entity
@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Service
public class SocialUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;
    private String username;
    private String password;

    @Version
    private Integer version;


     @OneToOne(mappedBy = "socialUser", cascade = {CascadeType.PERSIST, CascadeType.MERGE})

    private SocialProfile socialProfile;

    @OneToMany(mappedBy = "socialUser", cascade = CascadeType.ALL)

    private List<Post> posts = new ArrayList<>();

    @ManyToMany(fetch = FetchType.EAGER)

    @JoinTable(
            name ="user_group",
            joinColumns = @JoinColumn(name ="user_id"),
            inverseJoinColumns = @JoinColumn(name= "group_id")
    )
    private Set<SocialGroup> groups = new HashSet<>();


    @Override
    public int hashCode(){
        return Objects.hash(id);
    }

    public void setSocialProfile(SocialProfile socialProfile){
        //setting back-reference , telling the profile its owner
        // with this we can access the user from the profile by calling profile.getSocialUser()


        socialProfile.setSocialUser(this);

        // forward-reference, this set the incoming object to the current profile object
        this.socialProfile = socialProfile;



   }


}


