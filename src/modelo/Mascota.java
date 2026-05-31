package modelo;

public class Mascota extends Animal {
    private String cualidades;
    private TipoAnimal tipo;

    public Mascota() {
        super();
    }

    public Mascota(int id, String nombre, String genero, int edad, String cualidades, TipoAnimal tipo) {
        super(id, nombre, genero, edad);
        this.cualidades = cualidades;
        this.tipo = tipo;
    }

    public String getCualidades() {
        return cualidades;
    }

    public void setCualidades(String cualidades) {
        this.cualidades = cualidades;
    }

    public TipoAnimal getTipo() {
        return tipo;
    }

    public void setTipo(TipoAnimal tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return getNombre() + " - " + tipo;
    }
}
