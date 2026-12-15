
package tn.esprit.autolocapi.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.request.ClientRequestDto;
import tn.esprit.autolocapi.dto.response.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    Client toEntity(ClientRequestDto dto);

    ClientResponseDto toResponseDto(Client client);
}
