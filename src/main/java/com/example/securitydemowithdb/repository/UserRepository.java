package com.example.securitydemowithdb.repository;

import com.example.securitydemowithdb.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,String> {

}
