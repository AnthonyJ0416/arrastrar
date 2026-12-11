package ec.edu.uce.pa.paquete.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Estudiante;
import ec.edu.uce.pa.paquete.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {
    @Inject
    EstudianteRepository estudianteRepository;

    public void insertar(Estudiante estudiante) {
        this.estudianteRepository.create(estudiante);
    }

    public Optional<Estudiante> buscar(Integer id) {
        return this.estudianteRepository.read(id);
    }

    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.update(estudiante);
    }

    public void borrar(Estudiante estudiante) {
        this.estudianteRepository.delete(estudiante);
    }

}
