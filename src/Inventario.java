import java.util.List;

public class Inventario extends Producto{
    public List<Producto> inventario;
    public void add(Producto producto){
        inventario.add(producto);
    }

    public void view(){
        for(Producto producto : inventario){
            System.out.println(producto);
        }
    }


}
