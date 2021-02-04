package com.segurosbolivar.common;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ApplicationUtils {

    SimpleDateFormat dateFormatWithHour = new SimpleDateFormat("MM/dd/yyyy HH:mm", Locale.ENGLISH);
    SimpleDateFormat dateFormatWithpOutHour = new SimpleDateFormat("MM/dd/yyyy", Locale.ENGLISH);

    /**
     * Obtiene el tiempo(milisegundos) que falta para empezar una tarea programada
     * 
     * @return
     * @throws Exception
     */
    public Long getMilsecondsProcessStart(final String startHour) throws Exception {
        final Date currentDate = new Date();
        final String actualDateWithOutHours = dateFormatWithpOutHour.format(currentDate);
        final String fullDate = dateFormatWithHour.format(currentDate);
        Date scheduleredDate = dateFormatWithHour.parse(actualDateWithOutHours + " " + startHour.trim());
        // calculamos el tiempo que falta si no ha pasado la hora
        long startTimeMiliseconds = scheduleredDate.getTime() - dateFormatWithHour.parse(fullDate).getTime();
        // si ya paso la hora se reprograma para el siguiente dia
        if (startTimeMiliseconds < 0L) {
            scheduleredDate = sumarRestarTiempoFecha(scheduleredDate, ConstantesShoppingCar.HORAS_24_EN_MINUTOS,
                    Calendar.MINUTE);
            startTimeMiliseconds = scheduleredDate.getTime() - dateFormatWithHour.parse(fullDate).getTime();
        }

        return startTimeMiliseconds;
    }

    /**
     * Metodo que suma o resta tiempo a una fecha
     * 
     * @param fecha
     * @param tiempo
     * @param unidadTiempo
     * @return
     */
    public Date sumarRestarTiempoFecha(final Date fecha, final int tiempo, final int unidadTiempo) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha); // Configuramos la fecha que se recibe
        calendar.add(unidadTiempo, tiempo); // numero de tiempo a añadir, o restar en caso de tiempo<0 unidaTiempo =
                                            // Calendar.HOUR Calendar.MINUTES
        return calendar.getTime(); // Devuelve el objeto Date con las nuevas horas añadidas
    }

    public static String getStringObject(Object obj) {
        if (obj != null) {
            return obj.toString();
        } else {
            return "";
        }
    }

    public static Integer getIntegerObject(Object obj) {
        if (obj != null) {
            return Integer.parseInt(obj.toString());
        } else {
            return 0;
        }
    }
}
