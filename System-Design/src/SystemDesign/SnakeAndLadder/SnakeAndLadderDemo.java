/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.SnakeAndLadder;

/*
 * Topic: Design a Snake and Ladder game.
 * Problem: Move players based on dice rolls, apply snake or ladder jumps, and decide the winner.
 * Core Entities: GameBoard, Player, and jump mapping.
 * Important 1: Keep board jump rules separate from player turn logic so the design stays clear.
 * Important 2: In interviews, discuss configurable board size, multiple dice, and game service separation.
 * Interview Focus: This is a classic fresher LLD problem because it is small but still tests classes, maps, and control flow.
 */
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;

public class SnakeAndLadderDemo {
    public static void main(String[] args) {
        GameBoard board = new GameBoard(100);
        board.addJump(3, 22);
        board.addJump(17, 4);
        board.addJump(20, 29);
        board.addJump(27, 1);

        Queue<Integer> diceRolls = new ArrayDeque<>();
        diceRolls.offer(3);
        diceRolls.offer(4);
        diceRolls.offer(6);
        diceRolls.offer(5);
        diceRolls.offer(2);

        Player prahlad = new Player("Prahlad");
        while (!diceRolls.isEmpty()) {
            int roll = diceRolls.poll();
            board.playTurn(prahlad, roll);
            if (prahlad.position() == 100) {
                break;
            }
        }
    }
}

class GameBoard {
    private final int lastCell;
    private final Map<Integer, Integer> jumps = new LinkedHashMap<>();

    GameBoard(int lastCell) {
        this.lastCell = lastCell;
    }

    public void addJump(int start, int end) {
        jumps.put(start, end);
    }

    public void playTurn(Player player, int diceRoll) {
        int tentativePosition = player.position() + diceRoll;
        if (tentativePosition > lastCell) {
            System.out.println(player.name() + " rolled " + diceRoll + " but stays at " + player.position());
            return;
        }

        int finalPosition = jumps.getOrDefault(tentativePosition, tentativePosition);
        player.moveTo(finalPosition);
        System.out.println(player.name() + " rolled " + diceRoll + " and moved to " + finalPosition);
    }
}

class Player {
    private final String name;
    private int position;

    Player(String name) {
        this.name = name;
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }

    public void moveTo(int position) {
        this.position = position;
    }
}
