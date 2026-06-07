package Oops.Encapsulation;



class AccessModifier
{
    public int a=10;
    private int b=20;
    protected int c=15;
    int d=30;


    public int getB()
    {
        return b;
    }
    public void setB(int b)
    {
        this.b=b;
    }
}
class Acces1 extends AccessModifier {
    void printData() {
        System.out.println(a);
        //  System.out.println(b);   wrong
        System.out.println(getB());
        System.out.println(c);
        System.out.println(d);
    }
}

    public class Encap {
        public static void main(String[] args) {
            Acces1 acc = new Acces1();
            acc.printData();
        }
    }

