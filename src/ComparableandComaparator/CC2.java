package ComparableandComaparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Students{
    int roll;
    String name;

    Students(int roll,String name){
        this.roll=roll;
        this.name=name;
    }

}
public class CC2 {
    public static void main(String[] args) {
        ArrayList<Students> list = new ArrayList<>();

        list.add(new Students(10, "aa"));
        list.add(new Students(14, "bb"));
        list.add(new Students(16, "cc"));
        list.add(new Students(1, "dd"));
        list.add(new Students(50, "ee"));

        Comparator<Students> com = new Comparator<Students>() {
            @Override
            public int compare(Students a, Students b) {
                if (a.roll > b.roll) {
                    return 1;
                }
                return -1;
            }
        };

        Collections.sort(list, com);
        for (Students s : list) {
            System.out.println(s.name + " " + s.roll);
        }
    }
}
