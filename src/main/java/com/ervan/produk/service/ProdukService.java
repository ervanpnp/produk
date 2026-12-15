package com.ervan.produk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ervan.produk.entity.Produk;
import com.ervan.produk.repository.ProdukRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProdukService {

    @Autowired
    private ProdukRepository produkRepository;

    public List<Produk> getAllProduk() {
        log.info("Fetching all products from the database");
        return produkRepository.findAll();
    }

    public List<Produk> getAllProdukByIdJenis(Long idJenis) {
        log.info("Fetching products by type ID: {}", idJenis);
        return produkRepository.getAllBarangByIdJenis(idJenis);
    }

    public Produk saveProduk(Produk produk) {
        log.info("Saving product: {}", produk.getNama());
        return produkRepository.save(produk);
    }

    public Produk getProdukById(Long id) {
        log.info("Fetching product by ID: {}", id);
        return produkRepository.findById(id).orElse(null);
    }

    public void deleteProduk(Long id) {
        log.info("Deleting product by ID: {}", id);
        produkRepository.deleteById(id);
    }

    public Produk updateProduk(Long id, Produk produk) {
        log.info("Updating product by ID: {}", id);
        Produk existingProduk = produkRepository.findById(id).orElse(null);
        if (existingProduk != null) {
            existingProduk.setNama(produk.getNama());
            existingProduk.setHarga(produk.getHarga());
            existingProduk.setDeskripsi(produk.getDeskripsi());
            return produkRepository.save(existingProduk);
        }
        return null;
    }
}
