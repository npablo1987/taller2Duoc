package cl.duoc.modelo;

import java.util.ArrayList;

public class Empresa {

    private String rutEmpresa;
    private String razonSocial;
    private String giro;
    private String telefono;
    private String email;
    private String sitioWeb;
    private ArrayList<Persona> empleados;

    public Empresa(String rutEmpresa, String razonSocial, String giro, String telefono, String email, String sitioWeb) {
        this.rutEmpresa = rutEmpresa;
        this.razonSocial = razonSocial;
        this.giro = giro;
        this.telefono = telefono;
        this.email = email;
        this.sitioWeb = sitioWeb;
        this.empleados = new ArrayList<>();
    }

    public String getRutEmpresa() {
        return rutEmpresa;
    }

    public void setRutEmpresa(String rutEmpresa) {
        this.rutEmpresa = rutEmpresa;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getGiro() {
        return giro;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSitioWeb() {
        return sitioWeb;
    }

    public void setSitioWeb(String sitioWeb) {
        this.sitioWeb = sitioWeb;
    }

    public ArrayList<Persona> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(ArrayList<Persona> empleados) {
        this.empleados = empleados;
    }

    public void agregarEmpleado(Persona persona){
        this.empleados.add(persona);
    }

    public void eliminarEmpleado(String rut){
        this.empleados.removeIf(p -> p.getRut().equals(rut));
    }

    public Persona buscarEmpleado(String rut){
        return this.empleados.stream()
                .filter(p -> p.getRut().equals(rut))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String toString() {
        return rutEmpresa + "|" +razonSocial +"|"+giro+"|"+telefono+"|"+email+"|"+sitioWeb;

    }
}
