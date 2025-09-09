package com.vikoba.vikoba_backend.repository;

import com.vikoba.vikoba_backend.entity.Marejesho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.rmi.server.UID;
import java.util.UUID;


@Repository
public interface MarejeshoRepository extends JpaRepository<Marejesho, UUID> {
    Marejesho findMarejeshoByuser(UUID userId);
    double findTotalAmount(BigDecimal amount);
}
