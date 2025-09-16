package com.jerrycode.gym_services.data.dao;

import com.jerrycode.gym_services.data.vo.CompanyProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompanyProfileRepository extends JpaRepository<CompanyProfile, Long> {
    
    @Query("SELECT c FROM CompanyProfile c ORDER BY c.id ASC")
    Optional<CompanyProfile> findFirst();

    Optional<CompanyProfile> findTopByOrderByIdAsc();
    
    // New method to find company profile by user ID
    Optional<CompanyProfile> findByUserId(Long userId);
    
    // Alternative query-based approach if needed
    @Query("SELECT c FROM CompanyProfile c WHERE c.user.id = :userId")
    Optional<CompanyProfile> findByUserIdQuery(@Param("userId") Long userId);
    
    // Check if a company profile exists for a user
    boolean existsByUserId(Long userId);
}