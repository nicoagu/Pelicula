package com.catalogo.pelicula.controller;
import com.catalogo.pelicula.service.catalogoservice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/catalogo")
public class catalogocontroller {
    private final catalogoservice service;
    public catalogocontroller(catalogoservice service) {
        this.service = service;
    }
    @GetMapping("/catalogo") 
    public List<String> lista() {
        return service.lista();
    }
    @PostMapping("/agregarpelicula")
    public ResponseEntity<String> agregar(@RequestBody Map<String, String> body) {
        try {
            String nombre = body.get("nombre");
            service.agregar(nombre);
            return ResponseEntity.ok("Película agregada correctamente.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage()); 
        }
    }
    @DeleteMapping("/eliminarpelicula/{nombre}")
    public ResponseEntity<String> eliminar(@PathVariable String nombre) {
        try {
            service.eliminar(nombre);
            return ResponseEntity.ok("Película eliminada correctamente.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @PutMapping("/modificarpelicula")
    public ResponseEntity<String> modificar(@RequestBody Map<String, String> body) {
        try {
            String antiguo = body.get("antiguo");
            String nuevo = body.get("nuevo");
            service.modificar(antiguo, nuevo);
            return ResponseEntity.ok("Película modificada correctamente.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @GetMapping("/buscar/{nombre}")
    public ResponseEntity<String> buscarpeliculas(@PathVariable String nombre) {
        try {
            String resultado = service.buscarpeliculas(nombre);
            return ResponseEntity.ok(resultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}