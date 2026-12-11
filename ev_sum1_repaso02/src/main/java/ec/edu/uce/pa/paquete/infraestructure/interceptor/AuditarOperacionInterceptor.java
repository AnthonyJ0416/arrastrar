package ec.edu.uce.pa.paquete.infraestructure.interceptor;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import ec.edu.uce.pa.paquete.domain.model.Auditoria;
import ec.edu.uce.pa.paquete.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@AuditarOperacion
@Interceptor
public class AuditarOperacionInterceptor {

    @Inject
    AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object interceptar(InvocationContext context) throws Exception {
        LocalDateTime fechaEjecucion = LocalDateTime.now();

        String nombreMetodo = context.getMethod().getName();

        Long tiempoInicio = System.currentTimeMillis();

        Object resultado = context.proceed();

        Long tiempoFin = System.currentTimeMillis();

        Long tiempoEjec = tiempoFin - tiempoInicio;

        String argumentos = Arrays.toString(context.getParameters());
        System.out.println("[AUDITORIA] Interceptando metodo " + nombreMetodo);
        System.out.println("Tiempo de Ejecucion:  " + tiempoEjec + " ms");
        System.out.println("Argumentos:" + argumentos);
        System.out.println("Fecha y Hora de Ejecucion:" + fechaEjecucion);

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setArgumentos(argumentos);
        auditoria.setFechaHoraEjec(fechaEjecucion);
        auditoria.setTiempoEjecucion(tiempoEjec);
        return context;
    }
}
