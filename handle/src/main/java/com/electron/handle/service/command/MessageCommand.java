package com.electron.handle.service.command;

import com.electron.domain.Chat;
import com.electron.domain.Message;
import com.electron.handle.dto.ChatMessageRequest;

public interface MessageCommand {

    Message createMessageDomain(String userId, ChatMessageRequest payload);

    void assignChatToMessage(Message message, Chat chat);
}
