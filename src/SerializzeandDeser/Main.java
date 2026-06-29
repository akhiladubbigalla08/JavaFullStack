package SerializzeandDeser;

import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        Ser s=new Ser(1,"akhila");
        s.display();
        String path= "C:\\Users\\akhil\\IdeaProjects\\javaa\\src\\SerializzeandDeser\\ser.txt";
        FileOutputStream fos=new FileOutputStream(path);
        ObjectOutputStream oos=new ObjectOutputStream(fos);
        oos.writeObject(s);
        oos.close();
        fos.close();
    }
}