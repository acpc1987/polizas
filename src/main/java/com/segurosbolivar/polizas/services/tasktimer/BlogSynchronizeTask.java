package com.segurosbolivar.polizas.services.tasktimer;

import java.util.TimerTask;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.segurosbolivar.polizas.services.PolizasSynchronizeService;

@Service
public class PolizasSynchronizeTask extends TimerTask {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(PolizasSynchronizeTask.class);

    @Autowired
    PolizasSynchronizeService polizasSynchronizeService;
    

    @Override
    public void run() {
        try {
            // shoppingCarSynchronizeService.syncronizeProductsAndPlanFromShoppingCar();
        } catch (Exception e) {
            logger.error("Error sincronizando productos", e);
        }
    }

  

}
