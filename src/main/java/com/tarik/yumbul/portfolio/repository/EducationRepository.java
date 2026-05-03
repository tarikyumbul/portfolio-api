package com.tarik.yumbul.portfolio.repository;

import com.tarik.yumbul.portfolio.entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducationRepository extends JpaRepository<Education, Long> {
    List<Education> findAllByOrderBySortOrderAsc();
}
