package ec.edu.uce.pa.paquete.infraestructure.persistence;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.domain.model.Auditoria;
import ec.edu.uce.pa.paquete.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional 
public class AuditoriaRepositoryImpl implements AuditoriaRepository {
    @Inject
    EntityManager entityManager;

    @Override
    public void create(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }

  
}
