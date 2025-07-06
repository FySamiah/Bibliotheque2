package com.example.Biblio2.service;

import com.example.Biblio2.dto.LivreDTO;
import com.example.Biblio2.dto.LivreResponseDTO;
import com.example.Biblio2.model.Description;
import com.example.Biblio2.model.Exemplaire;
import com.example.Biblio2.model.Livre;
import com.example.Biblio2.repository.DescriptionRepository;
import com.example.Biblio2.repository.ExemplaireRepository;
import com.example.Biblio2.repository.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class LivreService {
    
    @Autowired
    private LivreRepository livreRepository;
    
    @Autowired
    private DescriptionRepository descriptionRepository;
    
    @Autowired
    private ExemplaireRepository exemplaireRepository;
    
    // Récupérer tous les livres avec pagination et filtres
    public Page<LivreResponseDTO> getLivresWithFilters(Pageable pageable, String search, String genre, String disponibilite) {
        Page<Livre> livresPage = livreRepository.findLivresWithFilters(pageable, search, genre, disponibilite);
        return livresPage.map(this::convertToDTO);
    }
    
    // Récupérer tous les livres
    public List<LivreResponseDTO> getAllLivres() {
        List<Livre> livres = livreRepository.findAll();
        return livres.stream().map(this::convertToDTO).toList();
    }
    
    // Convertir un Livre en LivreResponseDTO
    public LivreResponseDTO convertToDTO(Livre livre) {
        LivreResponseDTO dto = new LivreResponseDTO();
        dto.setId(livre.getId());
        dto.setTitre(livre.getTitre());
        dto.setAuteur(livre.getAuteur());
        dto.setIsbn(livre.getIsbn());
        dto.setAnneePublication(livre.getAnneePublication());
        dto.setNombreExemplaires(livre.getNombreExemplaires());
        dto.setAgeMinimum(livre.getAgeMinimum());
        dto.setGenre(livre.getGenre());
        dto.setEditeur(livre.getEditeur());
        dto.setLangue(livre.getLangue());
        dto.setDateAjout(livre.getDateAjout());
        
        // Ajouter les informations de description si elles existent
        if (livre.getDescription() != null) {
            Description desc = livre.getDescription();
            dto.setResume(desc.getResume());
            dto.setMotsCles(desc.getMotsCles());
            dto.setNombrePages(desc.getNombrePages());
            dto.setFormat(desc.getFormat());
            dto.setPrix(desc.getPrix());
            dto.setDisponibilite(desc.getDisponibilite());
            dto.setNotes(desc.getNotes());
        }
        
        return dto;
    }
    
    // Récupérer un livre par ID en tant que DTO
    public Optional<LivreResponseDTO> getLivreResponseById(Long id) {
        Optional<Livre> livreOpt = livreRepository.findById(id);
        return livreOpt.map(this::convertToDTO);
    }
    
    // Récupérer un livre par ISBN
    public Optional<Livre> getLivreByIsbn(String isbn) {
        return livreRepository.findByIsbn(isbn);
    }
    
    // Rechercher des livres par mot-clé
    public List<LivreResponseDTO> searchLivres(String keyword) {
        List<Livre> livres = livreRepository.searchByKeyword(keyword);
        return livres.stream().map(this::convertToDTO).toList();
    }
    
    // Créer un nouveau livre
    public Livre createLivre(LivreDTO livreDTO) {
        // Vérifier si l'ISBN existe déjà
        if (livreRepository.existsByIsbn(livreDTO.getIsbn())) {
            throw new RuntimeException("Un livre avec cet ISBN existe déjà");
        }
        
        // Créer le livre
        Livre livre = new Livre();
        livre.setTitre(livreDTO.getTitre());
        livre.setAuteur(livreDTO.getAuteur());
        livre.setIsbn(livreDTO.getIsbn());
        livre.setAnneePublication(livreDTO.getAnneePublication());
        livre.setNombreExemplaires(livreDTO.getNombreExemplaires());
        livre.setAgeMinimum(livreDTO.getAgeMinimum());
        livre.setGenre(livreDTO.getGenre());
        livre.setEditeur(livreDTO.getEditeur());
        livre.setLangue(livreDTO.getLangue());
        
        livre = livreRepository.save(livre);
        
        // Créer la description si fournie
        if (livreDTO.getResume() != null || livreDTO.getMotsCles() != null) {
            Description description = new Description(livre);
            description.setResume(livreDTO.getResume());
            description.setMotsCles(livreDTO.getMotsCles());
            description.setNombrePages(livreDTO.getNombrePages());
            description.setFormat(livreDTO.getFormat());
            description.setPrix(livreDTO.getPrix());
            description.setDisponibilite(livreDTO.getDisponibilite());
            description.setNotes(livreDTO.getNotes());
            descriptionRepository.save(description);
        }
        
        // Créer les exemplaires si le nombre d'exemplaires > 0
        if (livreDTO.getNombreExemplaires() != null && livreDTO.getNombreExemplaires() > 0) {
            for (int i = 1; i <= livreDTO.getNombreExemplaires(); i++) {
                Exemplaire exemplaire = new Exemplaire(livre, livre.getIsbn() + "-" + String.format("%03d", i));
                exemplaire.setEtat("Neuf");
                exemplaire.setLocalisation("Rayon principal");
                exemplaireRepository.save(exemplaire);
            }
        }
        
        return livre;
    }
    
    // Mettre à jour un livre
    public Livre updateLivre(Long id, LivreDTO livreDTO) {
        Optional<Livre> existingLivre = livreRepository.findById(id);
        if (existingLivre.isEmpty()) {
            throw new RuntimeException("Livre non trouvé");
        }
        
        Livre livre = existingLivre.get();
        
        // Vérifier si l'ISBN a changé et s'il existe déjà
        if (!livre.getIsbn().equals(livreDTO.getIsbn()) && livreRepository.existsByIsbn(livreDTO.getIsbn())) {
            throw new RuntimeException("Un livre avec cet ISBN existe déjà");
        }
        
        // Mettre à jour les propriétés du livre
        livre.setTitre(livreDTO.getTitre());
        livre.setAuteur(livreDTO.getAuteur());
        livre.setIsbn(livreDTO.getIsbn());
        livre.setAnneePublication(livreDTO.getAnneePublication());
        livre.setAgeMinimum(livreDTO.getAgeMinimum());
        livre.setGenre(livreDTO.getGenre());
        livre.setEditeur(livreDTO.getEditeur());
        livre.setLangue(livreDTO.getLangue());
        
        livre = livreRepository.save(livre);
        
        // Mettre à jour ou créer la description
        Description description = descriptionRepository.findByLivreId(id).orElse(new Description(livre));
        description.setResume(livreDTO.getResume());
        description.setMotsCles(livreDTO.getMotsCles());
        description.setNombrePages(livreDTO.getNombrePages());
        description.setFormat(livreDTO.getFormat());
        description.setPrix(livreDTO.getPrix());
        description.setDisponibilite(livreDTO.getDisponibilite());
        description.setNotes(livreDTO.getNotes());
        descriptionRepository.save(description);
        
        return livre;
    }
    
    // Supprimer un livre
    public void deleteLivre(Long id) {
        Optional<Livre> livre = livreRepository.findById(id);
        if (livre.isEmpty()) {
            throw new RuntimeException("Livre non trouvé");
        }
        
        // Supprimer les exemplaires associés
        List<Exemplaire> exemplaires = exemplaireRepository.findByLivreId(id);
        exemplaireRepository.deleteAll(exemplaires);
        
        // Supprimer la description associée
        descriptionRepository.findByLivreId(id).ifPresent(descriptionRepository::delete);
        
        // Supprimer le livre
        livreRepository.deleteById(id);
    }
    
    // Récupérer les livres disponibles
    public List<LivreResponseDTO> getAvailableLivres() {
        List<Livre> livres = livreRepository.findAvailableBooks();
        return livres.stream().map(this::convertToDTO).toList();
    }
    
    // Récupérer les exemplaires d'un livre
    public List<Exemplaire> getExemplairesByLivreId(Long livreId) {
        return exemplaireRepository.findByLivreId(livreId);
    }
    
    // Initialiser les données de test si aucun livre n'existe
    public void initializeTestData() {
        if (livreRepository.count() == 0) {
            // Créer des livres de test
            LivreDTO livre1 = new LivreDTO();
            livre1.setTitre("Le Petit Prince");
            livre1.setAuteur("Antoine de Saint-Exupéry");
            livre1.setIsbn("978-2-07-040850-4");
            livre1.setAnneePublication(1943);
            livre1.setNombreExemplaires(3);
            livre1.setAgeMinimum(8);
            livre1.setGenre("Conte philosophique");
            livre1.setEditeur("Gallimard");
            livre1.setLangue("Français");
            livre1.setResume("Un aviateur rencontre un petit prince venu d'une autre planète...");
            livre1.setNombrePages(96);
            livre1.setFormat("Broché");
            livre1.setPrix(6.50);
            livre1.setDisponibilite("Disponible");
            createLivre(livre1);
            
            LivreDTO livre2 = new LivreDTO();
            livre2.setTitre("1984");
            livre2.setAuteur("George Orwell");
            livre2.setIsbn("978-2-07-036822-8");
            livre2.setAnneePublication(1949);
            livre2.setNombreExemplaires(2);
            livre2.setAgeMinimum(16);
            livre2.setGenre("Science-fiction");
            livre2.setEditeur("Gallimard");
            livre2.setLangue("Français");
            livre2.setResume("Dans un monde totalitaire, Winston Smith travaille au ministère de la Vérité...");
            livre2.setNombrePages(376);
            livre2.setFormat("Poche");
            livre2.setPrix(8.90);
            livre2.setDisponibilite("Disponible");
            createLivre(livre2);
            
            LivreDTO livre3 = new LivreDTO();
            livre3.setTitre("Harry Potter à l'école des sorciers");
            livre3.setAuteur("J.K. Rowling");
            livre3.setIsbn("978-2-07-054127-0");
            livre3.setAnneePublication(1997);
            livre3.setNombreExemplaires(4);
            livre3.setAgeMinimum(10);
            livre3.setGenre("Fantasy");
            livre3.setEditeur("Gallimard");
            livre3.setLangue("Français");
            livre3.setResume("Harry Potter découvre qu'il est un sorcier et part pour Poudlard...");
            livre3.setNombrePages(320);
            livre3.setFormat("Relié");
            livre3.setPrix(24.90);
            livre3.setDisponibilite("Disponible");
            createLivre(livre3);
        }
    }
    
    // Récupérer un livre par ID (entité)
    public Optional<Livre> getLivreById(Long id) {
        return livreRepository.findById(id);
    }
} 