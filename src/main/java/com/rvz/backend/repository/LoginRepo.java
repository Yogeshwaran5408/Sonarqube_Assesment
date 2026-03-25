package com.rvz.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rvz.backend.model.LoginCredentials;

@Repository
public interface LoginRepo extends JpaRepository<LoginCredentials, String> {


	LoginCredentials findByUserNameAndPassword(String userName,String password);

}
