
package com.spot.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.spot.backend.entity.Project;


public interface ProjectRepository extends JpaRepository<Project, Long> {

}
