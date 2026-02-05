package estudiantes.com.domain.service;

import estudiantes.com.domain.model.Estudiante;
import estudiantes.com.domain.ports.in.EstudianteService;
import estudiantes.com.domain.ports.out.EstudianteRepository;

import java.util.List;

public class EstidianteServiceImpl implements EstudianteService {

    private EstudianteRepository repository;

    public EstidianteServiceImpl (EstudianteRepository repository){
        this.repository=repository;
    }

    @Override
    public Estudiante crear(Estudiante estudiante) {
        return repository.guardar(estudiante);
    }

    @Override
    public List<Estudiante> listar() {
        return repository.listar();
    }

    @Override
    public Estudiante obtenerPorId(Long id) {
        return repository.buscarPorId(id).orElseThrow();

    }

    @Override
    public void eliminar(Long id) {
        repository.eliminar(id);


    }
}
