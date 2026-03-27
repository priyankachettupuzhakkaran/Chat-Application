package com.priyanka.wasup.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
@Entity
public class ChatMessage {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@ManyToOne
	private ChatRoom room;
	@ManyToOne
	private User sender;
	private String content;
	@CreationTimestamp
	private LocalDateTime timeStamp;
	public ChatMessage(ChatRoom room, User sender, String content) {
		super();
		
		this.room = room;
		this.sender = sender;
		this.content = content;
		
	}
	public ChatMessage() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public ChatRoom getRoom() {
		return room;
	}
	public void setRoom(ChatRoom room) {
		this.room = room;
	}
	public User getSender() {
		return sender;
	}
	public void setSender(User sender) {
		this.sender = sender;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}
	@Override
	public String toString() {
		return "ChatMessage [id=" + id + ", room=" + room + ", sender=" + sender + ", content=" + content
				+ ", timeStamp=" + timeStamp + "]";
	}

	
}
