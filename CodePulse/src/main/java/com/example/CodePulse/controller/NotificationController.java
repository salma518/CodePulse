package com.example.CodePulse.controller;

import com.example.CodePulse.dto.NotificationResponse;
import com.example.CodePulse.entity.Notification;
import com.example.CodePulse.repository.NotificationRepository;
import com.example.CodePulse.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

//    private final NotificationRepository notificationRepository;
    private final NotificationService notificationService;

//    @GetMapping
//    public List<Notification> getAllNotifications() {
//        return notificationRepository.findAll();
//    }

    @GetMapping("/my")
    public Page<NotificationResponse> myNotifications(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size

    ) {

        return notificationService.getMyNotifications(
                page -1,
                size
        );

    }

    @GetMapping("/count")
    public long countUnread(){
        return notificationService.getUnreadCount();
    }

    @PutMapping("/{id}/read")
    public void read(@PathVariable Long id){
        System.out.println(">>>>>>>>>READ: " + id);

        notificationService.markAsRead(id);

    }

    @PutMapping("/read-all")
    public void readAll(){

        notificationService.markAllAsRead();

    }

}