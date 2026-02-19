package com.example.demo.service.hwservice;

import com.example.demo.dto_payload.hwDTOs.groupDTOs.GroupCreate;
import com.example.demo.dto_payload.hwDTOs.groupDTOs.GroupResponse;
import com.example.demo.entity_domain.hw.Group;

import java.util.List;

public interface GroupService {
    List<Group> findAll();

    GroupResponse create(GroupCreate groupCreate);

    List<GroupResponse> findByLevel(Integer level);
}
