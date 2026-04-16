package isp.lab3.exercise6;

public class VendingMachine {
    // Atribut static pentru instanța unică
    private static VendingMachine instance;

    private int credit = 0;
    private String[] products = {"Cola", "Pepsi", "Apa", "Bake Rolls"};
    private int[] prices = {5, 5, 3, 4};

    // Constructor PRIVATE
    private VendingMachine() {
    }

    // Metoda--- instanța unică
    public static VendingMachine getInstance() {
        if (instance == null) {
            instance = new VendingMachine();
        }
        return instance;
    }

    public void displayProducts() {
        System.out.println("\nProduse disponibile:");
        for (int i = 0; i < products.length; i++) {
            System.out.println(i + ". " + products[i] + " - " + prices[i] + " lei");
        }
    }

    public void insertCoin(int value) {
        this.credit += value;
        System.out.println("Credit adaugat. Credit total: " + this.credit);
    }

    public String selectProduct(int id) {
        if (id < 0 || id >= products.length) return "ID invalid!";

        if (credit >= prices[id]) {
            credit -= prices[id];
            return "Pofta buna! Ai primit: " + products[id];
        } else {
            return "Credit insuficient! Mai ai nevoie de " + (prices[id] - credit) + " lei.";
        }
    }

    public void displayCredit() {
        System.out.println("Credit curent: " + credit + " lei");
    }

    public void userMenu() {
        System.out.println("\n--- VENDING MACHINE (Singleton) ---");
        System.out.println("1. Produse | 2. Inserare bani | 3. Selectie | 4. Credit | 5. Iesire");
    }
}