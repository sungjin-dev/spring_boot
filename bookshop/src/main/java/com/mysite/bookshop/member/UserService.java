package com.mysite.bookshop.member;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mysite.bookshop.DataNotFoundException;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; 

    public SiteUser create(String memberId, String memberName, String memberGender, 
        String phoneNo, String email, String address, LocalDate memberBirth, 
        String password) {
        SiteUser siteUser = new SiteUser();
        siteUser.setMemberId(memberId);
        siteUser.setMemberName(memberName);
        siteUser.setMemberGender(memberGender);
        siteUser.setAddress(address);
        siteUser.setEmail(email);
        siteUser.setJoinDate(LocalDateTime.now());
        siteUser.setMemberBirth(memberBirth);
        siteUser.setPhoneNo(phoneNo);
        siteUser.setPassword(passwordEncoder.encode(password));
        this.userRepository.save(siteUser);
        return siteUser;
    }

    public SiteUser getUser(String memberId) {
        Optional<SiteUser> siteUser = this.userRepository.findByMemberId(memberId);
        if (siteUser.isPresent()) {
            return siteUser.get();
        } else {
            throw new DataNotFoundException("siteUser not found");
        }
    }
}
