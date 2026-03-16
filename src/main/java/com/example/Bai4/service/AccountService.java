package com.example.Bai4.service;

import com.example.Bai4.model.Account;
import com.example.Bai4.model.Role;
import com.example.Bai4.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class AccountService implements UserDetailsService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Account account = accountRepository
                .findByLoginName(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new User(
                account.getLoginName(),
                account.getPassword(),
                account.getRoles()
                        .stream()
                        .map(Role::getName)
                        .map(SimpleGrantedAuthority::new)
                        .collect(Collectors.toList())
        );
    }
}