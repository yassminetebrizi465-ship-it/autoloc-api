
package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.request.ClientRequestDto;
import tn.esprit.autolocapi.dto.response.ClientResponseDto;

import java.util.List;

public interface IClientService {

    ClientResponseDto ajouterClient(ClientRequestDto dto);
    ClientResponseDto getClientById(Long id);

    Client modifierClient(Client c);
    List<Client> getAllClients();
    void supprimerClient(Long id);
}
