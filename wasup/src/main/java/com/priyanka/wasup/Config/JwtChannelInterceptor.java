package com.priyanka.wasup.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.priyanka.wasup.Service.JwtService;
import com.priyanka.wasup.Service.MyUserDetailsService;
@Component
public class JwtChannelInterceptor implements ChannelInterceptor{
	@Autowired
	private JwtService jwtService;
	@Autowired
	private MyUserDetailsService myUserDetailsService;
	@Override
	public Message<?> preSend(Message<?> message, MessageChannel channel) {
		StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
		if(StompCommand.CONNECT.equals(accessor.getCommand())) {
			String token = accessor.getFirstNativeHeader("Authorization");
			System.out.println(token);
			if (token != null && token.startsWith("Bearer ")) {
				
				String username = jwtService.extractUsername(token.substring(7));
				
				UserDetails user = myUserDetailsService.loadUserByUsername(username);
				if (!jwtService.validateToken(token.substring(7), user)) {
					throw new RuntimeException("invalid token");
					
				}
				accessor.setUser(new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities()));
			}
		}
		return message;
		
	}

}
