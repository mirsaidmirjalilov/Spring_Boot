package com.example.demo.repository.hwrepository;

import com.example.demo.dto_payload.hwDTOs.groupDTOs.GroupResponse;
import com.example.demo.entity_domain.hw.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Integer> {
    List<GroupResponse> findByLevel(Integer level);
}
