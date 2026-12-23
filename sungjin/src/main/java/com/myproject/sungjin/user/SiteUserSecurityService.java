package com.myproject.sungjin.user;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service                                     //로그인할 때 사용자의 정보를 조회해서 Spring Security에 전달하는 역할
public class SiteUserSecurityService implements UserDetailsService{

    private final SiteUserRepository siteUserRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<SiteUser> _siteUser = this.siteUserRepository.findByUsername(username);
        if (_siteUser.isEmpty()) {
            throw new UsernameNotFoundException("사용자를 찾을 수 없습니다.");
        }
        SiteUser siteUser = _siteUser.get();
        List<GrantedAuthority> authorities = new ArrayList<>();
        if ("admin".equals(username)) {
            authorities.add(new SimpleGrantedAuthority(SiteUserRole.ADMIN.getValue()));
        } else {
            authorities.add(new SimpleGrantedAuthority(SiteUserRole.USER.getValue()));
        }
        return new User(siteUser.getUsername(), siteUser.getPassword(), authorities);
    }

}

// 사용자 로그인 요청

// Spring Security

// loadUserByUsername() 호출

// UserDetailsService 구현체

// DB에서 사용자 조회

// UserDetails 반환

// 아이디 + 암호화된 비밀번호 + 권한 목록

// Spring Security 인증 처리

//       요소	                             역할
// UserDetailsService	    DB에서 사용자 정보를 조회하는 인터페이스
// loadUserByUsername()	    사용자 조회 메서드
// UserDetails	            Spring Security에 전달할 사용자 정보
// GrantedAuthority	        권한을 표현하는 인터페이스
// SimpleGrantedAuthority	실제 권한 객체를 생성하는 클래스
// List	                    사용자가 가진 권한들을 저장하는 컬렉션