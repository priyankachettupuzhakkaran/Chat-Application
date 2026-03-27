package com.priyanka.wasup.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.priyanka.wasup.Entity.ChatMessage;

public interface ChatMessageRepo extends JpaRepository<ChatMessage, Integer>{

}
