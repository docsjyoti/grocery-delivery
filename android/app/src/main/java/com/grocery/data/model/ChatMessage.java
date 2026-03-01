package com.grocery.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;

@Entity(tableName = "chat_messages")
public class ChatMessage {

    @PrimaryKey
    @SerializedName("id")
    private Long id;

    @SerializedName("roomId")
    private String roomId;

    @SerializedName("senderId")
    private Long senderId;

    @SerializedName("senderName")
    private String senderName;

    @SerializedName("content")
    private String content;

    @SerializedName("type")
    private String type;   // TEXT | IMAGE | ORDER_UPDATE

    @SerializedName("timestamp")
    private String timestamp;

    @SerializedName("isRead")
    private Boolean isRead;

    public ChatMessage() {}

    public Long getId()                     { return id; }
    public void setId(Long id)              { this.id = id; }

    public String getRoomId()               { return roomId; }
    public void setRoomId(String roomId)    { this.roomId = roomId; }

    public Long getSenderId()               { return senderId; }
    public void setSenderId(Long s)         { this.senderId = s; }

    public String getSenderName()           { return senderName; }
    public void setSenderName(String n)     { this.senderName = n; }

    public String getContent()              { return content; }
    public void setContent(String c)        { this.content = c; }

    public String getType()                 { return type; }
    public void setType(String type)        { this.type = type; }

    public String getTimestamp()            { return timestamp; }
    public void setTimestamp(String t)      { this.timestamp = t; }

    public Boolean getRead()                { return isRead; }
    public void setRead(Boolean read)       { isRead = read; }
}
