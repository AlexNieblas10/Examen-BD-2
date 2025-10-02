package org.alex.examen2.dao;

import org.alex.examen2.entity.SuperHeroe;
import java.util.List;

public interface ISuperHeroeDAO {

    void insertar(SuperHeroe e);

    void actualizar(SuperHeroe e);

    void eliminar(Long id);

    SuperHeroe buscar(Long id);

    List<SuperHeroe> listar();
}
