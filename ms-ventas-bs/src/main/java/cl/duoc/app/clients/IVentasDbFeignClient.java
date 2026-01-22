package cl.duoc.app.clients;

import cl.duoc.app.model.Venta;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "svc-ventas-db", url = "http://localhost:8383")
public interface IVentasDbFeignClient {

    @PostMapping("/db/venta")
    Venta initTransacion(@RequestBody Venta venta);
}
