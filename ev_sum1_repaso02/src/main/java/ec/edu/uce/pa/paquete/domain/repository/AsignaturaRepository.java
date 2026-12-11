package ec.edu.uce.pa.paquete.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Asignatura;

public interface AsignaturaRepository {
    public void create(Asignatura asignatura);

    public Optional<Asignatura> read(Integer id);

    public void update(Asignatura asignatura);

    public void delete(Asignatura asignatura);


    //consultar asignaturas por nivel
    public List<Asignatura> readByLevel(String nivel);

    //contenga un texto determinado
    public List<Asignatura> readByDeterminatedText(String texto);

    //contar numero de asignaturas
    public Long count();
    
}
