package controlador;

import java.util.Map;
import modelo.CandidatoPersonero;
import modelo.CandidatoRepresentante;
import modelo.Eleccion;
import modelo.Estudiante;
import modelo.Mascota;
import modelo.TipoAnimal;
import vista.VentanaPrincipal;

public class ControladorEleccion {
    private Eleccion eleccion;
    private VentanaPrincipal vista;

    public ControladorEleccion() {
        
        this.eleccion = new Eleccion(2026);
        cargarDatosEjemplo();
    }

    public void mostrar() {
        vista = new VentanaPrincipal(this);
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
        refrescarCombos();
        refrescarResumen();
    }

    private void cargarDatosEjemplo() {
        Mascota m1 = new Mascota(1, "Toby", "M", 2, "corre y ya", TipoAnimal.TERRESTRE);
        Mascota m2 = new Mascota(2, "Luna", "F", 1, "muerde cables", TipoAnimal.AEREO);

        eleccion.agregarCandidatoPersonero(new CandidatoPersonero("Ana", "Rojas", 10, "A", "meh", 1, m1));
        eleccion.agregarCandidatoPersonero(new CandidatoPersonero("Luis", "Gomez", 11, "B", "ok", 2, m2));

        Estudiante e1 = new Estudiante("Sara", "Diaz", 9, "A");
        Estudiante e2 = new Estudiante("Mateo", "Lopez", 8, "C");

        eleccion.agregarCandidatoRepresentante(new CandidatoRepresentante("Carlos", "Perez", 10, "C", "normal", 1, e1));
        eleccion.agregarCandidatoRepresentante(new CandidatoRepresentante("Diana", "Torres", 11, "A", "pues", 2, e2));
    }

    public void refrescarCombos() {
        if (vista == null) return;
        vista.cargarPersoneros(eleccion.getCandidatosPersonero());
        vista.cargarRepresentantes(eleccion.getCandidatosRepresentante());
    }

    public void votarPersonero(int index) {
        if (index >= 0 && index < eleccion.getCandidatosPersonero().size()) {
            eleccion.getCandidatosPersonero().get(index).sumarVoto();
        }
        refrescarResumen();
    }

    public void votarRepresentante(int index) {
        if (index >= 0 && index < eleccion.getCandidatosRepresentante().size()) {
            eleccion.getCandidatosRepresentante().get(index).sumarVoto();
        }
        refrescarResumen();
    }

    public void votarBlanco() {
        eleccion.registrarVotoBlanco();
        refrescarResumen();
    }

    public void votarNulo() {
        eleccion.registrarVotoNulo();
        refrescarResumen();
    }

    public void agregarPersonero(String nombre, String apellido, int grado, String grupo, String lema,
                                 int numeroTarjeton, String nombreMascota, String generoMascota, int edadMascota,
                                 String cualidadesMascota, TipoAnimal tipo) {
        Mascota m = new Mascota(numeroTarjeton, nombreMascota, generoMascota, edadMascota, cualidadesMascota, tipo);
        CandidatoPersonero c = new CandidatoPersonero(nombre, apellido, grado, grupo, lema, numeroTarjeton, m);
        eleccion.agregarCandidatoPersonero(c);
        refrescarCombos();
        refrescarResumen();
    }

    public void agregarRepresentante(String nombre, String apellido, int grado, String grupo, String lema,
                                     int numeroTarjeton, String nombreFormula, String apellidoFormula,
                                     int gradoFormula, String grupoFormula) {
        Estudiante f = new Estudiante(nombreFormula, apellidoFormula, gradoFormula, grupoFormula);
        CandidatoRepresentante c = new CandidatoRepresentante(nombre, apellido, grado, grupo, lema, numeroTarjeton, f);
        eleccion.agregarCandidatoRepresentante(c);
        refrescarCombos();
        refrescarResumen();
    }

    public void refrescarResumen() {
        if (vista == null) return;

        CandidatoPersonero ganador = eleccion.obtenerPersoneroGanador();
        CandidatoPersonero menor = eleccion.candidatoPersoneroMenorVotacion();
        Map<String, Integer> mapa = eleccion.totalVotosPorCandidato();

        vista.mostrarResumen(eleccion.getAnio(), eleccion.poblacionElectoral(), ganador, menor, mapa);
    }
}
