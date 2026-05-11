public class Personal extends Persona{
    private String departamento;
    private String puesto;
    private String fechaIngreso;

    public Personal(){};

    //Constructor
    public Personal(String departamento,String puesto, String fechaIngreso, String nombre, String apellido, String documento, int edad){
        super(nombre,apellido,documento,edad);
        setDepartamento(departamento);
        setPuesto(puesto);
        setFechaIngreso(fechaIngreso);
    }

    //Getters
    public String getDepartamento(){
        return departamento;
    }
    
    public String getPuesto(){
        return puesto;
    }

    public String getFechaIngreso(){
        return fechaIngreso;
    }
    
    //Setters

    public void setDepartamento(String departamento){
        this.departamento = departamento;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    
    public String toString() {
        return "Personal: " + super.toString() + " | Departamento: " + getDepartamento() + " | Puesto: " + getPuesto() + " | Fecha Ingreso: " + getFechaIngreso();
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Personal)) return false;
        Personal otraPersona = (Personal) obj;
        return this.getDocumento().equals(otraPersona.getDocumento());
    }

    public int hashCode() {
        return getDocumento().hashCode();
    }
}
