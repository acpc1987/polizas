package com.segurosbolivar.polizas.controllers;


import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;

import com.segurosbolivar.common.ApplicationUtils;
import com.segurosbolivar.common.Constantespolizas;
import com.segurosbolivar.polizas.services.tasktimer.polizasSynchronizeTask;
@Controller
public class ExecutorTaskController {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(ExecutorTaskController.class);
    @Autowired
    private ApplicationUtils utilsApplications;

    private int connetionAttempts = 3;
    private int countAttempts = 0;
    @Value("${paramAwsParameterspolizasStartTimeSincronization}")
    private String startTime;
    @Value("${paramAwsParameterspolizasStartUnitTimeSincronization}")
    private String unitTime;
    @Value("${paramAwsParameterspolizasStartPeriodSincronization}")
    private Long period;

    private static final ScheduledExecutorService SCHEDULER = Executors.newScheduledThreadPool(1);
    @Autowired
    polizasSynchronizeTask polizasSyncTask;
    @PostConstruct
    public void init() {
        demon();
    }

    private void demon() {
       
        try {
           TimeUnit unitTimeObject = null;
           long startTimeTmp = utilsApplications
                    .getMilsecondsProcessStart(startTime);

                    if (unitTime.equals("MINUTES")) {
                        startTimeTmp = TimeUnit.MILLISECONDS.toMinutes(startTimeTmp);
                        unitTimeObject = TimeUnit.MINUTES;
                    }else if(unitTime.equals("HOURS")){
                        startTimeTmp = TimeUnit.MILLISECONDS.toHours(startTimeTmp);
                        unitTimeObject = TimeUnit.HOURS;
                    }else{
                        unitTimeObject = TimeUnit.MILLISECONDS;
                        period = Constantespolizas.HORAS_24_EN_MILISEGUNDOS;
                    }

            SCHEDULER.scheduleAtFixedRate(polizasSyncTask, startTimeTmp,
            period, unitTimeObject);
        } catch (final Exception e) {
            logger.error("Ocurrio un error iniciando las tareas programadas" + e.getMessage(), e);

            try {
               while (connetionAttempts >= countAttempts) {
                     countAttempts++;
                    TimeUnit.SECONDS.sleep(10);
                    demon();
                }
            } catch (final Exception ex) {
                logger.error(ex.getMessage(), ex);
            }
         
        }
    }
}
