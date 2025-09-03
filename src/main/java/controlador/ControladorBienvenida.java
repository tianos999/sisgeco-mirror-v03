package controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ControladorBienvenida {
    
    @RequestMapping("/")
    public String redirigir() {
        return "redirect:/login.htm";
    }
}