package ec.edu.uce.pa.paquete.infraestructure.persistence;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Estudiante;
import ec.edu.uce.pa.paquete.domain.repository.EstudianteRepository;
import ec.edu.uce.pa.paquete.infraestructure.interceptor.AuditarOperacion;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class EstudianteRepositoryImpl implements EstudianteRepository {
    @Inject
    EntityManager entityManager;

    @AuditarOperacion
    @Override
    public void create(Estudiante estudiante) {
        this.entityManager.persist(estudiante);
    }

    @AuditarOperacion
    @Override
    public Optional<Estudiante> read(Integer id) {
        Estudiante estudiante = this.entityManager.find(Estudiante.class, id);
        return Optional.ofNullable(estudiante);
    }

    @AuditarOperacion
    @Override
    public void update(Estudiante estudiante) {
        this.entityManager.merge(estudiante);
    }

    @AuditarOperacion
    @Override
    public void delete(Estudiante estudiante) {

        Estudiante entidad = this.entityManager.merge(estudiante);

        this.entityManager.remove(entidad);
    }

}
