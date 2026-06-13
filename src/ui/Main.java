package ui;

import data.GestorDatos;
import java.util.ArrayList;
import model.Tour;

public class Main {
    
    public static void main(String[] args) {
        
        GestorDatos gestor = new GestorDatos();
        
        String ruta = "resources/tours.txt";
        
        
        ArrayList<Tour> misTours = gestor.leerToursDesdeArchivo(ruta);
        
        System.out.println("=== MOSTRANDO TODOS LOS TOURS DE LA AGENCIA ===");
        for (Tour t : misTours) {
            System.out.println(t);
        }
        
        System.out.println("\n-----------------------------------------------\n");
        System.out.println("=== TOURS CON PRECIO MAYOR A $25.000 ===");
        for (Tour t : misTours) {
            if (t.getPrecio() > 25000) {
                System.out.println(t);
            }
        }
    }
}
