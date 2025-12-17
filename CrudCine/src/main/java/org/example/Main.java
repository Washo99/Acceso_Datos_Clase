package org.example;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PeliculaDAO dao = new PeliculaDAO();

        int opcion = 0;

        do {
            System.out.println("**** GESTIÓN DE PELÍCULAS ****");
            System.out.println("1. Insertar película");
            System.out.println("2. Listar todas");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Actualizar película");
            System.out.println("5. Eliminar película");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1 -> insertar(sc, dao);

                case 2 -> listar(dao);

                case 3 -> buscar(sc, dao);

                case 4 -> actualizar(sc, dao);

                case 5 -> eliminar(sc, dao);

                case 0 -> System.out.println("Saliendo...");

                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }




    // INSERTAR

    private static void insertar(Scanner sc, PeliculaDAO dao) {

        System.out.println("**** INSERTAR PELÍCULA ****");

        System.out.print("Título: ");
        String titulo = sc.nextLine();

        System.out.print("Duración (minutos): ");
        int dur = Integer.parseInt(sc.nextLine());

        System.out.print("Género: ");
        String genero = sc.nextLine();

        System.out.print("Clasificación: ");
        String clas = sc.nextLine();

        System.out.print("Director: ");
        String director = sc.nextLine();

        System.out.print("Sinopsis: ");
        String sinopsis = sc.nextLine();

        System.out.print("Fecha estreno (YYYY-MM-DD): ");
        LocalDate estreno = LocalDate.parse(sc.nextLine());

        System.out.print("Popularidad (0-100): ");
        int pop = Integer.parseInt(sc.nextLine());

        boolean activo = true; // siempre activa al crear
        LocalDate fechaBaja = null;

        Pelicula p = new Pelicula(0, titulo, dur, genero, clas, director, sinopsis, estreno, pop, activo, fechaBaja);

        if (dao.insertar(p)) {
            System.out.println("Película insertada correctamente.");
        } else {
            System.out.println("Error insertando película.");
        }
    }




    // LISTAR

    private static void listar(PeliculaDAO dao) {

        System.out.println("**** LISTADO DE PELÍCULAS ****");

        List<Pelicula> lista = dao.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("No hay películas registradas.");
            return;
        }

        for (Pelicula p : lista) {
            System.out.println(
                    p.getIdPelicula() + " - " + p.getTitulo() + " (" + p.getGenero() + ") Estreno: " + p.getFechaEstreno()
            );
        }
    }




    // BUSCAR

    private static void buscar(Scanner sc, PeliculaDAO dao) {

        System.out.print("ID de película a buscar: ");
        int id = Integer.parseInt(sc.nextLine());

        Pelicula p = dao.buscarPorId(id);

        if (p == null) {
            System.out.println("No existe una película con ese ID.");
        } else {
            System.out.println("**** DATOS DE LA PELÍCULA ****");
            System.out.println("ID: " + p.getIdPelicula());
            System.out.println("Título: " + p.getTitulo());
            System.out.println("Duración: " + p.getDuracionMinutos());
            System.out.println("Género: " + p.getGenero());
            System.out.println("Clasificación: " + p.getClasificacion());
            System.out.println("Director: " + p.getDirector());
            System.out.println("Sinopsis: " + p.getSinopsis());
            System.out.println("Estreno: " + p.getFechaEstreno());
            System.out.println("Popularidad: " + p.getPopularidad());
            System.out.println("Activo: " + p.isActiva());
            System.out.println("Fecha baja: " + p.getFechaBaja());
        }
    }




   // ACTUALIZAR

    private static void actualizar(Scanner sc, PeliculaDAO dao) {

        System.out.print("ID de película a actualizar: ");
        int id = Integer.parseInt(sc.nextLine());

        Pelicula p = dao.buscarPorId(id);

        if (p == null) {
            System.out.println("No existe una película con ese ID.");
            return;
        }

        System.out.println("**** ACTUALIZANDO PELÍCULA (" + p.getTitulo() + ") ****");

        System.out.print("Nuevo título (" + p.getTitulo() + "): ");
        String titulo = sc.nextLine();
        if (!titulo.isBlank()) p.setTitulo(titulo);

        System.out.print("Duración (" + p.getDuracionMinutos() + "): ");
        String dur = sc.nextLine();
        if (!dur.isBlank()) p.setDuracionMinutos(Integer.parseInt(dur));

        System.out.print("Género (" + p.getGenero() + "): ");
        String gen = sc.nextLine();
        if (!gen.isBlank()) p.setGenero(gen);

        System.out.print("Clasificación (" + p.getClasificacion() + "): ");
        String clas = sc.nextLine();
        if (!clas.isBlank()) p.setClasificacion(clas);

        System.out.print("Director (" + p.getDirector() + "): ");
        String dir = sc.nextLine();
        if (!dir.isBlank()) p.setDirector(dir);

        System.out.print("Sinopsis (actual): ");
        String sin = sc.nextLine();
        if (!sin.isBlank()) p.setSinopsis(sin);

        System.out.print("Fecha estreno (" + p.getFechaEstreno() + "): ");
        String fe = sc.nextLine();
        if (!fe.isBlank()) p.setFechaEstreno(LocalDate.parse(fe));

        System.out.print("Popularidad (" + p.getPopularidad() + "): ");
        String pop = sc.nextLine();
        if (!pop.isBlank()) p.setPopularidad(Integer.parseInt(pop));

        System.out.print("Activo? (" + p.isActiva() + ") (S/N): ");
        String act = sc.nextLine();
        if (!act.isBlank()) p.setActiva(act.equalsIgnoreCase("S"));

        System.out.print("Fecha baja (" + p.getFechaBaja() + ") (YYYY-MM-DD o vacío): ");
        String fb = sc.nextLine();
        if (!fb.isBlank()) p.setFechaBaja(LocalDate.parse(fb));

        if (dao.actualizar(p)) {
            System.out.println("Película actualizada.");
        } else {
            System.out.println("Error actualizando película.");
        }
    }




    //ELIMINAR

    private static void eliminar(Scanner sc, PeliculaDAO dao) {

        System.out.print("ID de película a eliminar: ");
        int id = Integer.parseInt(sc.nextLine());

        if (dao.eliminar(id)) {
            System.out.println("Película eliminada.");
        } else {
            System.out.println("Error eliminando película.");
        }
    }

}

