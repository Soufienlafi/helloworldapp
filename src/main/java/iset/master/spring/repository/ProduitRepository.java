package iset.master.spring.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import iset.master.spring.model.Produit;
import jakarta.transaction.Transactional;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    @Query("select p from Produit p where p.designation like %:x%")
    public List<Produit> findByDesignation(@Param("x") String mc);

    @Modifying
    @Transactional
    @Query("update Produit p set p.designation = :designation where p.id = :id")
    int mettreAJourDesignation(@Param("designation") String designation,
                               @Param("id") Long idProduit);

    List<Produit> findByPrixGreaterThan(double prixMin);

    List<Produit> findAllByOrderByPrixAsc();

    List<Produit> findByDateAchatAfter(Date dateTest);

    // convenience lookup so clients can load products by category without
    // triggering lazy‑loading issues on Categorie.produits
    List<Produit> findByCategorieId(Long categorieId);
}