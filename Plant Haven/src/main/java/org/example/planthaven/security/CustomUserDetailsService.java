//package org.example.planthaven.security;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class CustomUserDetailsService implements UserDetailsService {
//
//    // TODO: Inject UserRepository after anh tạo entity User & Repo
//    // private final UserRepository userRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//
//        // TODO: Replace with database logic
//        // Example:
//        // var user = userRepository.findByEmail(username)
//        //        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//        // Tạm thời trả user cứng để không bị lỗi auth
//        return User.builder()
//                .username(username)
//                .password("{noop}123456")  // no encryption
//                .roles("USER")
//                .build();
//    }
//}
