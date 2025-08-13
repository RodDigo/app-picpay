package com.picpay.service;

import org.springframework.stereotype.Service;

import com.picpay.client.AuthorizationClient;
import com.picpay.domain.entity.Transfer;
import com.picpay.exception.PicpayException;

@Service
public class AuthorizationService {

	private final AuthorizationClient authorizationClient;

	public AuthorizationService(AuthorizationClient authorizationClient) {
		this.authorizationClient = authorizationClient;
	}

	public Boolean isAuthorized(Transfer transfer) {
		var resp = authorizationClient.isAuthorized();
		
		if(resp.getStatusCode().isError()) {
			throw new PicpayException();
		}
		
		return resp.getBody().authorized();
	}
	
}
