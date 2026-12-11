package ec.edu.uce.pa.paquete.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Asignatura;
import ec.edu.uce.pa.paquete.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AsignaturaService {
    @Inject
    AsignaturaRepository asignaturaRepository;

    public void insertar(Asignatura asignatura) {
        this.asignaturaRepository.create(asignatura);
    }

    public Optional<Asignatura> buscar(Integer id) {
        return this.asignaturaRepository.read(id);
    }

    public void actualizar(Asignatura asignatura) {
        this.asignaturaRepository.update(asignatura);
    }

    public void borrar(Asignatura asignatura) {
        this.asignaturaRepository.delete(asignatura);
    }

    public List<Asignatura> buscarPorNivel(String nivel) {
        return this.asignaturaRepository.readByLevel(nivel);

    }

    public List<Asignatura> buscarPorTextoDeterminado(String texto) {
        return this.asignaturaRepository.readByDeterminatedText(texto);
    }

    public Long contar() {
        return this.asignaturaRepository.count();
    }

}
