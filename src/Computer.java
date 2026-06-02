public class Computer {
    public double calculatePrice(double basePrice){
        System.out.println("\n[Using basePrice only]");
        System.out.printf("Final Price = %.1f",basePrice);
        return basePrice;
    }
    public double calculatePrice(double basePrice, double tax){
        System.out.println("\n[Using basePrice + tax]");
        System.out.printf("Final Price = %.1f",basePrice+tax);
        return basePrice + tax;
    }
    public double calculatePrice(double basePrice, double tax, double discount){
        System.out.println("\n[Using basePrice + tax + discount]");
        System.out.printf("Final Price = %.1f",basePrice+tax-discount);
        return basePrice + tax - discount;
    }
}
