package cl.duoc.app.services;

import cl.duoc.app.model.Venta;
import cl.duoc.app.model.entities.VentaEntity;
import cl.duoc.app.model.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WebPayService {

    @Autowired
    VentaRepository ventaRepository;

    public Venta initTransaction(Venta venta){

        VentaEntity ventaEntity = new VentaEntity();
        ventaEntity.setBuyOrder(venta.getBuyOrder());
        ventaEntity.setSessionId(venta.getSessionId());
        ventaEntity.setAmount(venta.getAmount());
        ventaEntity.setReturnUrl(venta.getReturnUrl());
        ventaEntity.setToken(venta.getToken());
        ventaEntity.setUrl(venta.getUrl());

        VentaEntity ventaEntityNew = ventaRepository.save(ventaEntity);


        return venta;
    }

}
