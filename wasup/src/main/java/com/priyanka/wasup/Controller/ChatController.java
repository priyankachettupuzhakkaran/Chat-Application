package com.priyanka.wasup.Controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;

import com.priyanka.wasup.Entity.ChatMessage;
import com.priyanka.wasup.Entity.User;
import com.priyanka.wasup.Repo.UserRepo;
import com.priyanka.wasup.Service.MessageService;
import com.priyanka.wasup.dto.ChatMessageDto;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
@Controller
public class ChatController {
	@Autowired
	private SimpMessagingTemplate template;
	@Autowired
	private MessageService service;
	@Autowired
	private UserRepo userRepo;
	@MessageMapping("/chat")
	public void send(ChatMessageDto dto, Principal principal) {
		System.out.println("reaching controller");
		String sender = principal.getName();
		User sendPerson = userRepo.findByUsername(sender);
		ChatMessage message = service.save(dto, sendPerson);
		
		if (dto.getReceiver() != null) {
			template.convertAndSendToUser(dto.getReceiver(), "/queue/messages", message);
			template.convertAndSendToUser(sender, "/queue/messages", message);
		}
		else template.convertAndSend("/topic/chatroom/" + dto.getRoomId(),message);
	}
	

}
