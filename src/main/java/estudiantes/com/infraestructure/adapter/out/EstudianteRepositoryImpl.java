package estudiantes.com.infraestructure.adapter.out;

import estudiantes.com.domain.model.Estudiante;
import estudiantes.com.domain.ports.out.EstudianteRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public class EstudianteRepositoryImpl implements EstudianteRepository {

     private final JpaEstudianteRepository jpaRepo;

     public EstudianteRepositoryImpl(JpaEstudianteRepository jpaRepo ){
         this.jpaRepo=jpaRepo;
     }

    @Override
    public Estudiante guardar(Estudiante estudiante) {
        EstudianteEntity entity = new EstudianteEntity();
        entity.setNombre(estudiante.getNombre());
        entity.setCorreo(estudiante.getCorreo());

        EstudianteEntity saved = jpaRepo.save(entity);
        return new Estudiante(saved.getId(), saved.getNombre(), saved.getCorreo());
    }

    @Override
    public Optional<Estudiante> buscarPorId(Long id) {
        return jpaRepo.findById(id)
                .map(e -> new Estudiante(e.getId(), e.getNombre(), e.getCorreo()));
    }

    @Override
    public List<Estudiante> listar() {
        return jpaRepo.findAll().stream()
                .map(e -> new Estudiante(e.getId(), e.getNombre(), e.getCorreo()))
                .toList();
    }

    @Override
    public void eliminar(Long id) {
        jpaRepo.deleteById(id);

    }
}
