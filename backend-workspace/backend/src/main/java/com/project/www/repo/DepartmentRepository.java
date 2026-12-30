package com.project.www.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.www.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> 
{
	
}
