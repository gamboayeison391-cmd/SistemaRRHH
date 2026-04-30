/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajador;

public class Trabajador {

    private int id;
    private String nombre;
    private String tipoDocumento;
    private String numeroDocumento;
    private String tipoRegimen;
    private String tipoPension;
    private double tasa;
    private double sueldoBase;
    private boolean tieneHijos;
    private boolean trabajaNocturno;

    public Trabajador(int id, String nombre, String tipoDocumento, String numeroDocumento,
                      String tipoRegimen, String tipoPension, double tasa,
                      double sueldoBase, boolean tieneHijos, boolean trabajaNocturno) {
        this.id = id;
        this.nombre = nombre;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.tipoRegimen = tipoRegimen;
        this.tipoPension = tipoPension;
        this.tasa = tasa;
        this.sueldoBase = sueldoBase;
        this.tieneHijos = tieneHijos;
        this.trabajaNocturno = trabajaNocturno;
    }

    public double calcularBonificaciones() {
        double bonos = 0;
        if (tipoRegimen.equals("Regimen 728")) {
            if (tieneHijos) {
                bonos = bonos + 200;
            }
            if (trabajaNocturno) {
                bonos = bonos + 150;
            }
        }
        return bonos;
    }

    public double calcularDescuento() {
        return sueldoBase * tasa;
    }

    public double calcularSueldoNeto() {
        return sueldoBase + calcularBonificaciones() - calcularDescuento();
    }

    public void verDatos() {
        
        System.out.println("ID            : " + id);
        System.out.println("Nombre        : " + nombre);
        System.out.println("Documento     : " + tipoDocumento + " - " + numeroDocumento);
        System.out.println("Regimen       : " + tipoRegimen);
        System.out.println("Pension       : " + tipoPension);
        System.out.println("Sueldo base   : S/ " + sueldoBase);
        System.out.println("Bonificaciones: S/ " + calcularBonificaciones());
        System.out.println("Descuento pension : S/ " + calcularDescuento());
        System.out.println("Sueldo neto   : S/ " + calcularSueldoNeto());
        
    }
}
