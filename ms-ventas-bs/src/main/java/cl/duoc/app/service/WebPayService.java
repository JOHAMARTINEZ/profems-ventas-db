package cl.duoc.app.service;

import cl.duoc.app.clients.IVentasDbFeignClient;
import cl.duoc.app.clients.IWebPayAmbFeignClient;
import cl.duoc.app.model.InitTransaction;
import cl.duoc.app.model.InitTransactionResponse;
import cl.duoc.app.model.Venta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WebPayService {

    @Autowired
    IWebPayAmbFeignClient iWebPayAmbFeignClient;

    @Autowired
    IVentasDbFeignClient iVentasDbFeignClient;

    public InitTransactionResponse initTransaction(InitTransaction initTransaction){

        InitTransactionResponse initTransactionResponse = iWebPayAmbFeignClient.initTransacion(initTransaction);

        Venta venta = new Venta();
        venta.setBuyOrder(initTransaction.getBuyOrder());
        venta.setSessionId(initTransaction.getSessionId());
        venta.setAmount(initTransaction.getAmount());
        venta.setReturnUrl(initTransaction.getReturnUrl());
        venta.setToken(initTransactionResponse.getToken());
        venta.setUrl(initTransactionResponse.getUrl());

        iVentasDbFeignClient.initTransacion(venta);

        return initTransactionResponse;
    }

}
