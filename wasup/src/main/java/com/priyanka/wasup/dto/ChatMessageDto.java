package com.priyanka.wasup.dto;

public class ChatMessageDto {
	private int roomId;
	private String content;
	private String receiver;
	public ChatMessageDto(int roomId, String content, String receiver) {
		super();
		this.roomId = roomId;
		this.content = content;
		this.receiver = receiver;
	}
	public ChatMessageDto() {
		super();
	}
	public int getRoomId() {
		return roomId;
	}
	public String getContent() {
		return content;
	}
	public String getReceiver() {
		return receiver;
	}
	

}
