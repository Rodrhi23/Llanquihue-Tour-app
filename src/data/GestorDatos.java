package data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import model.Tour;

public class GestorDatos {
    
    public ArrayList<Tour> leerToursDesdeArchivo(String rutaArchivo) {
      
        ArrayList<Tour> listaDeTours = new ArrayList<>();
        
    
    try {
            File archivo = new File(rutaArchivo);
            BufferedReader lector = new BufferedReader(new FileReader(archivo));
            String linea;

    while ((linea = lector.readLine()) != null) {
                
              
             String[] partes = linea.split(";");
                
               
             String nombre = partes[0];
             String destino = partes[1];
               
    int precio = Integer.parseInt(partes[2]);          
             Tour nuevoTour = new Tour(nombre, destino, precio);
                
             listaDeTours.add(nuevoTour);
            }
            lector.close();
            
        } 
    catch (Exception e) {
         
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    return listaDeTours;
    }
    
}
