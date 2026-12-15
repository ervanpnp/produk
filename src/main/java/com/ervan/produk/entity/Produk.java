package com.ervan.produk.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Produk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nama;
    private double harga;
    private Long idjenis;
    private String deskripsi;

    public Produk() {
    }

    public Produk(Long id, String nama, double harga, Long idjenis, String deskripsi) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.idjenis = idjenis;
        this.deskripsi = deskripsi;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public Long getIdjenis() {
        return idjenis;
    }

    public void setIdjenis(Long idjenis) {
        this.idjenis = idjenis;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }
}
