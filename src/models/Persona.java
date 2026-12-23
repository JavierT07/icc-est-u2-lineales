package models;
//Record son clases inmutables
public record Person(
            int id,
            String  nombre,
            int edad) {


    public int getId() {
        return id;
    }


    public String getNombre() {
        return nombre;
    }


    public int getEdad() {
        return edad;
    }


    @Override
    public String toString() {
        return "Persona [id: " + id + ", nombre: " + nombre + ", edad: " + edad + "]";
    }

    
}
