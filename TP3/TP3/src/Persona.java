public class Persona {
    private String nombre;
    private String apellido;
    private int edad;
    private String documento;

    public Persona(){}

    //Constructor
    public Persona(String nombre, String apellido,String documento, int edad){

        setNombre(nombre);
        setApellido(apellido);
        setDocumento(documento);
        setEdad(edad);

    }
    
    //Getters
    public String getNombre(){
        return nombre;
    }

    public String getApellido(){
        return apellido;
    }

    public String getDocumento(){
        return documento;
    }

  
    public int getEdad(){
        return edad;
    }

    


    // Setters
    public void setNombre(String nombre) {
        if (nombre.trim().isEmpty()){
            System.out.println("Error: Nombre Vacío");
        } else {
            this.nombre=nombre;
        }
    }

    public void setApellido (String apellido) {
        if (apellido.trim().isEmpty()){
            System.out.println("Error: Apellido Vacío");
        } else {
            this.apellido=apellido;
        }
    }

    public void setEdad (int edad) {
        if (edad<=16) {
            System.out.println("Error: La edad debe ser mayor a 16 años.");
        } else {
            this.edad=edad;
        }
    }

    public void setDocumento(String documento){
        this.documento = documento;
    }

    public String toString() {
        return "Nombre: " + nombre + " " + apellido + " | Documento: " + documento + " | Edad: " + edad;
    }

    public boolean equals(Object obj) {
        // 1. Si es exactamente el mismo objeto en memoria, obvio son iguales
        if (this == obj) return true; 
        
        // 2. Si el objeto que me pasan es nulo o no es una Persona (o clase hija), no son iguales
        if (obj == null || !(obj instanceof Persona)) return false; 
        
        // 3. Convertimos el objeto genérico a Persona para poder leer sus datos
        Persona otraPersona = (Persona) obj; 
        
        // 4. Comparamos si tienen exactamente el mismo documento (DNI)
        return this.documento.equals(otraPersona.getDocumento()); 
    }

    public int hashCode() {
        // Genera un código numérico basado en el texto del documento
        return documento.hashCode(); 
    }

}
