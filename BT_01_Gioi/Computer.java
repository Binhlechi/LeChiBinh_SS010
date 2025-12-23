package BT_01_Gioi;

public class Computer {
    public double caculatePrice(double basePrice){
        System.out.println("Công thức: Giá gốc");
        return basePrice;
    }
    public double caculatePrice(double basePrice,double tax){
        System.out.println("Công thức: Giá gốc + Thuế");
        return basePrice + basePrice * tax;
    }
    public double caculatePrice(double basePrice,double tax,double discount){
        System.out.println("Công thức: Giá gốc + Thuế - Giảm giá");
        return basePrice + basePrice * tax - discount;
    }
}
