package com.catalogo.pelicula.repository;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class catalogorepository {
    private List<String> peliculas = new ArrayList<>();
    public catalogorepository(){
        peliculas.add("minecraft");
        peliculas.add("ted");
        peliculas.add("los simpson");
        peliculas.add("encanto");
        peliculas.add("spirit");
        peliculas.add("angry birds");
    }
    public List<String> obtenercatalogo(){
        return peliculas;
    }
    public void agregarpelicula(String nombre){
        peliculas.add(nombre);
    }
    public void eliminarpelicula(String nombre){
        peliculas.remove(nombre);
    }
    public void modificarpelicula(String antiguo, String nuevo) {
     int index = peliculas.indexOf(antiguo);
     if (index != -1){
            peliculas.set(index, nuevo);
        }
    }
    public String buscarpeliculas(String nombre){
        if (peliculas.contains(nombre)) {
            return nombre;
        }
        return "no encontrada";
    }

}
