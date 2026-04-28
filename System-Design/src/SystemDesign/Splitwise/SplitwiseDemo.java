/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.Splitwise;

/*
 * Topic: Design a Splitwise-like expense sharing system.
 * Problem: Record group expenses and compute who owes how much to whom after an equal split.
 * Core Entities: SplitwiseService, User, and balance sheet maps.
 * Important 1: Always store balances in a direction that is easy to read, such as debtor -> creditor -> amount.
 * Important 2: In interviews, discuss equal, exact, and percentage splits along with settlement and history tracking.
 * Interview Focus: This problem is popular because it tests maps, arithmetic rules, and clean modeling of financial relationships.
 */
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SplitwiseDemo {
    public static void main(String[] args) {
        User prahlad = new User("U1", "Prahlad");
        User sonal = new User("U2", "Sonal");
        User aman = new User("U3", "Aman");

        SplitwiseService splitwiseService = new SplitwiseService();
        splitwiseService.addEqualExpense(prahlad, List.of(prahlad, sonal, aman), 900);
        splitwiseService.addEqualExpense(sonal, List.of(prahlad, sonal), 300);
        splitwiseService.printBalances();
    }
}

class SplitwiseService {
    private final Map<String, Map<String, Double>> balances = new LinkedHashMap<>();

    public void addEqualExpense(User paidBy, List<User> participants, double totalAmount) {
        double eachShare = totalAmount / participants.size();

        for (User participant : participants) {
            if (participant.id().equals(paidBy.id())) {
                continue;
            }

            balances.computeIfAbsent(participant.id(), ignored -> new LinkedHashMap<>())
                    .merge(paidBy.id(), eachShare, Double::sum);
        }
    }

    public void printBalances() {
        for (Map.Entry<String, Map<String, Double>> debtorEntry : balances.entrySet()) {
            for (Map.Entry<String, Double> creditorEntry : debtorEntry.getValue().entrySet()) {
                System.out.println(debtorEntry.getKey() + " owes " + creditorEntry.getKey() + " -> " + creditorEntry.getValue());
            }
        }
    }
}

record User(String id, String name) {
}
