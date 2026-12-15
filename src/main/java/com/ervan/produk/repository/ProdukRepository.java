package com.ervan.produk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ervan.produk.entity.Produk;

@Repository
public interface ProdukRepository extends JpaRepository<Produk, Long> {
    @Query(value = "SELECT * FROM Produk WHERE idjenis = :idjenis", nativeQuery = true)
    List<Produk> getAllBarangByIdJenis(@Param("idjenis") Long jenisId);
}
