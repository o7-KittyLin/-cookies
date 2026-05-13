package com.cookies.gatocookies;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GatoController {

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/elegir")
    public String elegirGato(
            @RequestParam String nombre,
            HttpSession session,
            Model model) {

        session.setAttribute("gatoFavorito", nombre);

        model.addAttribute("mensaje",
                "Has elegido a: " + nombre);

        return "resultado";
    }

    @GetMapping("/ver")
    public String verGato(
            HttpSession session,
            Model model) {

        String gato = (String) session.getAttribute("gatoFavorito");

        if (gato == null) {
            model.addAttribute("mensaje",
                    "No has elegido un gato todavía.");
        } else {
            model.addAttribute("mensaje",
                    "Tu gato favorito es: " + gato);
        }

        return "resultado";
    }
}