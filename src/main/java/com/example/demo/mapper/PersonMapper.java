package com.example.demo.mapper;

import com.example.demo.dto.person.AddressDTO;
import com.example.demo.dto.person.PassportDTO;
import com.example.demo.dto.person.PersonDTO;
import com.example.demo.dto.person.PersonRequest;
import com.example.demo.entity_domain.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    PersonMapper INSTANCE = Mappers.getMapper(PersonMapper.class);

    @Mapping(target = "personAddressRegion",source = "addressDTO.region")
    @Mapping(target = "personAddressCity",source = "addressDTO.city")
    @Mapping(target = "personAddressStreet",source = "addressDTO.street")
    @Mapping(target = "personPassportSerial",source = "passportDTO.serial")
    @Mapping(target = "personPassportNumber",source = "passportDTO.number")
    Person toEntity(PersonDTO personDTO, AddressDTO  addressDTO, PassportDTO passportDTO);

    @Mapping(target = "personAddressRegion",source = "addressDTO.region")
    @Mapping(target = "personAddressCity",source = "addressDTO.city")
    @Mapping(target = "personAddressStreet",source = "addressDTO.street")
    @Mapping(target = "personPassportSerial",source = "passportDTO.serial")
    @Mapping(target = "personPassportNumber",source = "passportDTO.number")
    Person toEntity2(PersonDTO personDTO, AddressDTO  addressDTO, PassportDTO passportDTO);

    PersonDTO toDTO(Person person);
}
