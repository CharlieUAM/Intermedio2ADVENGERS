package model;

import java.util.List;

public class Inventario implements Producto {
    public List<Producto> inventario;
    public void add(Producto producto){
        inventario.add(producto);
    }

    public void view(){
        for(Producto producto : inventario){
            System.out.println(producto);
        }
    }


    @Override
    public String getNombre() {
        return "";
    }

    @Override
    public double getPrecio() {
        return 0;
    }
}
