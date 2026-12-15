
package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.request.ClientRequestDto;
import tn.esprit.autolocapi.dto.response.ClientResponseDto;
import tn.esprit.autolocapi.mapper.ClientMapper;
import tn.esprit.autolocapi.repository.ClientRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImp implements IClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto) {

        Client c = clientMapper.toEntity(dto);

        c.setNumPermis("TEMP-" + System.currentTimeMillis());
        c.setDateInscription(LocalDate.now());

        Client savedClient = clientRepository.save(c);

        return clientMapper.toResponseDto(savedClient);
    }

    @Override
    public Client modifierClient(Client c) {
        return clientRepository.save(c);
    }

    @Override
    public ClientResponseDto getClientById(Long id) {

        Client c = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        return clientMapper.toResponseDto(c);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public void supprimerClient(Long id) {
        clientRepository.deleteById(id);
    }
}
