package com.learn.spring_security.service;

import com.learn.spring_security.model.dto.UserDetailsImpl;
import com.learn.spring_security.model.entity.User;
import com.learn.spring_security.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MyUserDetailService implements UserDetailsService {
        private  final UserRepo repo ;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       User user= repo.findByUsername(username);
       if(user==null){
           System.out.println("User not found 404");
           throw new UsernameNotFoundException("User not found");
       }
        return new UserDetailsImpl(user);
    }
}
