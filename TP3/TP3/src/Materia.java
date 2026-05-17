public class Materia {
    // atributos
    private String nombre;
    private String codigo;
    private int creditos;
    private float calificacion;
    private Profesor profesor;

    // constructor
    public Materia (String nombre, String codigo, int creditos, float calificacion) {
        setNombre(nombre);
        setCodigo(codigo);
        setCreditos(creditos);
        setCalificacion(calificacion);
    }

    // getters
    public String getNombre(){
        return nombre;
    }

    public String getCodigo(){
        return codigo;
    }

    public int getCreditos(){
        return creditos;
    }

    public float getCalificacion(){
        return calificacion;
    }

    public Profesor getProfesor(){
        return profesor;
    }

    // setters

    public void setNombre (String nombre) {
        this.nombre=nombre;
    }

    public void setCodigo (String codigo) {
        this.codigo=codigo;
    }

    public void setCreditos (int creditos) {
        this.creditos=creditos;
    }

    public void setCalificacion (float calificacion) {
        this.calificacion=calificacion;
    }

    public void setProfesor(Profesor profesor){
        this.profesor=profesor;
    }


    public String toString() {
        String nombreProfe = "Sin asignar";
        if (this.profesor != null) {
            nombreProfe = this.profesor.getNombre() + " " + this.profesor.getApellido();
        }
        
        return "Materia: " + nombre + " | Código: " + codigo + " | Créditos: " + creditos + " | Calificación: " + calificacion + " | Profesor: " + nombreProfe;
    }
    
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Materia)) return false;
        Materia otraMateria = (Materia) obj;
        return this.codigo.equals(otraMateria.getCodigo()); // Comparamos por el código de la materia
    }

    public int hashCode() {
        return codigo.hashCode();
    }

}
