public class Universidad {
    // Atributos
    private String nombre;
    private String direccion;
    private Estudiante[] estudiantes;
    private IndiceEstudiantes indice;

    public Universidad (String nombre, String direccion, int cantidadAlumnos) {
        setNombre(nombre);
        setDireccion(direccion);
        this.indice = new IndiceEstudiantes(17, 0.7); // Inicializamos el índice con el tamaño y factor de carga
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }

    public void setDireccion(String direccion) {
        this.direccion=direccion;
    }

    public String getNombre(){
        return nombre;
    }

    public String getDireccion () {
        return direccion;
    }

    public Estudiante[] getEstudiantes() {
        return estudiantes; // toda la lista
    }

    public String toString() {
        return "Universidad: " + nombre + " | Dirección: " + direccion;
    }

    // Método modificado para registrar en el hash
    public void registrarEstudiante(Estudiante e) {
        // (Acá podés dejar tu código anterior si también lo guardabas en otro lado)
        indice.insertar(e); // Nueva inserción en la tabla hash
    }
    
    // Método para buscar usando el hash
    public Estudiante buscarPorLegajo(String legajo) {
        return indice.buscar(legajo);
    }

    public Universidad(){
        this.indice = new IndiceEstudiantes(17, 0.7); // Inicializamos el índice con el tamaño y factor de carga
    }
    

}
