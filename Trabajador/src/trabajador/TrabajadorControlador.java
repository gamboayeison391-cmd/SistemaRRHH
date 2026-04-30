/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajador;

import java.util.ArrayList;

public class TrabajadorControlador {

    ArrayList<Trabajador> lista = new ArrayList();

    public void agregar(Trabajador t) {
        lista.add(t);
        System.out.println("Trabajador agregado correctamente");
    }

    public void listar() {
        if (lista.isEmpty()) {
            System.out.println("No hay trabajadores registrados");
        } else {
            System.out.println("======= Lista de trabajadores =======");
            for (int i = 0; i < lista.size(); i++) {
                lista.get(i).verDatos();
            }
            System.out.println("Total: " + lista.size() + " trabajadores");
        }
    }

    public int siguienteId() {
        return lista.size() + 1;
    }
}
