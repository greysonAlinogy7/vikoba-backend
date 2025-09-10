package com.vikoba.vikoba_backend.repository;

import com.vikoba.vikoba_backend.entity.Marejesho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MarejeshoRepository  extends JpaRepository<Marejesho, UUID> {
    Marejesho findMarejeshoByid(UUID id);

}
