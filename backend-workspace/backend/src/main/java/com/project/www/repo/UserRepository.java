package com.project.www.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.www.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>
{
	public User findByUsername(String username);
}
