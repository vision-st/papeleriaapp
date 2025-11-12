package cl.duoc.papeleriaapp.ui;

import cl.duoc.papeleriaapp.data.GestorDatos;
import cl.duoc.papeleriaapp.model.Producto;

import java.util.List;


public class Main {

    public static void main(String[]args){
        GestorDatos gestorDatos = new GestorDatos();

        List<Producto> inventario = gestorDatos.cargarProductos("productos.txt");

        System.out.println("====== INVENTARIO DE PRODUCTOS ===========");
        for(Producto producto : inventario){
            System.out.println(producto);
        }

    }

}
