package com.utc.bancario1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.utc.bancario1.service.ClienteServicio;
import com.utc.bancario1.service.CuentaServicio;
import com.utc.bancario1.entity.Cliente;

@Controller
@RequestMapping("/clientes")
public class ClienteControlador {

    @Autowired
    private ClienteServicio clienteServicio;

    @Autowired
    private CuentaServicio cuentaServicio;

    @GetMapping
    public String listarClientes(Model model) {
        model.addAttribute("listaClientes", clienteServicio.listar());
        return "index";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioRegistrarCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "nuevoCliente";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@ModelAttribute Cliente cliente, RedirectAttributes redirect) {
        clienteServicio.guardar(cliente);
        redirect.addFlashAttribute("success", "Cliente guardado correctamente.");
        return "redirect:/clientes";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Cliente cliente = clienteServicio.obtenerPorId(id);

        if (cliente == null) {
            return "redirect:/clientes";
        }

        model.addAttribute("cliente", cliente);
        return "editarCliente";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable Long id, RedirectAttributes redirect) {

        if (cuentaServicio.clienteYaTieneCuenta(id)) {
            redirect.addFlashAttribute("error",
                    "No se puede eliminar el cliente porque tiene una cuenta activa.");
            return "redirect:/clientes";
        }

        clienteServicio.eliminar(id);
        redirect.addFlashAttribute("success",
                "Cliente eliminado correctamente.");

        return "redirect:/clientes";
    }
}
