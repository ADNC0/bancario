package com.utc.bancario1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.utc.bancario1.entity.Cliente;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {
   
}
