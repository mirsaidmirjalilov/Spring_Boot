package com.example.demo.controller;

import com.example.demo.dto.ExampleYaml;
import com.example.demo.dto.PeopleYaml;
import com.example.demo.dto.PersonProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/yaml")
public class ReadValueFromYamlController {
    private final ExampleYaml  exampleYaml;
    private final PersonProperties personProperties;
    private final PeopleYaml  peopleYaml;

    public ReadValueFromYamlController(ExampleYaml exampleYaml, PersonProperties personProperties, PeopleYaml peopleYaml) {
        this.exampleYaml = exampleYaml;
        this.personProperties = personProperties;
        this.peopleYaml = peopleYaml;
    }

    @GetMapping("/exmapleString")
    public String exmapleString() {
        return exampleYaml.toString();
    }

    @GetMapping("exampleLanguages")
    public List<String> exampleLanguages() {
        return exampleYaml.languages();
    }

    @GetMapping("exampleLanguages2")
    public List<String> exampleLanguages2() {
        return exampleYaml.languages2();
    }

    @GetMapping("/exampleNumbers")
    public Map<String,String> exampleNumbers(){
        return exampleYaml.numbers();
    }

    @GetMapping("/personProperties")
    public PersonProperties personProperties(){
        return personProperties;
    }

    @GetMapping("/peopleProperties")
    public PeopleYaml peopleProperties(){
        return peopleYaml;
    }
}
