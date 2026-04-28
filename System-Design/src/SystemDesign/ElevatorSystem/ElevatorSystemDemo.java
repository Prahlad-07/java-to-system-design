/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.ElevatorSystem;

/*
 * Topic: Design an Elevator System.
 * Problem: Accept floor requests, choose an elevator, move it to pickup and destination floors, and update status.
 * Core Entities: ElevatorController, Elevator, and ElevatorStatus.
 * Important 1: Keep request assignment logic in a controller so each elevator stays focused on movement and status updates.
 * Important 2: In interviews, discuss scheduling strategy, multiple requests, up/down queues, and idle elevator optimization.
 * Interview Focus: This problem is useful for freshers because it tests coordination between objects and decision logic.
 */
import java.util.ArrayList;
import java.util.List;

public class ElevatorSystemDemo {
    public static void main(String[] args) {
        ElevatorController controller = new ElevatorController(List.of(
                new Elevator(1, 0),
                new Elevator(2, 5)
        ));

        controller.handleRequest(2, 8);
        controller.handleRequest(6, 1);
    }
}

class ElevatorController {
    private final List<Elevator> elevators = new ArrayList<>();

    ElevatorController(List<Elevator> elevators) {
        this.elevators.addAll(elevators);
    }

    public void handleRequest(int sourceFloor, int destinationFloor) {
        Elevator assignedElevator = findBestElevator(sourceFloor);
        System.out.println("Assigned elevator " + assignedElevator.getId() + " for request " + sourceFloor + " -> " + destinationFloor);
        assignedElevator.moveTo(sourceFloor);
        assignedElevator.moveTo(destinationFloor);
        assignedElevator.markIdle();
        System.out.println();
    }

    private Elevator findBestElevator(int sourceFloor) {
        Elevator bestElevator = elevators.getFirst();
        int bestDistance = Math.abs(bestElevator.getCurrentFloor() - sourceFloor);

        for (Elevator elevator : elevators) {
            int currentDistance = Math.abs(elevator.getCurrentFloor() - sourceFloor);
            if (currentDistance < bestDistance) {
                bestDistance = currentDistance;
                bestElevator = elevator;
            }
        }
        return bestElevator;
    }
}

class Elevator {
    private final int id;
    private int currentFloor;
    private ElevatorStatus status = ElevatorStatus.IDLE;

    Elevator(int id, int currentFloor) {
        this.id = id;
        this.currentFloor = currentFloor;
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void moveTo(int targetFloor) {
        if (targetFloor > currentFloor) {
            status = ElevatorStatus.MOVING_UP;
        } else if (targetFloor < currentFloor) {
            status = ElevatorStatus.MOVING_DOWN;
        }

        System.out.println("Elevator " + id + " moving from floor " + currentFloor + " to floor " + targetFloor + " with status " + status);
        currentFloor = targetFloor;
    }

    public void markIdle() {
        status = ElevatorStatus.IDLE;
        System.out.println("Elevator " + id + " is now idle at floor " + currentFloor);
    }
}

enum ElevatorStatus {
    IDLE,
    MOVING_UP,
    MOVING_DOWN
}
