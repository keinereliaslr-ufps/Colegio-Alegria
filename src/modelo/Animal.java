package modelo;

public class Animal {
    private int id;
    private String nombre;
    private String genero;
    private int edad;

    public Animal() {
    }

    public Animal(int id, String nombre, String genero, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.edad = edad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return nombre + " (" + genero + ", " + edad + " años)";
    }
}
