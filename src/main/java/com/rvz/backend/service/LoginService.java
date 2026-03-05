package com.rvz.backend.service;

import com.rvz.backend.model.LoginCredentials;

public interface LoginService {

	boolean checkCredentials(LoginCredentials credentials);

}
