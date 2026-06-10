package com.sarah.aservice.controller;

import com.sarah.aservice.entity.Servicio;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/start/servicio")
public class ServicioController {
    private final List<Servicio> servicios = new ArrayList<>();

    public ServicioController() {
        servicios.add(new Servicio("bi bi-tools", "Reparacion",
                "Diagnostico y solucion de fallas en laptops y computadoras."));
        servicios.add(new Servicio("bi bi-cpu", "Mantenimiento",
                "Limpieza interna, optimizacion y mejora del rendimiento."));
        servicios.add(new Servicio("bi bi-download", "Instalacion",
                "Instalacion de sistemas operativos y programas esenciales."));
        servicios.add(new Servicio("bi bi-shield-check", "Seguridad",
                "Eliminacion de virus y proteccion de tu informacion."));
        servicios.add(new Servicio("bi bi-hdd-network", "Redes",
                "Configuracion de redes, internet y conectividad."));
        servicios.add(new Servicio("bi bi-headset", "Soporte",
                "Asistencia tecnica personalizada para cualquier problema."));
    }

    @GetMapping
    public String servicio(Model model) {
        model.addAttribute("servicios", servicios);
        return "vistas/servicio";
    }
}
