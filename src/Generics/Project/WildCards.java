package Generics.Project;
import java.util.List;
public class WildCards {
    public static void myListDisplay(List<?> l){
        System.out.println(l);
    }

    public static void main(String[] args) {
        myListDisplay(List.of(1,2,3,4,5,6,7));
        myListDisplay(List.of("ak","tt"));
    }
}
