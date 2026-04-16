package isp.lab3.exercise6;
import java.util.Scanner;

public class MainOfExercise6 {
    public static void main(String[] args) {
        // NU folosesc 'new', ci getInstance()
        VendingMachine vm = VendingMachine.getInstance();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            vm.userMenu();
            System.out.print("Optiune: ");
            int option = sc.nextInt();

            // Format'switch' --- evit erorile de versiune
            switch (option) {
                case 1:
                    vm.displayProducts();
                    break;
                case 2:
                    System.out.print("Introdu suma: ");
                    vm.insertCoin(sc.nextInt());
                    break;
                case 3:
                    System.out.print("Introdu ID produs: ");
                    int id = sc.nextInt();
                    System.out.println(vm.selectProduct(id));
                    break;
                case 4:
                    vm.displayCredit();
                    break;
                case 5:
                    running = false;
                    System.out.println("La revedere!");
                    break;
                default:
                    System.out.println("Optiune invalida!");
                    break;
            }
        }
        sc.close();
    }
}