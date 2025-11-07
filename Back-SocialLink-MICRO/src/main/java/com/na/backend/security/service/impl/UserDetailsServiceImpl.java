package com.na.backend.security.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.na.backend.message.BaseMessage;
import com.na.backend.security.repository.LoginRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private LoginRepository loginRepository;

    @Override
    public UserDetails loadUserByUsername(String input) throws UsernameNotFoundException {

        System.out.print(input);

        return loginRepository.findByUsername(input)
                .or(() -> loginRepository.findByCorreo(input))
                .or(() -> loginRepository.findByTelefono(input))
                .orElseThrow(() ->
                        new UsernameNotFoundException(BaseMessage.USUARIO_NO_ENCONTRADO.getMensaje()));
    }
}
