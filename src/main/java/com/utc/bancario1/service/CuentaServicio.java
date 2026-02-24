package com.utc.bancario1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.utc.bancario1.entity.Cuenta;
import com.utc.bancario1.repository.CuentaRepositorio;

@Service
public class CuentaServicio {

    @Autowired
    private CuentaRepositorio cuentaRepositorio;

    public List<Cuenta> listar() {
        return cuentaRepositorio.findAll();
    }

    public Cuenta obtenerPorId(Long id) {
        return cuentaRepositorio.findById(id).orElse(null);
    }

    public boolean clienteYaTieneCuenta(Long clienteId) {
        return cuentaRepositorio.existsByClienteId(clienteId);
    }

    public Cuenta guardar(Cuenta cuenta) {
        return cuentaRepositorio.save(cuenta);
    }

    public boolean tieneSaldo(Long id) {
        Cuenta cuenta = obtenerPorId(id);
        return cuenta != null && cuenta.getSaldo() != null && cuenta.getSaldo() > 0;
    }

    public void eliminar(Long id) {
        cuentaRepositorio.deleteById(id);
    }
}
