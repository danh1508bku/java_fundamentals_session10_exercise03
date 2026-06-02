//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Computer computer = new Computer();
        computer.calculatePrice(1000);
        System.out.println("");
        computer.calculatePrice(1000,100);
        System.out.println("");
        computer.calculatePrice(1000,100,50);
    }
}