package com.picpay.service;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.picpay.client.NotificationClient;
import com.picpay.domain.entity.Transfer;

@Service
public class NotificationService {

	private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);
	
	public final NotificationClient notificationClient;
	
	public NotificationService(NotificationClient notificationClient) {
		this.notificationClient = notificationClient;
	}

	public void sendNotification(Transfer transfer) {
		try {
			notificationClient.sendNotification(transfer);
		}catch (Exception e) {
			logger.error("Error while sending notification ", e);
		}
	}
	
}
