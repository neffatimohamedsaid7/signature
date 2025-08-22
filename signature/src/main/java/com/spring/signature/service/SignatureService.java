package com.spring.signature.service;

import com.spring.signature.entity.Signature;
import com.spring.signature.repository.SignatureRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SignatureService {

    private final SignatureRepository signatureRepository;

    public SignatureService(SignatureRepository signatureRepository) {
        this.signatureRepository = signatureRepository;
    }

    public Signature save(Signature signature) {
        return signatureRepository.save(signature);
    }

    public List<Signature> findAll() {
        return signatureRepository.findAll();
    }

    public Optional<Signature> findById(Long id) {
        return signatureRepository.findById(id);
    }

    public void deleteById(Long id) {
        signatureRepository.deleteById(id);
    }
}
