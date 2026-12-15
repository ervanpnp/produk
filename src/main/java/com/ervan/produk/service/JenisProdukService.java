package com.ervan.produk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ervan.produk.entity.JenisProduk;
import com.ervan.produk.repository.JenisProdukRepository;

@Service 
public class JenisProdukService {
    @Autowired 
    private JenisProdukRepository jenisProdukRepository;

    public JenisProduk saveJenisProduk(JenisProduk jenisProduk) {
        return jenisProdukRepository.save(jenisProduk);
    }

    public JenisProduk getJenisProduk(Long id) {
        return jenisProdukRepository.findById(id).orElse(null);
    }

    public List<JenisProduk> getAllJenisProduk() {
        return jenisProdukRepository.findAll();
    }
}
