package ec.edu.espe.agrosmart.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/agrosmart")
public class AgroSmartController {

    @GetMapping
    public String mensaje() {
        return "AgroSmart funcionando correctamente";
    }
}