package tn.esprit.autoloc.Services;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.Domain.Client;
import tn.esprit.autoloc.Dto.ClientRequestDto;
import tn.esprit.autoloc.Dto.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface IClientMapper {

    Client toEntity(ClientRequestDto dto);

    ClientResponseDto toResponseDto(Client client);
}
