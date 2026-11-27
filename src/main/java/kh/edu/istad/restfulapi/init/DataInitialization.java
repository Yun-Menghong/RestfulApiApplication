package kh.edu.istad.restfulapi.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.restfulapi.model.User;
import kh.edu.istad.restfulapi.repository.UserRepository;

public class DataInitialization {
    private static UserRepository userRepository ;

    @PostConstruct
     void init() {
        if (userRepository.count == 0) {
            User user = new User();
            user.setFullName("Administrator");
            user.setUsername("admin");
            user.setPassword("123");
            user.setIsActive(true);

            User user2 = new User();
            user2.setFullName("editor");
            user2.setUsername("editor");
            user2.setPassword("123");
            user2.setIsActive(true);
        }
    }
}
