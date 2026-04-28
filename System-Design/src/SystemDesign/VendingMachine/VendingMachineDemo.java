/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.VendingMachine;

/*
 * Topic: Design a Vending Machine.
 * Problem: Manage product slots, customer balance, product selection, stock updates, and change calculation.
 * Core Entities: VendingMachine, ProductSlot, and Product.
 * Important 1: Keep slot state, machine balance, and product metadata separate so rules remain easy to follow.
 * Important 2: In interviews, explain sold-out handling, refund flow, inventory refill, and support for multiple payment modes.
 * Interview Focus: This is a common fresher LLD problem because it tests state changes and business validation in a small domain.
 */
import java.util.LinkedHashMap;
import java.util.Map;

public class VendingMachineDemo {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.addSlot(new ProductSlot("A1", new Product("Chips", 30), 5));
        vendingMachine.addSlot(new ProductSlot("B1", new Product("Juice", 45), 2));

        vendingMachine.insertMoney(50);
        vendingMachine.dispense("A1");

        vendingMachine.insertMoney(40);
        vendingMachine.dispense("B1");

        System.out.println("Machine balance after transactions: " + vendingMachine.getInsertedBalance());
    }
}

class VendingMachine {
    private final Map<String, ProductSlot> slotsByCode = new LinkedHashMap<>();
    private int insertedBalance;

    public void addSlot(ProductSlot slot) {
        slotsByCode.put(slot.getCode(), slot);
    }

    public void insertMoney(int amount) {
        insertedBalance += amount;
        System.out.println("Inserted: " + amount + ", current balance: " + insertedBalance);
    }

    public void dispense(String slotCode) {
        ProductSlot slot = slotsByCode.get(slotCode);
        if (slot == null) {
            System.out.println("Invalid slot: " + slotCode);
            return;
        }
        if (slot.getQuantity() == 0) {
            System.out.println("Product out of stock for slot: " + slotCode);
            return;
        }
        if (insertedBalance < slot.getProduct().price()) {
            System.out.println("Insufficient balance for product: " + slot.getProduct().name());
            return;
        }

        slot.reduceQuantity();
        insertedBalance -= slot.getProduct().price();
        System.out.println("Dispensed: " + slot.getProduct().name() + ", remaining balance: " + insertedBalance);
    }

    public int getInsertedBalance() {
        return insertedBalance;
    }
}

class ProductSlot {
    private final String code;
    private final Product product;
    private int quantity;

    ProductSlot(String code, Product product, int quantity) {
        this.code = code;
        this.product = product;
        this.quantity = quantity;
    }

    public String getCode() {
        return code;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void reduceQuantity() {
        quantity--;
    }
}

record Product(String name, int price) {
}
