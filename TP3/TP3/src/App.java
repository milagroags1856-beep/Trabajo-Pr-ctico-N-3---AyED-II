import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Carrera carrera1 = new Carrera("Ingeniería en Sistemas", 10);
       Universidad universidad = new Universidad();

        Profesor[] profesores = new Profesor[10];
        Personal[] personales = new Personal[10];
        Materia[] materias = new Materia[20];

        int opMenu = 0, edad, cantMaterias, exp;
        float calificacion;
        String nombre, apellido, documento, nombreMat, codigoMat, especialidad, departamento, puesto, fechaIng,legajo;
        
        // =========================================================
        //          Ejecución automática de pruebas
        // =========================================================
        // 1. Crear varios estudiantes
        Estudiante e4 = new Estudiante("Carlos", "Gomez", 20, carrera1.getNombre(), 0f, 3, "11111111");
        e4.setLegajo("LQ33");
        Estudiante e5 = new Estudiante("Sofia", "Torres", 19, carrera1.getNombre(), 0f, 3, "22222222");
        e5.setLegajo("QL33");
        Estudiante e6 = new Estudiante("Lucas", "Diaz", 22, carrera1.getNombre(), 0f, 3, "33333333");
        e6.setLegajo("CD12");

        // 2. Insertarlos en el array (como antes)
      carrera1.agregarEstudiante(e4);
        carrera1.agregarEstudiante(e5);
        carrera1.agregarEstudiante(e6);

        // 3. Insertarlos también en el índice hash
        System.out.println("Insertando en Tabla Hash...");
        universidad.registrarEstudiante(e4);
        universidad.registrarEstudiante(e5);
        universidad.registrarEstudiante(e6);
        // 4. Probar búsquedas por legajo
        System.out.println("\n--- Probando Búsqueda ---");

        String[] legajosBuscados = {"BA12", "QL33", "CD12", "XX99"}; // XX99 no existe, para probar el caso negativo

        // 5. Mostrar resultados
        for (String legajoBuscado : legajosBuscados) {
            System.out.println("Buscando legajo: " + legajoBuscado);
            Estudiante encontrado = universidad.buscarPorLegajo(legajoBuscado);
            if (encontrado != null) {
                System.out.println("Resultado: Se encontró a " + encontrado.getNombre() + " " + encontrado.getApellido());
            } else {
                System.out.println("Resultado: El legajo " + legajoBuscado + " no existe.");
            }
        }
        System.out.println("===========================\n");
        
        // 4. Probar búsquedas por legajo
        /*System.out.println("\n--- Probando Búsqueda ---");
        String legajoBuscado = "BA12";
        System.out.println("Buscando legajo: " + legajoBuscado);
        Estudiante encontrado = universidad.buscarPorLegajo(legajoBuscado);

        // 5. Mostrar resultados
        if (encontrado != null) {
            System.out.println("Resultado: Se encontró a " + encontrado.getNombre() + " " + encontrado.getApellido());
        } else {
            System.out.println("Resultado: El legajo " + legajoBuscado + " no existe.");
        }
        System.out.println("===========================\n");*/

        // =========================================================
        // A PARTIR DE ACÁ COMIENZA TU MENÚ ORIGINAL
        // =========================================================
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1- Agregar Estudiante");
            System.out.println("2- Agregar Profesor");
            System.out.println("3- Agregar Personal");
            System.out.println("4- Crear Materia y asignarle un Profesor");
            System.out.println("5- Asignar Materia a Estudiante (con nota)");
            System.out.println("6- Mostrar Promedios");
            System.out.println("7- Listar Estudiantes");
            System.out.println("8- Listar Profesores");
            System.out.println("9- Listar Personal");
            System.out.println("10- Buscar Estudiante por Legajo");
            System.out.println("11- Salir");
            System.out.print("Su Opcion --> ");

            opMenu = scan.nextInt();
            scan.nextLine();

            switch (opMenu) {
                case 1: // AGREGAR ESTUDIANTE
                    System.out.println("\n--- DATOS ESTUDIANTE ---");
                    System.out.print("Nombre: "); nombre = scan.nextLine();
                    System.out.print("Apellido: "); apellido = scan.nextLine();
                    System.out.print("DNI: "); documento = scan.nextLine();
                    System.out.print("Edad: "); edad = scan.nextInt();
                    System.out.print("Cant. Materias: "); cantMaterias = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Legajo: "); legajo = scan.nextLine();
                    Estudiante est = new Estudiante(nombre, apellido, edad, carrera1.getNombre(), 0f, cantMaterias, documento);
                    est.setLegajo(legajo); 
                    carrera1.agregarEstudiante(est);
                    universidad.registrarEstudiante(est);
                    System.out.println("Estudiante agregado correctamente.");
                    break;

                case 2: // AGREGAR PROFESOR
                    System.out.println("\n--- DATOS PROFESOR ---");
                    System.out.print("Nombre: "); nombre = scan.nextLine();
                    System.out.print("Apellido: "); apellido = scan.nextLine();
                    System.out.print("DNI: "); documento = scan.nextLine();
                    System.out.print("Edad: "); edad = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Especialidad: "); especialidad = scan.nextLine();
                    System.out.print("Experiencia (años): "); exp = scan.nextInt();
                    System.out.print("Cupo Materias: "); cantMaterias = scan.nextInt();
                    scan.nextLine();
                    Profesor prof = new Profesor(especialidad, exp, cantMaterias, nombre, apellido, documento, edad);
                    boolean guardadoProf = false;
                    for (int i = 0; i < profesores.length; i++) {
                        if (profesores[i] == null) {
                            profesores[i] = prof;
                            guardadoProf = true;
                            break;
                        }
                    }
                    if (guardadoProf) {
                        System.out.println("Profesor agregado correctamente.");
                    } else {
                        System.out.println("No hay espacio para más profesores.");
                    }
                    break;

                case 3: // AGREGAR PERSONAL
                    System.out.println("\n--- DATOS PERSONAL ---");
                    System.out.print("Nombre: "); nombre = scan.nextLine();
                    System.out.print("Apellido: "); apellido = scan.nextLine();
                    System.out.print("DNI: "); documento = scan.nextLine();
                    System.out.print("Edad: "); edad = scan.nextInt();
                    scan.nextLine();
                    System.out.print("Departamento: "); departamento = scan.nextLine();
                    System.out.print("Puesto: "); puesto = scan.nextLine();
                    System.out.print("Fecha Ingreso (DD/MM/AAAA): "); fechaIng = scan.nextLine();
                    Personal pers = new Personal(departamento, puesto, fechaIng, nombre, apellido, documento, edad);
                    boolean guardadoPers = false;
                    for (int i = 0; i < personales.length; i++) {
                        if (personales[i] == null) {
                            personales[i] = pers;
                            guardadoPers = true;
                            break;
                        }
                    }
                    if (guardadoPers) {
                        System.out.println("Personal agregado correctamente.");
                    } else {
                        System.out.println("No hay espacio para más personal.");
                    }
                    break;

                case 4: // CREAR MATERIA Y ASIGNARLE UN PROFESOR
                    System.out.println("\n--- DATOS MATERIA ---");
                    System.out.print("Nombre Materia: "); nombreMat = scan.nextLine();
                    System.out.print("Codigo: "); codigoMat = scan.nextLine();
                    Materia mat = new Materia(nombreMat, codigoMat, 4, 0f);

                    // Mostrar profesores disponibles para asignar
                    System.out.println("Profesores disponibles:");
                    boolean hayProfe = false;
                    for (int i = 0; i < profesores.length; i++) {
                        if (profesores[i] != null) {
                            System.out.println((i+1) + "- " + profesores[i].getNombre() + " " + profesores[i].getApellido());
                            hayProfe = true;
                        }
                    }
                    if (hayProfe) {
                        System.out.print("Seleccione número de profesor (0 para ninguno): ");
                        int numProfe = scan.nextInt() - 1;
                        scan.nextLine();
                        if (numProfe >= 0 && numProfe < profesores.length && profesores[numProfe] != null) {
                            mat.setProfesor(profesores[numProfe]);
                            profesores[numProfe].asignarMateria(mat);
                            System.out.println("Profesor asignado a la materia.");
                        }
                    } else {
                        System.out.println("No hay profesores cargados, materia sin profesor.");
                        scan.nextLine();
                    }
                    // Guardar la materia
                    boolean guardadaMat = false;
                    for (int i = 0; i < materias.length; i++) {
                        if (materias[i] == null) {
                            materias[i] = mat;
                            guardadaMat = true;
                            break;
                        }
                    }
                    if (guardadaMat) {
                        System.out.println("Materia creada correctamente.");
                    } else {
                        System.out.println("No hay espacio para más materias.");
                    }
                    break;

                case 5: // ASIGNAR MATERIA A ESTUDIANTE CON NOTA
                    System.out.print("\nNombre del Estudiante: "); nombre = scan.nextLine();
                    Estudiante alu = carrera1.obtenerEstudiante(nombre);
                    if (alu != null) {
                        // Mostrar materias disponibles
                        System.out.println("Materias disponibles:");
                        boolean hayMat = false;
                        for (int i = 0; i < materias.length; i++) {
                            if (materias[i] != null) {
                                System.out.println((i+1) + "- " + materias[i].getNombre());
                                hayMat = true;
                            }
                        }
                        if (hayMat) {
                            System.out.print("Seleccione número de materia: ");
                            int numMat = scan.nextInt() - 1;
                            scan.nextLine();
                            if (numMat >= 0 && numMat < materias.length && materias[numMat] != null) {
                                System.out.print("Nota: "); calificacion = scan.nextFloat();
                                scan.nextLine();
                                materias[numMat].setCalificacion(calificacion);
                                alu.agregarMateria(materias[numMat]);
                                System.out.println("Materia asignada con nota correctamente.");
                            } else {
                                System.out.println("Número inválido.");
                            }
                        } else {
                            System.out.println("No hay materias creadas. Primero use la opción 4.");
                        }
                    } else {
                        System.out.println("No se encontró al estudiante.");
                    }
                    break;

                case 6: // MOSTRAR PROMEDIOS
                    System.out.println("\n--- PROMEDIOS ---");
                    boolean hayEst = false;
                    for (Estudiante e : carrera1.getEstudiantes()) {
                        if (e != null) {
                            System.out.println(e.getNombre() + " " + e.getApellido() + ": " + e.calcularPromedio());
                            hayEst = true;
                        }
                    }
                    if (!hayEst) System.out.println("No hay estudiantes cargados.");
                    break;

                case 7: // LISTAR ESTUDIANTES
                    System.out.println("\n--- ESTUDIANTES ---");
                    carrera1.listarEstudiantes();
                    break;

                case 8: // LISTAR PROFESORES
                    System.out.println("\n--- PROFESORES ---");
                    boolean hayProfes = false;
                    for (int i = 0; i < profesores.length; i++) {
                        if (profesores[i] != null) {
                            System.out.println("- " + profesores[i].toString());
                            hayProfes = true;
                        }
                    }
                    if (!hayProfes) System.out.println("No hay profesores cargados.");
                    break;

                case 9: // LISTAR PERSONAL
                    System.out.println("\n--- PERSONAL ---");
                    boolean hayPersonal = false;
                    for (int i = 0; i < personales.length; i++) {
                        if (personales[i] != null) {
                            System.out.println("- " + personales[i].toString());
                            hayPersonal = true;
                        }
                    }
                    if (!hayPersonal) System.out.println("No hay personal cargado.");
                    break;
                case 10:
                    System.out.println("\n--- BÚSQUEDAS DE LEGAJOS ---");
                    System.out.print("Ingrese el legajo a buscar: ");
                    legajo = scan.nextLine();
                    Estudiante resultado = universidad.buscarPorLegajo(legajo);
                    if (resultado != null) {
                        System.out.println("Estudiante encontrado: " + resultado.getNombre() + " " + resultado.getApellido());
                    } else {
                        System.out.println("No se encontró ningún estudiante con ese legajo.");
                    }
                    break;

                case 11: // SALIR
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }

        } while (opMenu != 11);

        scan.close();
    }
}