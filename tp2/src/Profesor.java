public class Profesor extends Persona {
    private String especialidad;
    private int añosExperiencia;
    private Materia[] materiasAsignadas;

    public Profesor(){};

    //Contructor
    public Profesor(String especialidad,int añosExperiencia, int cantMaterias,String nombre, String apellido, String documento, int edad){
        super(nombre,apellido,documento,edad);
        setEspecialidad(especialidad);
        setAñosExperiencia(añosExperiencia);
        this.materiasAsignadas= new Materia[cantMaterias];
    }

    //Getters
    public String getEspecialidad(){
        return especialidad;
    }

    public int getAñosExperiencia(){
        return añosExperiencia;
    }

    public Materia[] getMateriasAsignadas(){
        return materiasAsignadas;
    }
    
    //Setters
    public void setEspecialidad(String especialidad){
        this.especialidad=especialidad;
    }

    public void setAñosExperiencia(int añosExperiencia){
        this.añosExperiencia=añosExperiencia;
    }

    public void setMateriasAsignadas(Materia[] materiasAsignadas){
        this.materiasAsignadas=materiasAsignadas;
    }

    public void asignarMateria(Materia materia){
        for( int i = 0; i<materiasAsignadas.length; i++){
            if(materiasAsignadas[i]==null){
            materiasAsignadas[i] = materia;
            return;
            }
        }
        System.out.println("¡No hay más espacio para asignar materias!");
    }

    public String toString() {
        return super.toString() + " | PROFESOR -> Especialidad: " + especialidad + " | Años de experiencia: " + añosExperiencia;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Profesor)) return false;
        Profesor otraPersona = (Profesor) obj;
        return this.getDocumento().equals(otraPersona.getDocumento());
    }

    public int hashCode() {
        return getDocumento().hashCode();
    }
}

