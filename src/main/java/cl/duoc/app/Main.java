package cl.duoc.app;


import cl.duoc.data.DataManager;
import cl.duoc.modelo.Empresa;

import java.util.Date;
import java.util.Scanner;
import java.util.zip.DeflaterOutputStream;

public class Main {

    private static DataManager dataManager;
    private static Empresa empresa;
    private static Scanner scanner;




    public static void main(String[] args) {
            dataManager = new DataManager();
            scanner = new Scanner(System.in);

            empresa = dataManager.cargarEmpresa();
            if(empresa == null){
                empresa = crearNuevaEmpresa();
            }

            mostrarMenu();
            scanner.close();
    }

    private static void mostrarMenu() {
        boolean salir = false;
        while (!salir) {
            System.out.println("...._:::: MENU PRINCIPAL :::....");
            System.out.println("1. ver informacion de la empresa");
            System.out.println("2. Gestionar empleados");
            System.out.println("3. Serializar Empresa");
            System.out.println("4. Deserializar Empresa");
            System.out.println("5. Salir");

            System.out.println("Selecione Opción:");
            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1":
                    verEmpresa();
                    break;
                case "2":
                    menuEmpleados();
                    break;
                case "3":
                    serializarEmpresa();
                    break;
                case "4":
                    deserializarEmpresa();
                    break;
                case "5":
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }

    private static void verEmpresa() {
        System.out.println("...::::: Informacion de la Empresa ::::...");
        System.out.println("Rut: "+empresa.getRutEmpresa());
        System.out.println("Razón Social: "+empresa.getRazonSocial());
        System.out.println("Giro: "+empresa.getGiro());
        System.out.println("Telefono: "+empresa.getTelefono());
        System.out.println("Email: "+empresa.getEmail());
        System.out.println("Sitio Web: "+empresa.getPaginaWeb());
        System.out.println("Empleados: "+empresa.getEmpleados().size());



    }

    public static Empresa crearNuevaEmpresa(){
        System.out.println("...::::: Crear nueva Empresa ::::...");
        System.out.println("Rut Empresa");
        String rutEmpresa = scanner.nextLine();
        System.out.println("Razón Social:");
        String razonSocial = scanner.nextLine();
        System.out.println("Giro:");
        String giro = scanner.nextLine();
        System.out.println("Telefono:");
        String telefono = scanner.nextLine();
        System.out.println("Email:");
        String email = scanner.nextLine();
        System.out.println("Sitio Web:");
        String sitioWeb = scanner.nextLine();

        Empresa nuevaEmpresa = new Empresa(rutEmpresa, razonSocial, giro, telefono, email, sitioWeb);
        dataManager.guardarEmpresa(nuevaEmpresa);
        return nuevaEmpresa;

    }


}