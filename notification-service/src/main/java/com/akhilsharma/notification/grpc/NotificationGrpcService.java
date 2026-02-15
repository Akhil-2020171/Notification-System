package com.akhilsharma.notification.grpc;

import com.akhilsharma.notification.proto.NotificationRequest;
import com.akhilsharma.notification.proto.NotificationResponse;
// Temporarily disabled due to compile-custom being disabled in pom.xml (Windows file locking issue)
// import com.akhilsharma.notification.proto.NotificationServiceGrpc;

// @GrpcService
public class NotificationGrpcService {
        // extends NotificationServiceGrpc.NotificationServiceImplBase {

    // @Override
    public void sendNotification(
            NotificationRequest request,
            io.grpc.stub.StreamObserver<NotificationResponse> responseObserver) {

        // Simulate processing using current proto fields
        System.out.println("Sending notification of type: " + request.getType());

        NotificationResponse response = NotificationResponse.newBuilder()
                .setMessage("Received: " + request.getMessage())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
