package com.akhilsharma.notification.dto;

import lombok.Data;

@Data
public class NotificationRequestDto {
    private String type;
    private String recipient;
    private String message;
}