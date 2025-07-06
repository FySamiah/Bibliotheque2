package com.example.Biblio2.repository;

import com.example.Biblio2.model.Livre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LivreRepository extends JpaRepository<Livre, Long> {
    
    Optional<Livre> findByIsbn(String isbn);
    
    List<Livre> findByTitreContainingIgnoreCase(String titre);
    
    List<Livre> findByAuteurContainingIgnoreCase(String auteur);
    
    List<Livre> findByGenre(String genre);
    
    List<Livre> findByAnneePublication(Integer anneePublication);
    
    @Query("SELECT l FROM Livre l WHERE l.titre LIKE %:keyword% OR l.auteur LIKE %:keyword% OR l.isbn LIKE %:keyword%")
    List<Livre> searchByKeyword(@Param("keyword") String keyword);
    
    @Query("SELECT l FROM Livre l WHERE l.nombreExemplaires > 0")
    List<Livre> findAvailableBooks();
    
    @Query("SELECT l FROM Livre l WHERE " +
           "(:search IS NULL OR :search = '' OR (l.titre LIKE %:search% OR l.auteur LIKE %:search% OR l.isbn LIKE %:search%)) AND " +
           "(:genre IS NULL OR :genre = '' OR l.genre = :genre)")
    Page<Livre> findLivresWithFilters(Pageable pageable, 
                                     @Param("search") String search, 
                                     @Param("genre") String genre, 
                                     @Param("disponibilite") String disponibilite);
    
    boolean existsByIsbn(String isbn);
} 