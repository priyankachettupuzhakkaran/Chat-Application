package com.priyanka.wasup.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.priyanka.wasup.Entity.ChatMessage;
import com.priyanka.wasup.Entity.ChatRoom;
import com.priyanka.wasup.Entity.User;
import com.priyanka.wasup.Repo.ChatMessageRepo;
import com.priyanka.wasup.Repo.ChatRoomRepo;
import com.priyanka.wasup.dto.ChatMessageDto;
@Service
public class MessageService {
	@Autowired
	private ChatRoomRepo roomRepo;
	@Autowired
	private ChatMessageRepo messageRepo; 
	public ChatMessage save(ChatMessageDto dto, User sender) {
		ChatMessage message = new ChatMessage();
		message.setContent(dto.getContent());
		ChatRoom room = roomRepo.findById(dto.getRoomId()).orElseThrow();
		message.setRoom(room);
		message.setSender(sender);
		ChatMessage saved = messageRepo.save(message);
		System.out.println(saved);
		return saved;
		
	}

}
