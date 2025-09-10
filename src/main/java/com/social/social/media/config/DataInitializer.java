package com.social.social.media.config;

import com.social.social.media.Model.Post;
import com.social.social.media.Model.SocialGroup;
import com.social.social.media.Model.SocialProfile;
import com.social.social.media.Model.SocialUser;
import com.social.social.media.repository.PostRepository;
import com.social.social.media.repository.SocialGroupRepository;
import com.social.social.media.repository.SocialProfileRepository;
import com.social.social.media.repository.SocialUserRepository;
import com.social.social.media.service.UserService.SocialUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
//public class DataInitializer {
//    @Autowired
//    private SocialUserRepository socialUserRepository;
//    @Autowired
//    private SocialProfileRepository socialProfileRepository;
//    @Autowired
//    private SocialGroupRepository socialGroupRepository;
//    @Autowired
//    private PostRepository postRepository;
//    @Bean
//    public CommandLineRunner initializeData() {
//        return args -> {
//            //create user
//            SocialUser user1 = new SocialUser();
//            SocialUser user2 = new SocialUser();
//
//            user1.setUsername("SuperAdmin");
//            user1.setPassword("superadmin");
//            user2.setUsername("admin");
//            user2.setPassword("admin");
//
//
//            // save user to the database
//            socialUserRepository.save(user1);
//            socialUserRepository.save(user2);
//
//
//            // create profile
//
//            SocialProfile profile1 = new SocialProfile();
//            SocialProfile profile2 = new SocialProfile();
//
//
//            //setting values for the profile
//
//            profile1.setFirstName("John");
//            profile1.setLastName("Doe");
//            profile1.setEmail("example@gmal");
//            profile2.setFirstName("Jane");
//            profile2.setLastName("Doe");
//            profile2.setEmail("example1@gmal");
//
//      //Associating the profile
//            profile1.setUser(user1);
//            profile2.setUser(user2);
//
//            //save the profile to the database
//            socialProfileRepository.save(profile1);
//            socialProfileRepository.save(profile2);
//            //save the profile to the database
//
//           // create post
//
//            Post post1 = new Post();
//            Post post2 = new Post();
//
//            // Associate post to the user
//           post1.setSocialUser(user1);
//           post2.setSocialUser(user2);
//
//
//           //save post
//
//            postRepository.save(post1);
//            postRepository.save(post2);
//
//           // create group
//
//            SocialGroup group1 = new SocialGroup();
//            SocialGroup group2 = new SocialGroup();
//            SocialGroup group3 = new SocialGroup();
//
//            // save group
//            socialGroupRepository.save(group1);
//            socialGroupRepository.save(group2);
//            socialGroupRepository.save(group3);
//            //add user to the group
//
//            group1.getSocialUser().add(user1);
//            group1.getSocialUser().add(user2);
//            group2.getSocialUser().add(user1);
//            group3.getSocialUser().add(user2);
//        };
//    }
//}

@Configuration
public class DataInitializer{

  private final SocialUserRepository socialUserRepository;
  private final SocialGroupRepository socialGroupRepository;
  private final SocialProfileRepository socialProfileRepository;
  private  final PostRepository postRepository;

  public DataInitializer(SocialUserRepository socialUserRepository, SocialGroupRepository socialGroupRepository, SocialProfileRepository socialProfileRepository, PostRepository postRepository) {
      this.socialUserRepository = socialUserRepository;
      this.socialGroupRepository = socialGroupRepository;
      this.socialProfileRepository = socialProfileRepository;
      this.postRepository = postRepository;

  }

    @Bean
    public CommandLineRunner initializeData(){
      // Create User
       return args ->{

           SocialUser User1 = new SocialUser();
           SocialUser User2 = new SocialUser();
           SocialUser User3 = new SocialUser();
            User1.setUsername("admin");
            User1.setPassword("adminPassword");
           User2.setUsername("superadmin");
           User2.setPassword("superadminPassword");
           User3.setUsername("supervisor");
           User3.setPassword("supervisorPassword");
           //save the user
           socialUserRepository.save(User1);
           socialUserRepository.save(User2);
           socialUserRepository.save(User3);


           //create some groups

           SocialGroup UserGroup1 = new SocialGroup();
           SocialGroup UserGroup2 = new SocialGroup();
           SocialGroup UserGroup3 = new SocialGroup();

           //Add user to the group
           UserGroup1.getSocialUsers().add(User1);
           UserGroup2.getSocialUsers().add(User1);
           UserGroup1.getSocialUsers().add(User2);
           UserGroup3.getSocialUsers().add(User1);
           UserGroup3.getSocialUsers().add(User3);


           //save the group
           socialGroupRepository.save(UserGroup1);
           socialGroupRepository.save(UserGroup2);
           socialGroupRepository.save(UserGroup3);

           // Associate User with group
           User1.getGroups().add(UserGroup1);
           User1.getGroups().add(UserGroup2);
           User2.getGroups().add(UserGroup2);
           User2.getGroups().add(UserGroup3);
           User3.getGroups().add(UserGroup3);

           socialUserRepository.save(User1);
           socialUserRepository.save(User2);
           socialUserRepository.save(User3);

           //Create Profile

          Post Post1 = new Post();
          Post Post2 = new Post();
          Post Post3 = new Post();

          User1.getPosts().add(Post1);
          User2.getPosts().add(Post2);
          User3.getPosts().add(Post3);


           //Associate User and post
           Post1.setSocialUser(User1);
           Post2.setSocialUser(User2);
           Post3.setSocialUser(User3);

           //save the post
           postRepository.save(Post1);
           postRepository.save(Post2);
           postRepository.save(Post3);


           //Create Social Profile

           SocialProfile UserProfile1 = new SocialProfile();
           SocialProfile UserProfile2 = new SocialProfile();
           SocialProfile UserProfile3 = new SocialProfile();

           UserProfile1.setEmail("admin1@gmail.com");
           UserProfile2.setEmail("admin@2gmail.com");
           UserProfile3.setEmail("admin3@gmail.com");

           UserProfile1.setFirstName("Akani");
           UserProfile1.setLastName("AJanlekoko");
           UserProfile2.setFirstName("Pelumi");
           UserProfile2.setLastName("AJanlekoko");

           UserProfile3.setFirstName("Alewi");
           UserProfile3.setLastName("AJanlekoko");
           // Associate the profile to user

          UserProfile1.setSocialUser(User1);
          UserProfile2.setSocialUser(User2);
          UserProfile3.setSocialUser(User3);

           //Save the Profile
           socialProfileRepository.save(UserProfile1);
           socialProfileRepository.save(UserProfile2);
           socialProfileRepository.save(UserProfile3);

           //FETCH
           System.out.println("FETCHING SOCIAL USER");
           socialUserRepository.findById(1L);

       } ;

    }

}
