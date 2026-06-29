package SerializzeandDeser;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerialization {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        String path="C:\\Users\\akhil\\IdeaProjects\\javaa\\src\\SerializzeandDeser\\ser.txt";
        FileInputStream fis=new FileInputStream(path); //give permissions to give space
        ObjectInputStream ois=new ObjectInputStream(fis);//give per to read the file
        Ser s = (Ser) ois.readObject();
        s.display();
        ois.close();
        fis.close();

    }
}
