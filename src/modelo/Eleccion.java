package modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Eleccion {
    private int anio;
    private int votosNulos;
    private int votosBlanco;
    private ArrayList<CandidatoPersonero> candidatosPersonero;
    private ArrayList<CandidatoRepresentante> candidatosRepresentante;

    public Eleccion(int anio) {
        this.anio = anio;
        this.votosNulos = 0;
        this.votosBlanco = 0;
        this.candidatosPersonero = new ArrayList<CandidatoPersonero>();
        this.candidatosRepresentante = new ArrayList<CandidatoRepresentante>();
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getVotosNulos() {
        return votosNulos;
    }

    public void setVotosNulos(int votosNulos) {
        this.votosNulos = votosNulos;
    }

    public int getVotosBlanco() {
        return votosBlanco;
    }

    public void setVotosBlanco(int votosBlanco) {
        this.votosBlanco = votosBlanco;
    }

    public ArrayList<CandidatoPersonero> getCandidatosPersonero() {
        return candidatosPersonero;
    }

    public ArrayList<CandidatoRepresentante> getCandidatosRepresentante() {
        return candidatosRepresentante;
    }

    public void agregarCandidatoPersonero(CandidatoPersonero c) {
        if (c != null) {
            candidatosPersonero.add(c);
        }
    }

    public void agregarCandidatoRepresentante(CandidatoRepresentante c) {
        if (c != null) {
            candidatosRepresentante.add(c);
        }
    }

    public void registrarVotoBlanco() {
        votosBlanco++;
    }

    public void registrarVotoNulo() {
        votosNulos++;
    }

    public Map<String, Integer> totalVotosPorCandidato() {
        Map<String, Integer> mapa = new HashMap<String, Integer>();

        for (int i = 0; i < candidatosPersonero.size(); i++) {
            CandidatoPersonero c = candidatosPersonero.get(i);
            mapa.put("Personero: " + c.getNombreCompleto(), c.getVotos());
        }

        for (int i = 0; i < candidatosRepresentante.size(); i++) {
            CandidatoRepresentante c = candidatosRepresentante.get(i);
            mapa.put("Representante: " + c.getNombreCompleto(), c.getVotos());
        }

        mapa.put("Votos en blanco", votosBlanco);
        mapa.put("Votos nulos", votosNulos);

        return mapa;
    }

    public CandidatoPersonero obtenerPersoneroGanador() {
        if (candidatosPersonero.isEmpty()) {
            return null;
        }
        CandidatoPersonero ganador = candidatosPersonero.get(0);
        for (int i = 1; i < candidatosPersonero.size(); i++) {
            CandidatoPersonero actual = candidatosPersonero.get(i);
            if (actual.getVotos() > ganador.getVotos()) {
                ganador = actual;
            }
        }
        return ganador;
    }

    public CandidatoPersonero candidatoPersoneroMenorVotacion() {
        if (candidatosPersonero.isEmpty()) {
            return null;
        }
        CandidatoPersonero menor = candidatosPersonero.get(0);
        for (int i = 1; i < candidatosPersonero.size(); i++) {
            CandidatoPersonero actual = candidatosPersonero.get(i);
            if (actual.getVotos() < menor.getVotos()) {
                menor = actual;
            }
        }
        return menor;
    }

    public int poblacionElectoral() {
        int total = votosBlanco + votosNulos;
        for (int i = 0; i < candidatosPersonero.size(); i++) {
            total += candidatosPersonero.get(i).getVotos();
        }
        for (int i = 0; i < candidatosRepresentante.size(); i++) {
            total += candidatosRepresentante.get(i).getVotos();
        }
        return total;
    }

    public List<String> nombresPersoneros() {
        ArrayList<String> lista = new ArrayList<String>();
        for (int i = 0; i < candidatosPersonero.size(); i++) {
            lista.add(candidatosPersonero.get(i).toString());
        }
        return lista;
    }

    public List<String> nombresRepresentantes() {
        ArrayList<String> lista = new ArrayList<String>();
        for (int i = 0; i < candidatosRepresentante.size(); i++) {
            lista.add(candidatosRepresentante.get(i).toString());
        }
        return lista;
    }
}
