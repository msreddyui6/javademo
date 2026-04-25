package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Vendor;
import com.example.demo.repository.VendorRepository;

@Service
public class VendorService {

    @Autowired
    private VendorRepository repo;

    public Vendor save(Vendor vendor) {
        return repo.save(vendor);
    }

    public List<Vendor> getAll() {
        return repo.findAll();
    }

    public Optional<Vendor> getById(String id) {
        return repo.findById(id);
    }

    public Optional<Vendor> update(String id, Vendor data) {
        return repo.findById(id).map(v -> {
            v.setCompanyName(data.getCompanyName());
            v.setContactPerson(data.getContactPerson());
            v.setEmail(data.getEmail());
            v.setStatus(data.getStatus());
            v.setRegDate(data.getRegDate());
            return repo.save(v);
        });
    }

    public boolean delete(String id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
