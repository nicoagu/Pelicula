package com.catalogo.pelicula.service;
import com.catalogo.pelicula.repository.catalogorepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class catalogoservice {
    private final catalogorepository repository;
    public catalogoservice(catalogorepository repository){
        this.repository = repository;
    }
    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la película no puede estar vacío ni ser nulo.");
        }
    }
    public List<String> lista() {
        return repository.obtenercatalogo();
    }
    public void agregar(String nombre) {
        validarNombre(nombre);
        if (repository.obtenercatalogo().contains(nombre)) {
            throw new IllegalArgumentException("Error: La película '" + nombre + "' ya existe en el catálogo.");
        }
        repository.agregarpelicula(nombre);
    }
    public void eliminar(String nombre) {
        validarNombre(nombre);
        if (!repository.obtenercatalogo().contains(nombre)) {
            throw new IllegalArgumentException("Error: No se puede eliminar. La película '" + nombre + "' no existe.");
        }
        repository.eliminarpelicula(nombre);
    }
    public void modificar(String antiguo, String nuevo) {
        validarNombre(antiguo);
        validarNombre(nuevo);
        if (!repository.obtenercatalogo().contains(antiguo)) {
            throw new IllegalArgumentException("Error: No se puede modificar. La película '" + antiguo + "' no existe.");
        }
        if (repository.obtenercatalogo().contains(nuevo)) {
            throw new IllegalArgumentException("Error: El nuevo nombre '" + nuevo + "' ya está registrado.");
        }
        repository.modificarpelicula(antiguo, nuevo);
    }
    public String buscarpeliculas(String nombre) {
        validarNombre(nombre);
        if (repository.obtenercatalogo().contains(nombre)) {
            return "Éxito: La película '" + nombre + "' se encuentra en el catálogo.";
        } else {
            return "Aviso: La película '" + nombre + "' no ha sido encontrada en el catálogo.";
        }
    }
}
