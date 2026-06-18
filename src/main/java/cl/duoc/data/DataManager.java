package cl.duoc.data;

import cl.duoc.modelo.Direccion;
import cl.duoc.modelo.Empresa;
import cl.duoc.modelo.Pais;
import cl.duoc.modelo.Persona;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DataManager {

    private static final String EMPRESA_FILE = "empresa.txt";
    private static final String PERSONA_FILE = "persona.txt";
    private static final String PAISES_FILE = "paises.txt";

    private Map<String, Pais> paisesCache;


    public DataManager() {
        this.paisesCache = new HashMap<>();
        cargarPaises();
    }


    public Empresa cargarEmpresa() {
        Empresa empresa = null;
        try(BufferedReader reader = new BufferedReader(new FileReader(EMPRESA_FILE))) {
            String linea = reader.readLine();
            String[] datos = linea.split("\\|");
            if (datos.length >= 6) {
                empresa = new Empresa(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5]);
                empresa.setEmpleados(cargarPersonas());
            }
        }catch (FileNotFoundException e){
            System.out.println("El archivo Empresa no se encontro, se creara uno nuevo");
        }
        catch (IOException e){
            System.out.println("Ocurrio un error al cargar la empresa"+ e.getMessage());
        }

        return empresa;
    }


    public ArrayList<Persona> cargarPersonas() {
        ArrayList<Persona> personas = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(PERSONA_FILE))) {
            String linea = reader.readLine();
            while ((linea = reader.readLine()) != null) {
                Persona persona = pearsearPersona(linea);
                if(persona != null){
                    personas.add(persona);
                }
            }

        }catch (FileNotFoundException e){
            System.out.println("El archivo Personas no se encontro, se creara uno nuevo");
        }catch (IOException e){
            System.out.println("Ocurrio un error al cargar las personas"+ e.getMessage());
        }



        return personas;
    }

    private Persona pearsearPersona(String linea) {
        try{
            String[] partes = linea.split("\\|");
            if(partes.length >= 12){
                String rut = partes[0];
                String nombre = partes[1];
                String apellido = partes[2];
                int edad = Integer.parseInt(partes[3]);
                String email = partes[4];
                String telefono = partes[5];

                String calle = partes[6];
                String numero = partes[7];
                String ciudad = partes[8];
                String region = partes[9];
                String codigoPostal = partes[10];
                String nombrePais = partes[11];

                Pais pais = paisesCache.getOrDefault(nombrePais, new Pais(0,nombrePais,"","","",""));
                Direccion direccion = new Direccion(calle,numero,ciudad,region,codigoPostal,pais);

                return new Persona(rut,nombre,apellido,edad,email,telefono,direccion);
            }

        }catch (NumberFormatException e){
            System.out.println("Error al parsear la persona"+ e.getMessage());
        }
        return null;

    }

    public void guardarEmpresa(Empresa empresa) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(EMPRESA_FILE))) {
            bw.write(empresa.toString());
            bw.newLine();
            guardarPersonas(empresa.getEmpleados());
        }catch (IOException e){
            System.out.println("Ocurrio un error al guardar la empresa"+ e.getMessage());
        }

    }

    private void guardarPersonas(ArrayList<Persona> empleados) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(PERSONA_FILE))) {
            for (Persona per: empleados){
                writer.write(per.toString());
                writer.newLine();
            }

        }catch (IOException e) {
            System.out.println("Ocurrio un error al guardar las personas"+ e.getMessage());
        }


    }


    private void cargarPaises() {
        try (BufferedReader reader = new BufferedReader(new FileReader(PAISES_FILE))){
            String linea;
            while (( linea = reader.readLine()) != null){
                Pais pais = parsearPais(linea);
                if(pais != null){
                    paisesCache.put(pais.getNombre(), pais);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("El Archivo Paises no se encontro, se Creara uno Nuevo");
            inicializarPaises();
        }catch (Exception e) {
            System.out.println("Ocurrio un error al cargar los paises");
        }

    }


    private Pais parsearPais(String linea) {
        try {
            String[] datos = linea.split("\\|");
            if(datos.length >= 6){
                return new Pais(Integer.parseInt(datos[0]), datos[1], datos[2], datos[3], datos[4], datos[5]);
            }
        }catch (NumberFormatException e) {
            System.out.println("Error en parsear el Pais"+ e.getMessage());

        }
        return null;
    }

    private void inicializarPaises() {
        Pais chile = new Pais(1, "Chile", "Santiago", "Español", "Peso", "America");
        Pais colombia = new Pais(2, "Colombia", "Bogota", "Español", "Peso", "America");
        Pais peru = new Pais(3, "Peru", "Lima", "Español", "Peso", "America");
        Pais ecuador = new Pais(4, "Ecuador", "Quito", "Español", "Peso", "America");

        guardarPais(chile);
        guardarPais(colombia);
        guardarPais(peru);
        guardarPais(ecuador);
    }

    private void guardarPais(Pais pais) {
        paisesCache.put(pais.getNombre(), pais);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PAISES_FILE, true))){
            writer.write(pais.toString());
            writer.newLine();
        } catch ( IOException e) {
            System.out.println("Ocurrio un error al guardar el pais"+ e.getMessage());
        }
    }


}
