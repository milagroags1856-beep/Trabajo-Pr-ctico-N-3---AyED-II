public class IndiceEstudiantes {
    private Estudiante[] tabla;
    private int tam;
    private double factorCarga;
    private int cantidadActual;

    //Paso 1:Constructor
    public IndiceEstudiantes(int tam,double factorCarga){
        this.tam = tam;
        this.factorCarga = factorCarga;
        this.tabla = new Estudiante[tam];//Iniacializa en null
        this.cantidadActual = 0;
    }


    //Paso 2: Funcion de dispersion (String a ASCII)
    private int hash(String clave){
        int suma = 0;
        for(int i=0; i<clave.length();i++){
            suma += clave.charAt(i); //Suma el valor de ASCII de cada caracter de la cadena
        }
        return suma % tam;
    }

    //Paso 3:Insertar con exploración cuadrática ¡¡¡¡VER!!!
    public void insertar(Estudiante e){
        if(cantidadActual >= tam * factorCarga){ //Contro de factor de carga (17 * 0.7 = 11.9 -> máximo 11 inserciones)
            System.out.println("La tabla está llena. No se pueden insertar a:" + e.getLegajo());
            return;
        }

        String legajo=e.getLegajo();
        int hashBase = hash(legajo);
        int i = 0;
        int pos = hashBase;

        /*while(tabla[pos] != null){ // Exploración cuadrática: si la posición está ocupada, calculamos los saltos i^2
            if(tabla[pos].getLegajo().equals(e.getLegajo())){
                System.out.println("El estudiante ya existe en la tabla.");
                return;
            }
            i++;
            pos = (hashBase + i * i) % tam; //Exploración cuadrática
        }

        tabla[pos] = e;
        cantidadActual++;
        System.out.println(" Insertado: " + legajo + " en posición " + pos);*/

        while (i < tam) { // ← LÍMITE para evitar loop infinito
             if (tabla[pos] == null) {
              tabla[pos] = e;
              cantidadActual++;
              System.out.println("Insertado: " + legajo + " en posición " + pos);
             return;
            }
            if (tabla[pos].getLegajo().equals(legajo)) {
                System.out.println("El estudiante ya existe en la tabla.");
                return;
            }
            i++;
            pos = (hashBase + i * i) % tam;
        }
         System.out.println("No se pudo insertar: " + legajo);
    
    }

    //Paso 4: Buscar estudiante
   public Estudiante buscar(String legajo) {
        int hashBase = hash(legajo);
        int i = 0;
        int pos = hashBase;

        /*// Buscamos siguiendo la misma secuencia cuadrática
        while (tabla[pos] != null) {
            if (tabla[pos].getLegajo().equals(legajo)) {
                return tabla[pos]; // ¡Lo encontramos!
            }
            i++;
            pos = (hashBase + (i * i)) % tam; 
        }
        
        System.out.println("❌ Estudiante con legajo " + legajo + " no encontrado.");
        return null;*/

        while (i < tam && tabla[pos] != null) { // ← LÍMITE también acá
        if (tabla[pos].getLegajo().equals(legajo)) {
            return tabla[pos];
        }
        i++;
        pos = (hashBase + i * i) % tam;
    }

    System.out.println("Estudiante con legajo " + legajo + " no encontrado.");
    return null;

    }
     
}
