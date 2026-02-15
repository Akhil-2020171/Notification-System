package com.akhilsharma.notification.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.akhilsharma.notification.dto.NotificationRequestDto;
import com.akhilsharma.notification.proto.NotificationRequest;
// Temporarily disabled due to compile-custom being disabled in pom.xml (Windows file locking issue)
// import com.akhilsharma.notification.proto.NotificationServiceGrpc;

// import net.devh.boot.grpc.client.inject.GrpcClient;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    // @GrpcClient("notification-service")
    // private NotificationServiceGrpc.NotificationServiceBlockingStub notificationStub;

    @PostMapping
    public String sendNotification(@RequestBody NotificationRequestDto dto) {

        NotificationRequest request =
                NotificationRequest.newBuilder()
                        .setType(dto.getType())
                        .setMessage(dto.getMessage())
                        .build();

        // NotificationResponse response =
        //         notificationStub.sendNotification(request);

        return "Notification received: " + request.getMessage();
    }
}
