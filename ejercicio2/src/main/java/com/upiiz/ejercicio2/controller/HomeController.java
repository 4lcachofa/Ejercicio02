package com.upiiz.ejercicio2.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
//Controlar en qué url se despliegan las páginas
@Controller
public class HomeController {
    //http://localhost:8080/ - Mostrar página principal - GET
    @GetMapping("/")
    public String index(){
        return "index";
    }

    //http://localhost:8080/contacto - Mostrar página de contacto - GET
    @GetMapping("/actualizar")
    public String actualizar(){
        return "actualizar";
    }

    //http://localhost:8080/galería - Mostrar página de galería - GET
    @GetMapping("/agregar")
    public String agregar(){
        return "agregar";
    }

    //http://localhost:8080/nosotros - Mostrar página de nosotros - GET
    @GetMapping("/eliminar")
    public String eliminar(){
        return "eliminar";
    }

    @GetMapping("/listado")
    public String listado(){
        return "listado";
    }
}

