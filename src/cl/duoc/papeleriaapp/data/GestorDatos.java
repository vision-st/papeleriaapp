package cl.duoc.papeleriaapp.data;

import cl.duoc.papeleriaapp.model.Producto;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class GestorDatos {


    public List<Producto> cargarProductos(String resourceName){

        List<Producto> lista = new ArrayList<>();
        // Cargar el archivo desde el classpath
        ClassLoader classLoader = getClass().getClassLoader();
        try{
            InputStream recurso = classLoader.getResourceAsStream(resourceName);
            if(recurso == null){
                System.err.println("No se encontro el recurso " + resourceName);
                return lista;
            }
            //Usemos el buffered Reader
            try{
                BufferedReader br = new BufferedReader(new InputStreamReader(recurso));
                String linea;
                int nroLinea = 0;

                while((linea = br.readLine()) != null){
                    nroLinea ++;
                    if(linea.trim().isEmpty())continue;

                    //separamos por ;
                    String[] partes = linea.split(";");
                    if(partes.length != 3){
                        System.err.println("Linea " + nroLinea + " es invalida");
                        continue;
                    }
                    String nombre = partes[0].trim();
                    String categoria = partes[1].trim();
                    String stockStr = partes[2].trim();
                    try{
                        int stock = Integer.parseInt(stockStr);
                        Producto producto = new Producto(nombre,categoria,stock);
                        lista.add(producto);

                    }catch(NumberFormatException ex){
                        System.err.println("Stock no numerico en la linea " + nroLinea);
                    }
                }
            }catch(Exception ex){
                System.err.println("Ocurrio un error en el sistema.");
            }
        }catch(NullPointerException ex){
            System.err.println("Ocurrio un error en el sistema.");
        }
        return lista;
    }
}
