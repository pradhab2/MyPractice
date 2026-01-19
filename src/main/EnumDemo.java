package main;

enum Laptops{
    MacBook(2000), XPS (1800), Lenevo(1500), Surface;  // Here the listed values are objects of the enum class
    private int price;

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    Laptops() {
        price= 500;
    }

    Laptops(int price) {
        this.price = price;
    }
}

public class EnumDemo {
    public static void main(String[] args) {
        for (Laptops lap: Laptops.values()) {
            System.out.println(lap.ordinal()+"."+lap + ":"+ lap.getPrice());
        }
    }
}
