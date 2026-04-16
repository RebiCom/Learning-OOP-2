package isp.lab3.exercise5;
import java.util.Scanner;

public class MainOfExercise5 {
    public static void main(String[] args) {
        VendingMachine vm = new VendingMachine();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            vm.userMenu();
            System.out.print("Alege optiune: ");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    vm.displayProducts();
                    break;
                case 2:
                    System.out.print("Suma: ");
                    vm.insertCoin(sc.nextInt());
                    break;
                case 3:
                    System.out.print("ID Produs: ");
                    System.out.println(vm.selectProduct(sc.nextInt()));
                    break;
                case 4:
                    vm.displayCredit();
                    break;
                default:
                    running = false;
                    break;
            }
        }
        System.out.println("La revedere!");
    }
}