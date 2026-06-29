package Generics.Project;

public class Main {
    public static void main(String[] args) {
        Content<String> c=new Content<>();
        c.setName("akhila");
        System.out.println(c.getName());

        Items<String,Integer,Boolean> i=new Items("banana",10.3,true);
        System.out.println(i.getName()+" "+i.getB()+" "+i.getD());
    }
}
