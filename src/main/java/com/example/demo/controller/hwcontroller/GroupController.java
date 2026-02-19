package com.example.demo.controller.hwcontroller;

import com.example.demo.dto_payload.hwDTOs.groupDTOs.GroupCreate;
import com.example.demo.dto_payload.hwDTOs.groupDTOs.GroupResponse;
import com.example.demo.entity_domain.hw.Group;
import com.example.demo.service.hwservice.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/group")
public class GroupController {
    private final GroupService groupService;

    @GetMapping("/findAll")
    @ResponseStatus(HttpStatus.OK)
    public List<Group> findAll(){
        return groupService.findAll();
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public GroupResponse create(@RequestBody GroupCreate groupCreate){
        return groupService.create(groupCreate);
    }

    @GetMapping("/findByLevel")
    @ResponseStatus(HttpStatus.OK)
    public List<GroupResponse> findByLevel(@RequestParam Integer level){
        return groupService.findByLevel(level);
    }
}
