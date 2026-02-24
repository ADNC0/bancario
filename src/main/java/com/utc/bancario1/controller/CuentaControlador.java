package com.utc.bancario1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.utc.bancario1.entity.Cuenta;
import com.utc.bancario1.entity.Cliente;
import com.utc.bancario1.service.ClienteServicio;
import com.utc.bancario1.service.CuentaServicio;

@Controller
@RequestMapping("/cuentas")
public class CuentaControlador {

    @Autowired
    private CuentaServicio cuentaServicio;

    @Autowired
    private ClienteServicio clienteServicio;

    @GetMapping
    public String listarCuentas(Model model) {
        model.addAttribute("listaCuentas", cuentaServicio.listar());
        return "indexCuenta";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioRegistrarCuenta(Model model) {
        model.addAttribute("cuenta", new Cuenta());
        model.addAttribute("listaClientes", clienteServicio.listar());
        return "nuevoCuenta";
    }

    @PostMapping("/guardar")
    public String guardarCuenta(@ModelAttribute Cuenta cuenta,
                                @RequestParam Long clienteId,
                                RedirectAttributes redirect) {

        Cliente cliente = clienteServicio.obtenerPorId(clienteId);

        if (cliente == null) {
            redirect.addFlashAttribute("error",
                    "El cliente seleccionado no es válido.");
            return "redirect:/cuentas";
        }

        if (cuentaServicio.clienteYaTieneCuenta(clienteId)) {
            redirect.addFlashAttribute("error",
                    "El cliente seleccionado ya posee una cuenta activa.");
            return "redirect:/cuentas";
        }

        cuenta.setCliente(cliente);
        cuentaServicio.guardar(cuenta);

        redirect.addFlashAttribute("success",
                "La cuenta fue creada correctamente.");

        return "redirect:/cuentas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {

        Cuenta cuenta = cuentaServicio.obtenerPorId(id);

        if (cuenta == null) {
            return "redirect:/cuentas";
        }

        model.addAttribute("cuenta", cuenta);
        model.addAttribute("listaClientes", clienteServicio.listar());

        return "editarCuenta";
    }

    @PostMapping("/editar")
    public String editarCuenta(@ModelAttribute Cuenta cuenta,
                               @RequestParam Long clienteId,
                               RedirectAttributes redirect) {

        Cliente cliente = clienteServicio.obtenerPorId(clienteId);

        if (cliente == null) {
            redirect.addFlashAttribute("error",
                    "El cliente seleccionado no es válido.");
            return "redirect:/cuentas";
        }

        Cuenta existente = cuentaServicio.obtenerPorId(cuenta.getId());

        if (existente == null) {
            return "redirect:/cuentas";
        }

        if (!existente.getCliente().getId().equals(clienteId)) {
            if (cuentaServicio.clienteYaTieneCuenta(clienteId)) {
                redirect.addFlashAttribute("error",
                        "No es posible asignar la cuenta. El cliente seleccionado ya posee una cuenta activa.");
                return "redirect:/cuentas";
            }
        }

        cuenta.setCliente(cliente);
        cuentaServicio.guardar(cuenta);

        redirect.addFlashAttribute("success",
                "La cuenta fue actualizada correctamente.");

        return "redirect:/cuentas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCuenta(@PathVariable Long id,
                                 RedirectAttributes redirect) {

        cuentaServicio.eliminar(id);

        redirect.addFlashAttribute("success",
                "La cuenta fue eliminada correctamente.");

        return "redirect:/cuentas";
    }
}
