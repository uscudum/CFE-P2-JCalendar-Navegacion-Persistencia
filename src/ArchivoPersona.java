import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoPersona {


    private static final String RUTA = "persona";

    public static void guardar(List<Persona> lista){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(RUTA));
            oos.writeObject(lista);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Persona> leer(){
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(RUTA));
            return (List<Persona>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<Persona>();
        }

    }




}
