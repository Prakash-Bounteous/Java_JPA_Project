package com.Projects.JPA_Practice.Repository;

import com.Projects.JPA_Practice.Entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
