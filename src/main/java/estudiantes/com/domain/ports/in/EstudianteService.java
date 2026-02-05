package estudiantes.com.domain.ports.in;

import estudiantes.com.domain.model.Estudiante;

import java.util.List;

public interface EstudianteService {
    Estudiante crear(Estudiante estudiante);
    List<Estudiante> listar();
    Estudiante obtenerPorId(Long id);
    void eliminar(Long id);

}
