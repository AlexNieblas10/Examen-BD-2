package org.alex.examen2;

import org.alex.examen2.dao.SuperHeroeDAO;
import org.alex.examen2.entity.IdentidadSecreta;
import org.alex.examen2.entity.SuperHeroe;
import org.alex.examen2.entity.Universo;
import org.alex.examen2.util.JPAUtil;

public class JPASuperHeroe {

    public static void main(String[] args) {
        SuperHeroeDAO dao = new SuperHeroeDAO();

        try {
            System.out.println("=== Insertando superhéroes ===");

            SuperHeroe spiderman = new SuperHeroe(
                "Spider Man",
                Universo.MARVEL,
                new IdentidadSecreta("Peter Parker", "Nueva York", "Fotografo"),
                "Con gran poder viene gran responsabilidad"
            );
            dao.insertar(spiderman);

            SuperHeroe batman = new SuperHeroe(
                "Batman",
                Universo.DC,
                new IdentidadSecreta("Bruce Wayne", "Gotham", "Empresario"),
                "Yo soy la noche"
            );
            dao.insertar(batman);

            SuperHeroe ironman = new SuperHeroe(
                "Iron Man",
                Universo.MARVEL,
                new IdentidadSecreta("Tony Stark", "Malibu", "Ingeniero"),
                "Yo soy Iron Man"
            );
            dao.insertar(ironman);

            System.out.println("Superhéroes insertados correctamente.\n");

            System.out.println("=== Listado de superhéroes ===");
            listarSuperHeroes(dao);

            System.out.println("\n=== Modificando a Spider-Man ===");
            spiderman.getIdentidadSecreta().setOcupacion("Cientifico");
            dao.actualizar(spiderman);
            System.out.println("Spider Man actualizado.\n");

            System.out.println("=== Listado después de modificar ===");
            listarSuperHeroes(dao);

            System.out.println("\n=== Eliminando a Iron Man ===");
            dao.eliminar(ironman.getId());
            System.out.println("Iron Man eliminado.\n");

            System.out.println("=== Listado después de eliminar ===");
            listarSuperHeroes(dao);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JPAUtil.close();
        }
    }

    private static void listarSuperHeroes(SuperHeroeDAO dao) {
        dao.listar().forEach(heroe -> {
            System.out.println("ID: " + heroe.getId());
            System.out.println("Nombre: " + heroe.getNombre());
            System.out.println("Universo: " + heroe.getUniverso());
            System.out.println("Identidad Secreta: " + heroe.getIdentidadSecreta().getNombreReal());
            System.out.println("Ciudad: " + heroe.getIdentidadSecreta().getCiudad());
            System.out.println("Ocupación: " + heroe.getIdentidadSecreta().getOcupacion());
            System.out.println("Frase icónica: " + heroe.getFraseIconica());
            System.out.println("-----------------------------------");
        });
    }
}
