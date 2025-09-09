package com.vikoba.vikoba_backend.service.impl;



import com.vikoba.vikoba_backend.entity.Marejesho;

import java.util.List;
import java.util.UUID;

public interface IMarejeshoService {
    public List<Marejesho> findAll();
    public Marejesho rejesha(Marejesho marejesho);
    public Marejesho update(UUID id, Marejesho marejesho);
    public Marejesho findMarejeshoByuser(UUID id);
    public void delete(UUID id);
}
