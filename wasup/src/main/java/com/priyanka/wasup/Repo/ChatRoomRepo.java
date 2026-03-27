package com.priyanka.wasup.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.priyanka.wasup.Entity.ChatRoom;

public interface ChatRoomRepo extends JpaRepository<ChatRoom, Integer> {

}
