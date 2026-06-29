package FileHandling;
import java.io.*;
import java.util.*;


public class FileHandling
{
    public static void main(String[] args) throws IOException {
        System.out.println("'starting my file");
//        String path="C:\\Users\\akhil\\IdeaProjects\\javaa\\src\\FileHandling\\test.txt";
//        File f=new File(path);
//        FileWriter fw=new FileWriter(f,true);
//        BufferedWriter bw=new BufferedWriter(fw);
//       // fw.write("hello");
//        Scanner sc=new Scanner(System.in);
//        String inp=sc.nextLine();
//        bw.newLine();
//        bw.write(inp);
//    //    bw.write("hlo akhila i am akhila ad hii akhila ");
//        bw.close();
//        fw.close();

        String path="C:\\Users\\akhil\\IdeaProjects\\javaa\\src\\FileHandling\\test.txt";
       File f=new File(path);
       FileReader fr=new FileReader(f);
       BufferedReader br=new BufferedReader(fr);
       int ch;
       int c=0;
       while((ch=br.read())!=-1){
           System.out.print((char)ch);
           c++;

       }
        System.out.println(c);
    }
}
