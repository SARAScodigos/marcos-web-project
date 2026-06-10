package com.sarah.aservice.controller;

import com.sarah.aservice.entity.Producto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/start/productos")
public class ProductoController {
    private final List<Producto> productos = new ArrayList<>();

    public ProductoController() {
        productos.add(new Producto("/img/p1.jpeg", "Logitech G305 Lightspeed",
                "Mouse inalambrico gamer con sensor HERO de 12,000 DPI y gran autonomia.", 149.90));
        productos.add(new Producto("/img/p2.jpeg", "Pulsar X2 Series",
                "Diseno ultra ligero y ergonomia premium para precision en cada clic.", 289.90));
        productos.add(new Producto("/img/p3.jpeg", "Monitor Gigabyte Gaming",
                "Pantalla QHD con 180Hz de refresco para fluidez y colores realistas.", 1099.00));
        productos.add(new Producto("/img/p4.jpeg", "Teclado Mecanico Antryx",
                "Retroiluminacion RGB y switches durables para respuesta tactil inmediata.", 179.90));
        productos.add(new Producto("/img/p5.jpeg", "Gigabyte GeForce GTX",
                "Rendimiento grafico solido para juegos en 1080p y primeras PC gamer.", 699.00));
        productos.add(new Producto("/img/p6.png", "ASUS ROG Strix RTX 4090",
                "Potencia grafica extrema para Ray Tracing y rendimiento 4K.", 8499.00));
        productos.add(new Producto("/img/p7.jpeg", "Procesador Intel Core i3",
                "Velocidad y eficiencia para oficina, estudio y multitarea diaria.", 399.00));
        productos.add(new Producto("/img/p8.jpeg", "Laptop Lenovo IdeaPad",
                "Productividad portatil con memoria suficiente y SSD rapido.", 1899.00));
    }

    @GetMapping
    public String productos(Model model) {
        model.addAttribute("productos", productos);
        return "vistas/productos";
    }
}
