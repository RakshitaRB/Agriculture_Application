package com.agriculture.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agriculture.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification , Integer> {

}
