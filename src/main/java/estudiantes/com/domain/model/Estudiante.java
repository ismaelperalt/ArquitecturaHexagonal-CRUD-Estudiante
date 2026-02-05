package estudiantes.com.domain.model;

import lombok.Getter;
@Getter
public class Estudiante {


    private Long id;
    private String nombre;
    private String correo;

    public Estudiante(Long id, String nombre, String correo){
        this.id= id;
        this.nombre= nombre;
        this.correo= correo;

    }

}
