package com.cursoapi.repositorio;

import com.cursoapi.Model.Estudiante;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
    public class EstudianteRepositorio {

    private final List<Estudiante> estudiantes = new ArrayList<>(
            List.of(
                    new Estudiante("Max","Garcia","123456", 19),
                    new Estudiante("Manuel", "Riveros","654321",19),
                    new Estudiante("Mariana", "Flores","158345",19)
            )
    );

    public List<Estudiante> buscarTodos(){
        return estudiantes;
    }
}
