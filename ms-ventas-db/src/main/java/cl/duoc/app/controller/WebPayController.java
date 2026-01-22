package cl.duoc.app.controller;

import cl.duoc.app.model.Venta;
import cl.duoc.app.services.WebPayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
public class WebPayController {

    @Autowired
    WebPayService webPayService;

    @PostMapping("/db/venta")
    public Venta initTransacion(@RequestBody Venta venta){
        return webPayService.initTransaction(venta);
    }
}
