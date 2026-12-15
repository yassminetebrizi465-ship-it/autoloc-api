
package tn.esprit.autolocapi.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.dto.request.ClientRequestDto;
import tn.esprit.autolocapi.dto.response.ClientResponseDto;
import tn.esprit.autolocapi.service.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/clients")
public class ClientController {

    private final IClientService clientService;

    @PostMapping
    public ClientResponseDto ajouterClient(
            @Valid @RequestBody ClientRequestDto dto) {
        return clientService.ajouterClient(dto);
    }

    @PutMapping("/modifierClient")
    public Client modifierClient(@RequestBody Client c) {
        return clientService.modifierClient(c);
    }

    @GetMapping("/getAllClients")
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }

    @GetMapping("/{id}")
    public ClientResponseDto getClientById(
            @PathVariable("id") Long id) {
        return clientService.getClientById(id);
    }

    @DeleteMapping("/supprimerClient/{id}")
    public void supprimerClient(@PathVariable("id") Long id) {
        clientService.supprimerClient(id);
    }
}
