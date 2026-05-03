package com.tarik.yumbul.portfolio.repository;

import com.tarik.yumbul.portfolio.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, Long> {

    @Query("SELECT e FROM Experience e LEFT JOIN FETCH e.bullets b ORDER BY e.sortOrder ASC")
    List<Experience> findAllWithBulletsOrdered();
}
