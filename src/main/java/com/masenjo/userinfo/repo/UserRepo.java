package com.masenjo.userinfo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.masenjo.userinfo.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

}
