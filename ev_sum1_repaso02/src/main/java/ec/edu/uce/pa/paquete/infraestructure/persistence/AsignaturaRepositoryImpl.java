package ec.edu.uce.pa.paquete.infraestructure.persistence;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Asignatura;
import ec.edu.uce.pa.paquete.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class AsignaturaRepositoryImpl implements AsignaturaRepository {
    @Inject
    EntityManager entityManager;

    @Override
    public void create(Asignatura asignatura) {
        this.entityManager.persist(asignatura);
    }

    @Override
    public Optional<Asignatura> read(Integer id) {
        Asignatura asignatura = this.entityManager.find(Asignatura.class, id);
        return Optional.ofNullable(asignatura);
    }

    @Override
    public void update(Asignatura asignatura) {
        this.entityManager.merge(asignatura);
    }

    @Override
    public void delete(Asignatura asignatura) {
        this.entityManager.remove(asignatura);
    }

    @Override
    public List<Asignatura> readByLevel(String nivel) {
        TypedQuery query = this.entityManager.createQuery("SELECT a FROM Asignatura a WHERE a.nivel = :nivelParametro",
                Asignatura.class);
        query.setParameter("nivelParametro", nivel);
        return query.getResultList();
    }

    @Override
    public List<Asignatura> readByDeterminatedText(String texto) {
        Query query = this.entityManager.createNativeQuery(
                "SELECT * FROM asignaturas a WHERE a.asig_nombre ILIKE :textoParametro", Asignatura.class);
        query.setParameter("textoParametro", "%" + texto + "%");
        return query.getResultList();
    }

    @Override
    public Long count() {
        Query query = this.entityManager.createNamedQuery("Asignatura.contarRegistrados");
        return (Long) query.getSingleResult();
    }

}
