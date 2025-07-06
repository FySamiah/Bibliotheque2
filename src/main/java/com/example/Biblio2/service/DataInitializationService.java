package com.example.Biblio2.service;

import com.example.Biblio2.model.Adherent;
import com.example.Biblio2.model.Bibliothecaire;
import com.example.Biblio2.model.Livre;
import com.example.Biblio2.model.Description;
import com.example.Biblio2.repository.AdherentRepository;
import com.example.Biblio2.repository.BibliothecaireRepository;
import com.example.Biblio2.repository.LivreRepository;
import com.example.Biblio2.repository.DescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class DataInitializationService implements CommandLineRunner {
    
    @Autowired
    private AdherentRepository adherentRepository;
    
    @Autowired
    private BibliothecaireRepository bibliothecaireRepository;
    
    @Autowired
    private LivreRepository livreRepository;
    
    @Autowired
    private DescriptionRepository descriptionRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Vérifier si des données existent déjà
        if (adherentRepository.count() == 0 && bibliothecaireRepository.count() == 0) {
            initializeData();
        }
    }
    
    public void initializeData() {
        // Créer les bibliothécaires s'ils n'existent pas
        if (bibliothecaireRepository.findByMatricule("BIB001").isEmpty()) {
            Bibliothecaire bibliothecaire1 = new Bibliothecaire("BIB001", "Dupont", "Marie", "Bibliothécaire en chef");
            bibliothecaireRepository.save(bibliothecaire1);
        }
        
        if (bibliothecaireRepository.findByMatricule("BIB002").isEmpty()) {
            Bibliothecaire bibliothecaire2 = new Bibliothecaire("BIB002", "Martin", "Pierre", "Bibliothécaire");
            bibliothecaireRepository.save(bibliothecaire2);
        }
        
        // Créer les adhérents s'ils n'existent pas
        if (adherentRepository.findByNumeroAdherent("ADH001").isEmpty()) {
            Adherent adherent1 = new Adherent("ADH001", "Martin", "Jean", "etudiant");
            adherent1.setAdresse("123 Rue de la Paix, Paris");
            adherent1.setTelephone("0123456789");
            adherentRepository.save(adherent1);
        }
        
        if (adherentRepository.findByNumeroAdherent("ADH002").isEmpty()) {
            Adherent adherent2 = new Adherent("ADH002", "Bernard", "Sophie", "professionnel");
            adherent2.setAdresse("456 Avenue des Champs, Lyon");
            adherent2.setTelephone("0987654321");
            adherentRepository.save(adherent2);
        }
        
        if (adherentRepository.findByNumeroAdherent("ADH003").isEmpty()) {
            Adherent adherent3 = new Adherent("ADH003", "Dubois", "Paul", "etudiant");
            adherent3.setAdresse("789 Boulevard Central, Marseille");
            adherent3.setTelephone("0555666777");
            adherentRepository.save(adherent3);
        }
        
        // Créer des livres de test
        initializeLivres();
        
        System.out.println("Données d'initialisation créées avec succès!");
    }
    
    private void initializeLivres() {
        // Livre 1
        Livre livre1 = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", "978-2-07-040850-4");
        livre1.setAnneePublication(1943);
        livre1.setNombreExemplaires(3);
        livre1.setAgeMinimum(8);
        livre1.setGenre("Conte philosophique");
        livre1.setEditeur("Gallimard");
        livre1.setLangue("Français");
        livre1 = livreRepository.save(livre1);
        
        Description desc1 = new Description(livre1);
        desc1.setResume("Un aviateur rencontre un petit prince venu d'une autre planète...");
        desc1.setNombrePages(96);
        desc1.setFormat("Broché");
        desc1.setPrix(6.50);
        desc1.setDisponibilite("Disponible");
        descriptionRepository.save(desc1);
        
        // Livre 2
        Livre livre2 = new Livre("1984", "George Orwell", "978-2-07-036822-8");
        livre2.setAnneePublication(1949);
        livre2.setNombreExemplaires(2);
        livre2.setAgeMinimum(16);
        livre2.setGenre("Science-fiction");
        livre2.setEditeur("Gallimard");
        livre2.setLangue("Français");
        livre2 = livreRepository.save(livre2);
        
        Description desc2 = new Description(livre2);
        desc2.setResume("Dans un monde totalitaire, Winston Smith travaille au ministère de la Vérité...");
        desc2.setNombrePages(376);
        desc2.setFormat("Poche");
        desc2.setPrix(8.90);
        desc2.setDisponibilite("Disponible");
        descriptionRepository.save(desc2);
        
        // Livre 3
        Livre livre3 = new Livre("Harry Potter à l'école des sorciers", "J.K. Rowling", "978-2-07-054127-0");
        livre3.setAnneePublication(1997);
        livre3.setNombreExemplaires(4);
        livre3.setAgeMinimum(10);
        livre3.setGenre("Fantasy");
        livre3.setEditeur("Gallimard");
        livre3.setLangue("Français");
        livre3 = livreRepository.save(livre3);
        
        Description desc3 = new Description(livre3);
        desc3.setResume("Harry Potter découvre qu'il est un sorcier et part pour Poudlard...");
        desc3.setNombrePages(320);
        desc3.setFormat("Relié");
        desc3.setPrix(24.90);
        desc3.setDisponibilite("Disponible");
        descriptionRepository.save(desc3);
    }
} 