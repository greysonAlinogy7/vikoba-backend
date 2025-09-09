package com.vikoba.vikoba_backend.service;


import com.vikoba.vikoba_backend.entity.Marejesho;
import com.vikoba.vikoba_backend.repository.MarejeshoRepository;
import com.vikoba.vikoba_backend.service.impl.IMarejeshoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
public class MarejeshoService implements IMarejeshoService {
    private final MarejeshoRepository marejeshoRepository;

    public MarejeshoService(MarejeshoRepository marejeshoRepository) {
        this.marejeshoRepository = marejeshoRepository;
    }

    @Override
    public List<Marejesho> findAll() {
        return marejeshoRepository.findAll();
    }

    @Override
    public Marejesho rejesha(Marejesho marejesho) {
        return marejeshoRepository.save(marejesho);
    }

    @Override
    public Marejesho update(UUID id, Marejesho marejesho) {
        return null;
    }

    @Override
    public Marejesho findMarejeshoByuser(UUID id) {
        return marejeshoRepository.findMarejeshoByuser(id);
    }

    @Override
    public void delete(UUID id) {
        marejeshoRepository.deleteById(id);

    }
}
