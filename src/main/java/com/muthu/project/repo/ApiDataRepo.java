package com.muthu.project.repo;

import com.muthu.project.modal.entity.ApiData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApiDataRepo extends JpaRepository<ApiData, Long>
{
    // Fetch last row by ID (latest inserted)
    ApiData findTopByOrderByIdDesc();

    // OR fetch latest by DateTime
    ApiData findTopByOrderByDateTimeDesc();
}
