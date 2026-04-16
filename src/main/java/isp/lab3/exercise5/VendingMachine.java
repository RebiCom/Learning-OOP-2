package isp.lab3.exercise5;

public class VendingMachine {

    private int credit = 0;
    private String[] products = {"Cola", "Pepsi", "Apa", "Bake Rolls"};
    private int[] prices = {5, 5, 3, 4};

    public void displayProducts() {
        System.out.println("Produse disponibile:");
        for (int i = 0; i < products.length; i++) {
            System.out.println("ID: " + i + " | " + products[i] + " - Pret: " + prices[i]);
        }
    }

    public void insertCoin(int value) {
        this.credit += value;
        System.out.println("Credit actualizat: " + this.credit);
    }

    public String selectProduct(int id) {
        if (id < 0 || id >= products.length) {
            return "ID invalid!";
        }
        if (credit >= prices[id]) {
            credit -= prices[id];
            return "Ai cumparat: " + products[id];
        } else {
            return "Credit insuficient!";
        }
    }

    public void displayCredit() {
        System.out.println("Credit curent: " + credit);
    }

    public void userMenu() {
        System.out.println("\n--- MENU VENDING MACHINE ---");
        System.out.println("1. Afisare produse");
        System.out.println("2. Introdu monede");
        System.out.println("3. Selecteaza produs");
        System.out.println("4. Afisare credit");
    }
}