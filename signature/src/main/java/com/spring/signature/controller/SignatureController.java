package com.spring.signature.controller;

import com.spring.signature.entity.Signature;
import com.spring.signature.service.SignatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/signatures")
public class SignatureController {

    @Autowired
    private SignatureService signatureService;

    @GetMapping
    public List<Signature> getAllSignatures() {
        return signatureService.getAllSignatures();
    }

    @GetMapping("/{id}")
    public Signature getSignatureById(@PathVariable Long id) {
        return signatureService.getSignatureById(id);
    }

    @PostMapping
    public Signature createSignature(@RequestBody Signature signature) {
        return signatureService.createSignature(signature);
    }

    @PutMapping("/{id}")
    public Signature updateSignature(@PathVariable Long id, @RequestBody Signature signature) {
        return signatureService.updateSignature(id, signature);
    }

    @DeleteMapping("/{id}")
    public void deleteSignature(@PathVariable Long id) {
        signatureService.deleteSignature(id);
    }
}
