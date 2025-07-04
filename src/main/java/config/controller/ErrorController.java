package config.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ErrorController {

  @RequestMapping("/error")
  public String handleError(HttpServletRequest request) {
    Object statusCode = request.getAttribute("jakarta.servlet.error.status_code");

    if (statusCode != null) {
      int code = Integer.parseInt(statusCode.toString());
      if (code == 404) {
        return "redirect:/error.htm?notfound=true";
      } else if (code == 500) {
        return "redirect:/error.htm?notfound=true";
      }
    }
    return "redirect:/error.htm?notfound=true";
  }
}