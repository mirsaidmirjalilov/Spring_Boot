package com.example.demo.service.hwservice.hwimpl;

import com.example.demo.dto_payload.hwDTOs.groupDTOs.GroupCreate;
import com.example.demo.dto_payload.hwDTOs.groupDTOs.GroupResponse;
import com.example.demo.entity_domain.hw.Group;
import com.example.demo.repository.hwrepository.GroupRepository;
import com.example.demo.service.hwservice.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {
    private final GroupRepository groupRepository;

    @Override
    public List<Group> findAll() {
        return groupRepository.findAll();
    }

    @Override
    public GroupResponse create(GroupCreate groupCreate) {
        Group group = Group.builder()
                .name(groupCreate.name())
                .level(groupCreate.level())
                .build();
        Group save = groupRepository.save(group);

        return new GroupResponse(
                save.getId(),
                save.getName(),
                save.getLevel()
        );
    }

    @Override
    public List<GroupResponse> findByLevel(Integer level) {
        return groupRepository.findByLevel(level);
    }
}
