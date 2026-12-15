package com.ervan.produk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ervan.produk.entity.JenisProduk;
import com.ervan.produk.entity.Produk;
import com.ervan.produk.service.JenisProdukService;
import com.ervan.produk.service.ProdukService;

@RestController
@RequestMapping("/api/produk")
public class ProdukController {

    @Autowired
    ProdukService produkService;

    @Autowired
    JenisProdukService jenisProdukService;

    /*
     * @GetMapping
     * public List<Produk> getAllProduk() {
     * List<Produk> produks = produkService.getAllProduk();
     * return produks;
     * }
     */

    @GetMapping("/jenis/{id}")
    public List<Produk> getAllProdukByIdJenis(@PathVariable("id") Long id) {
        List<Produk> produks = produkService.getAllProdukByIdJenis(id);
        return produks;
    }

    @GetMapping("/jenis/id/{id}")
    public ResponseEntity<JenisProduk> getJenisProdukById(@PathVariable("id") Long id) {
        JenisProduk jenisProduk = jenisProdukService.getJenisProduk(id);
        if (jenisProduk != null) {
            return ResponseEntity.ok(jenisProduk);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/jenis")
    public List<JenisProduk> getAllJenisProduk() {
        List<JenisProduk> jenisProduks = jenisProdukService.getAllJenisProduk();
        return jenisProduks;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produk> getProdukById(@PathVariable("id") Long id) {
        Produk produk = produkService.getProdukById(id);
        if (produk != null) {
            return ResponseEntity.ok(produk);
        }
        return ResponseEntity.notFound().build();
    }


    @PostMapping
    public ResponseEntity<Produk> createProduk(@RequestBody Produk produk) {
        return ResponseEntity.ok(produkService.saveProduk(produk));
    }

    @PostMapping("/jenis")
    public ResponseEntity<JenisProduk> createJenisProduk(@RequestBody JenisProduk jenisProduk) {
        return ResponseEntity.ok(jenisProdukService.saveJenisProduk(jenisProduk));
    }

    @GetMapping
    public ResponseEntity<List<Produk>> getBarangByJenis(
            @RequestParam(name = "idjenis", required = false) Long idjenis) {
        if (idjenis == null) {
            return ResponseEntity.ok(produkService.getAllProduk());
        }
        List<Produk> produkByJenis = produkService.getAllProdukByIdJenis(idjenis);
        return ResponseEntity.ok(produkByJenis);
    }

}
