package Project.Hungerbox;


import java.awt.*;
import java.util.ArrayList;

interface Orderable
{
    double getPrice();
    String getDescription();
    void prepare();

}
interface Discounts
{
    double applyDiscounts(double discount);
}
abstract class MenuItems implements Orderable,Discounts {
    private final String name;
    private double price;
   static int totalNumberOfOrders = 0;
    private String categories;

    public MenuItems(String name, double price, String categories) {
        this.name = name;
        this.price = price;
        this.categories = categories;
    }

    public String getName() {

        return name;
    }
    @Override
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        if(price>0){
            this.price=price;
        }
    }

    @Override
    public String getDescription() {
        return "Item Name : "+getName()+" Price :$ "+getPrice();
    }

    @Override
    abstract public void prepare() ;

    @Override
    public double applyDiscounts(double discount) {
        return price-(price * discount/100);
    }
}
class VegItems extends MenuItems
{
    private boolean isJain;
    public VegItems(String name,double price)
    {
        super(name,price,"veg");
        isJain=false;
    }
    public VegItems(String name,double price,boolean isJain)
    {
        super(name,price,"veg");
        isJain=isJain; 
    }

    @Override
    public void prepare() {
        System.out.println("your order of "+getName()+ "of price "+getPrice()+ "is been prepared");
        totalNumberOfOrders++;
    }


}

class NonVegItems extends MenuItems
{
    private String meatType;
    public NonVegItems(String name,double price,String categories,String meatType)
    {
        super(name,price,categories);
        this.meatType=meatType;
    }


    @Override
    public void prepare()
    {
        System.out.println("your order of "+getName()+ "of price "+getPrice()+ "is been prepared");
        totalNumberOfOrders++;
    }
    @Override
    public String getDescription(){
        return super.getDescription() + this.meatType;
    }
}
class Orders {
    private final int orderId;
    private static int orderCount = 0;
    private final String customerName;
    ArrayList<MenuItems> list;
    private String status;

    Orders(String customerName) {
        this.customerName = customerName;
        list = new ArrayList<>();
        status = "Orders placed";
        this.orderId = ++orderCount;
    }

    public void addItems(MenuItems items) {
        list.add(items);
        System.out.println(items.getDescription());
        System.out.println("the items ordered is " + items.getName() + "the price is " + items.getPrice());
    }

    public void prepareOrder() {
        this.status = "preparing";

        for (MenuItems items : list) {
            items.prepare();
        }
        this.status = "ready";
    }

    double calculatePrice() {
        double price = 0;
        for (MenuItems items : list) {
            price += items.getPrice();
        }
        return price;
    }

    void generateBill(double discountPercent) {
        double subtotal = calculatePrice();
        double discounted = subtotal - (subtotal * discountPercent / 100);
        double tax = discounted * 0.05;
        double total = discounted + tax;

        System.out.println("  ┌────────────────────────────────────┐");
        System.out.println("  │         HungerBox — Bill           │");
        System.out.println("  ├────────────────────────────────────┤");
        System.out.println("  │  Order ID  : #" + orderId);
        System.out.println("  │  Customer  : " + customerName);
        System.out.println("  │  Status    : " + status);
        System.out.println("  ├────────────────────────────────────┤");
        for (MenuItems items : list ) {
            System.out.printf("  │  %-22s ₹%6.2f%n", items.getName(), items.getPrice());
        }
        System.out.println("  ├────────────────────────────────────┤");
        System.out.printf("  │  Subtotal              ₹%8.2f%n", subtotal);
        if (discountPercent > 0)
            System.out.printf("  │  Discount (%d%%)         -₹%7.2f%n", (int) discountPercent, subtotal - discounted);
        System.out.printf("  │  GST (5%%)              ₹%8.2f%n", tax);
        System.out.println("  ├────────────────────────────────────┤");
        System.out.printf("  │  TOTAL                 ₹%8.2f%n", total);
        System.out.println("  └────────────────────────────────────┘");
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
 class Res
 {
    private String name;
    ArrayList<MenuItems> menu;
    ArrayList<Orders> orders;

    Res(String name)
    {
        this.name=name;
        this.menu=new ArrayList<>();
        this.orders=new ArrayList<>();
    }
    void addMenu(MenuItems items)
    {
        menu.add(items);
    }
    void showMenu()
    {
        for(int i=0;i<menu.size();i++){
            System.out.println((i+1)+":"+menu.get(i).getDescription());
        }
    }
    Orders placeOrder(String name)
    {
        Orders order1=new Orders(name);
        orders.add(order1);
        return order1;
    }
    MenuItems getItem(int index)
    {
        return menu.get(index);
    }
Orders ord=new Orders(name);
    void showOrder()
    {
        for(Orders order : orders)
        {
            System.out.println("the order of " + order.getCustomerName() + " " + order.getStatus() + menu.get(order.getOrderId()).getDescription());
        }
    }
 }

public class HungerBox {
   public static void main(String[] args) {
       System.out.println("\n  ╔═══════════════════════════════════╗");
       System.out.println("  ║       Welcome to HungerBox 🍕     ║");
       System.out.println("  ╚═══════════════════════════════════╝");
   Res res=new Res("Spicy Garden");
   res.addMenu(new VegItems("Panner Butter Masala",300));
   res.addMenu(new VegItems("mushroom Butter Masala",300));
   res.addMenu(new VegItems("tofu Butter Masala",300));
   res.addMenu(new VegItems("panner Butter Masala",300,true));
   res.addMenu(new NonVegItems("chicken Butter Masala",300,"Non Veg","chicken"));
   res.showMenu();
   Orders ord=res.placeOrder("akhila");;
   ord.addItems(res.getItem(0));
       ord.addItems(res.getItem(1));
       ord.addItems(res.getItem(2));
       ord.addItems(res.getItem(3));
       ord.addItems(res.getItem(4));
     res.showOrder();
     ord.prepareOrder();
     ord.generateBill(10);
   }
}


