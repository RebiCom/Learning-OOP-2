package isp.lab3.exercise5;

public class TestVendingMachine {

    public static void main(String[] args) {
        VendingMachine vm = new VendingMachine();

        vm.displayProducts();
        vm.insertCoin(10);

        String result = vm.selectProduct(0); // Testam cumpararea Cola (id 0)
        System.out.println("Rezultat test: " + result);
    }
}