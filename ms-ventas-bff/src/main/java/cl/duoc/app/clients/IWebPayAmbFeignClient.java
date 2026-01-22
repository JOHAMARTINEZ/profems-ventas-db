package cl.duoc.app.clients;

import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "svc-webpay-bs", url = "http://localhost:8181")
public interface IWebPayAmbFeignClient {

    @PostMapping("/bs/init-transaction")
    InitTransactionResponse initTransacion(@RequestBody InitTransaction initTransaction);
}
