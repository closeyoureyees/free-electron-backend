package com.electron.handle.dto;

import com.electron.handle.enums.ChatType;
import lombok.Builder;

import java.time.Instant;

@Builder
public record ChatMessageRequest(String content, ChatType chatType, Instant createdAt) {
}
