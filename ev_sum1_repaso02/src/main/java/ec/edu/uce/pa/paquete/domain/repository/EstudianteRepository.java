package ec.edu.uce.pa.paquete.domain.repository;

import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Estudiante;

public interface EstudianteRepository {
    public void create(Estudiante estudiante);

    public Optional<Estudiante> read(Integer id);

    public void update(Estudiante estudiante);

    public void delete(Estudiante estudiante);

}
