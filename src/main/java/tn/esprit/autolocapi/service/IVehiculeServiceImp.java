package tn.esprit.autolocapi.service;

import com.jetbrains.exported.JBRApi;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Equipement;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.EquipementRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;
import org.springframework.scheduling.annotation.Scheduled;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class IVehiculeServiceImp implements IVehiculeService {


    /*@Autowired
    private VehiculeRepository vehiculeRepository;*/

    /*or */
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;
    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return vehiculeRepository.findAll();
    }

    @Override
    public void supprimerVehiculeById(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable: " + idVehicule));
        Equipement e = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable: " + idEquipement));

        if (v.getEquipements() == null) {
            v.setEquipements(new ArrayList<>());
        }
        if (!v.getEquipements().contains(e)) {
            v.getEquipements().add(e);
        }
        return vehiculeRepository.save(v);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable: " + idVehicule));
        Equipement e = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable: " + idEquipement));

        if (v.getEquipements() != null) {
            v.getEquipements().remove(e);
        }
        return vehiculeRepository.save(v);
    }

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // Question 1 : démarre 5 s après le lancement, puis toutes les 60 s
    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        System.out.println("========== Actualisation des véhicules ==========");
        System.out.println("Nombre total de véhicules enregistrés : " + vehicules.size());
        System.out.println("Date et heure de l'actualisation : " + LocalDateTime.now().format(FORMATTER));
    }

    // TEST TEMPORAIRE : toutes les 30 secondes
    @Scheduled(cron = "0/30 * * * * *")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        int total = vehicules.size();
        System.out.println("========== RAPPORT HEBDOMADAIRE DES VÉHICULES ==========");
        System.out.println("Nombre total de véhicules : " + total);
        System.out.println("Généré le : " + LocalDateTime.now().format(FORMATTER));
        System.out.println("========================================================");
    }
}
