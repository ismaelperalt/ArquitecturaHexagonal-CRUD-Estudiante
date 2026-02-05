package estudiantes.com.infraestructure.adapter.out;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaEstudianteRepository extends JpaRepository<EstudianteEntity,Long> {

}
