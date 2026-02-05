package com.cursoapi.controlador;

import com.cursoapi.Model.Estudiante;
import com.cursoapi.servicio.EstudianteServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")

public class EstudianteControlador {

    private final EstudianteServicio estudianteServicio;
    public EstudianteControlador(EstudianteServicio estudianteServicio){
        this.estudianteServicio = estudianteServicio;
    }

    @GetMapping
    public ResponseEntity <List<Estudiante>> getEstudiante(){
        return new ResponseEntity<>(estudianteServicio.buscarTodos(), HttpStatus.OK) ;
    }

    @PostMapping
                                //MAPEA EL BODY A NUESTRO OBJT
    public ResponseEntity<String> postEstudiante(@RequestBody Estudiante estudiante){
        return new ResponseEntity<>("Hola nuevo estudiantes " + estudiante.getNombre(), HttpStatus.CREATED) ;
    }

    @DeleteMapping("{matricula}")
    public String deleteEstudiante(@PathVariable String matricula){
        return "Hola estudiante eliminado";
    }

    @PutMapping ("{matricula}")
    public String actualizarEstudiante(@PathVariable String matricula, @RequestBody Estudiante estudiante){
        return "Hola estudiante actualizador";
    }


}
