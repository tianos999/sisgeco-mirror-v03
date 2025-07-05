/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author jestrada
 */
@Controller
public class ControladorVisorPDF {

    @RequestMapping(value = "visorpdf.htm")
    public String visorpdf(HttpServletRequest req, HttpServletResponse res) {
        String redirectURL = "redirect:" + req.getQueryString().substring(5)+"&visorpdf";
        return redirectURL;
    }
}
