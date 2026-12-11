package ec.edu.uce.pa.paquete;

import java.time.LocalDateTime;
import java.util.List;

import ec.edu.uce.pa.paquete.application.AsignaturaService;
import ec.edu.uce.pa.paquete.application.EstudianteService;
import ec.edu.uce.pa.paquete.domain.model.Asignatura;
import ec.edu.uce.pa.paquete.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {
    @Inject
    AsignaturaService asignaturaService;
    @Inject 
    EstudianteService estudianteService;

    @Override
    public int run(String... args) throws Exception {

        System.out.println("Hello quarkus");
        // Instancias Asignatura
        Asignatura asignatura1 = new Asignatura();
        asignatura1.setCodigo("ASIG-001");
        asignatura1.setNombre("Ciencias Sociales");
        asignatura1.setNivel("PRIMERO");
        asignatura1.setFechaCreacion(LocalDateTime.now());
        asignatura1.setNumCreditos(27);

        Asignatura asignatura2 = new Asignatura();
        asignatura2.setCodigo("ASIG-002");
        asignatura2.setNivel("SEGUNDO");
        asignatura2.setNombre("Matematica");
        asignatura2.setFechaCreacion(LocalDateTime.now());
        asignatura2.setNumCreditos(88);

         Asignatura asignatura3 = new Asignatura();
        asignatura3.setCodigo("ASIG-003");
        asignatura3.setNivel("SEGUNDO");
        asignatura3.setNombre("Ciencias Naturales");
        asignatura3.setFechaCreacion(LocalDateTime.now());
        asignatura3.setNumCreditos(54);

        // Inserts

        this.asignaturaService.insertar(asignatura1);
        this.asignaturaService.insertar(asignatura2);
        this.asignaturaService.insertar(asignatura3);

        // CONSULTA 1 por nivel

        List<Asignatura> asigPorNivel = this.asignaturaService.buscarPorNivel("SEGUNDO");

        System.out.println("Asignaturas que son de nivel SEGUNDO:" + asigPorNivel);

        // CONSULTA 2 Por contiene texto determinado
        List<Asignatura> asigPorTextoDet = this.asignaturaService.buscarPorTextoDeterminado("Ciencias");

        System.out.println("Asignaturas que contienen el texto Ciencias en su nombre:" + asigPorTextoDet);


        System.out.println("Numero de asignaturas registradas:"+ this.asignaturaService.contar());
        


        //Instancia Estudiante

        Estudiante estudiante = new Estudiante();
        estudiante.setCedula("1750190181"); 
        estudiante.setNombre("Anthony Joseph Guañuna Chorlango");
        estudiante.setMateriasMatriculadas(5);


        //Creacion
        this.estudianteService.insertar(estudiante);
        //Actualizacion
        estudiante.setNombre("Pepito");
        this.estudianteService.actualizar(estudiante);
        //Eliminacion
        this.estudianteService.borrar(estudiante);



        return 0;

    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}
