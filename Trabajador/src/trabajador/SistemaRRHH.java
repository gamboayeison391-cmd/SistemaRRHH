/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajador;

import java.util.Scanner;

public class SistemaRRHH {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TrabajadorControlador controlador = new TrabajadorControlador();
        int opcion = 0;

        do {
            System.out.println("\n===== SISTEMA RRHH  =====");
            System.out.println("1- Registrar trabajador");
            System.out.println("2- Listar trabajadores");
            System.out.println("0- Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
                continue;
            }

            if (opcion == 1) {
                try {
                    int id = controlador.siguienteId();

                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine();
                    if (nombre.isEmpty()) {
                        System.out.println("El nombre no puede estar vacio.");
                        continue;
                    }

                    System.out.println("Tipo de documento:");
                    System.out.println("  1 = DNI (8 digitos)");
                    System.out.println("  2 = Residencia Temporal (11 digitos)");
                    System.out.print("Opcion: ");
                    int opDoc = Integer.parseInt(sc.nextLine());

                    String tipoDoc;
                    int longDoc;
                    if (opDoc == 1) {
                        tipoDoc = "DNI";
                        longDoc = 8;
                    } else {
                        tipoDoc = "Residencia Temporal";
                        longDoc = 11;
                    }

                    String numDoc;
                    while (true) {
                        System.out.print("Numero de documento (" + longDoc + " digitos): ");
                        numDoc = sc.nextLine().trim();
                        if (numDoc.length() == longDoc && numDoc.matches("\\d+")) {
                            break;
                        }
                        System.out.println("Documento invalido / Debe tener " + longDoc + " digitos numericos.");
                    }

                    System.out.println("Regimen laboral:");
                    System.out.println("  1 = Regimen ");
                    System.out.println("  2 = Locacion de Servicios");
                    System.out.print("Opcion: ");
                    int opReg = Integer.parseInt(sc.nextLine());
                    String regimen;
                    if (opReg == 1) {
                        regimen = "Regimen ";
                    } else {
                        regimen = "Locacion de Servicios";
                    }

                    System.out.println("Fondo de pension: ");
                    System.out.println("  1 = AFP Integra ");
                    System.out.println("  2 = AFP Prima ");
                    System.out.println("  3 = AFP Habitat ");
                    System.out.println("  4 = ONP ");
                    System.out.print("Opcion: ");
                    int opPen = Integer.parseInt(sc.nextLine());

                    String pension;
                    double tasa;
                    if (opPen == 1) {
                        pension = "AFP Integra";
                        tasa = 0.121;
                    } else if (opPen == 2) {
                        pension = "AFP Prima";
                        tasa = 0.125;
                    } else if (opPen == 3) {
                        pension = "AFP Habitat";
                        tasa = 0.127;
                    } else {
                        pension = "ONP";
                        tasa = 0.130;
                    }

                    System.out.print("Sueldo base (S/): ");
                    double sueldo = Double.parseDouble(sc.nextLine());
                    if (sueldo <= 0) {
                        System.out.println("El sueldo debe ser mayor a 0.");
                        continue;
                    }

                    boolean hijos = false;
                    boolean nocturno = false;
                    if (regimen.equals("Regimen 728")) {
                        System.out.print("Tiene hijos? (s/n): ");
                        String rHijos = sc.nextLine();
                        if (rHijos.equalsIgnoreCase("s")) {
                            hijos = true;
                        }
                        System.out.print("Trabaja en horario nocturno? (s/n): ");
                        String rNocturno = sc.nextLine();
                        if (rNocturno.equalsIgnoreCase("s")) {
                            nocturno = true;
                        }
                    }

                    Trabajador t = new Trabajador(id, nombre, tipoDoc, numDoc,
                                                  regimen, pension, tasa,
                                                  sueldo, hijos, nocturno);
                    controlador.agregar(t);

                } catch (NumberFormatException e) {
                    System.out.println("Error: ingrese un valor numerico valido.");
                } catch (Exception e) {
                    System.out.println("Error inesperado: " + e.getMessage());
                }

            } else if (opcion == 2) {
                controlador.listar();
            } else if (opcion != 0) {
                System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);

        System.out.println("Programa finalizado.");
    }
}
