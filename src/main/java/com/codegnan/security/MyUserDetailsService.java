package com.codegnan.security;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.codegnan.entity.User;
import com.codegnan.repo.UserRepo;
@Service
public class MyUserDetailsService implements UserDetailsService {
   private final UserRepo repo;
	public MyUserDetailsService(UserRepo repo) {
		this.repo = repo;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		User user = repo.findByUsername(username);

		if (user == null)
			throw new UsernameNotFoundException("User not found");

		return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
				user.getRoles().stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList()));
	}
}
