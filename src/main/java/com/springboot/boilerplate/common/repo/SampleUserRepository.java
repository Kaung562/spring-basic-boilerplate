package com.springboot.boilerplate.common.repo;

import com.springboot.boilerplate.common.model.sampleuser.SampleUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SampleUserRepository extends JpaRepository<SampleUser, Integer> {
}
