package com.enterprise.project.arnoldsheduller.arnoldsheduller;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling // Habilita la ejecución de tareas programadas
public class MyCronJob {

    // Ejecuta cada 10 segundos (expresión cron: segundo, minuto, hora, día del mes, mes, día de la semana)
    @Scheduled(cron = "*/3 * * * * *")
    public void ejecutarTarea() {
        System.out.println("[CRON JOB] Tarea ejecutada - " + new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date()));
    }
}
