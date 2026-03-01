package com.grocery.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.grocery.data.model.ChatMessage;
import java.util.List;

@Dao
public interface ChatMessageDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ChatMessage message);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ChatMessage> messages);

    @Query("SELECT * FROM chat_messages WHERE roomId = :roomId ORDER BY timestamp ASC")
    LiveData<List<ChatMessage>> getByRoom(String roomId);

    @Query("UPDATE chat_messages SET isRead = 1 WHERE roomId = :roomId")
    void markRoomAsRead(String roomId);

    @Query("SELECT COUNT(*) FROM chat_messages WHERE isRead = 0")
    LiveData<Integer> getUnreadCount();

    @Query("DELETE FROM chat_messages WHERE roomId = :roomId")
    void deleteRoom(String roomId);
}
