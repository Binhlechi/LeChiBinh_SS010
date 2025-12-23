package BT_01_Gioi;

public class Main {
    public static void main(String[] args) {
        Computer c =  new Computer();
        double price1 = c.caculatePrice(10000);
        System.out.println("Giá cuối cùng: " +price1);
        double price2 = c.caculatePrice(10000, 0.1);
        System.out.println("Giá cuối cùng: " +price2);
        double price3 = c.caculatePrice(10000, 0.1, 5000);
        System.out.println("Giá cuối cùng: " +price3);
    }
}
