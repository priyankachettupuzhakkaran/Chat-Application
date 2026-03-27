package com.priyanka.wasup.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Entity
public class ChatRoomMember {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@ManyToOne 
	private ChatRoom room;
	@ManyToOne
	private User user;
	public ChatRoomMember(ChatRoom room, User user) {
		super();
		
		this.room = room;
		this.user = user;
	}
	public ChatRoomMember() {
		super();
	}
	public int getId() {
		return id;
	}
	public ChatRoom getRoom() {
		return room;
	}
	public User getUser() {
		return user;
	}
	

}
