package estudiantes.com.domain.ports.out;

import estudiantes.com.domain.model.Estudiante;

import java.util.List;
import java.util.Optional;

public interface EstudianteRepository {

    Estudiante guardar(Estudiante estudiante);
    Optional<Estudiante> buscarPorId(Long id);
    List<Estudiante> listar();
    void eliminar(Long id);
}
