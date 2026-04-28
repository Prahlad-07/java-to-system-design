/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.MeetingScheduler;

/*
 * Topic: Design a meeting scheduler.
 * Problem: Find a common available time slot across multiple participants for a requested duration.
 * Core Entities: MeetingScheduler, Participant, and TimeSlot.
 * Important 1: Model availability as time ranges so overlap logic stays reusable and easy to test.
 * Important 2: In interviews, discuss time zones, recurring meetings, room allocation, and conflict handling.
 * Interview Focus: This problem checks interval handling, list processing, and clean domain modeling.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MeetingSchedulerDemo {
    public static void main(String[] args) {
        Participant prahlad = new Participant("Prahlad", List.of(
                new TimeSlot(9, 11),
                new TimeSlot(14, 17)
        ));
        Participant sonal = new Participant("Sonal", List.of(
                new TimeSlot(10, 12),
                new TimeSlot(15, 18)
        ));
        Participant aman = new Participant("Aman", List.of(
                new TimeSlot(10, 11),
                new TimeSlot(16, 19)
        ));

        MeetingScheduler scheduler = new MeetingScheduler();
        Optional<TimeSlot> slot = scheduler.findCommonSlot(List.of(prahlad, sonal, aman), 1);
        System.out.println("Common meeting slot: " + slot.orElse(null));
    }
}

class MeetingScheduler {
    public Optional<TimeSlot> findCommonSlot(List<Participant> participants, int durationInHours) {
        List<TimeSlot> commonSlots = new ArrayList<>(participants.getFirst().freeSlots());

        for (int index = 1; index < participants.size(); index++) {
            commonSlots = intersect(commonSlots, participants.get(index).freeSlots());
        }

        for (TimeSlot slot : commonSlots) {
            if (slot.duration() >= durationInHours) {
                return Optional.of(new TimeSlot(slot.startHour(), slot.startHour() + durationInHours));
            }
        }
        return Optional.empty();
    }

    private List<TimeSlot> intersect(List<TimeSlot> left, List<TimeSlot> right) {
        List<TimeSlot> intersections = new ArrayList<>();
        for (TimeSlot leftSlot : left) {
            for (TimeSlot rightSlot : right) {
                int overlapStart = Math.max(leftSlot.startHour(), rightSlot.startHour());
                int overlapEnd = Math.min(leftSlot.endHour(), rightSlot.endHour());
                if (overlapStart < overlapEnd) {
                    intersections.add(new TimeSlot(overlapStart, overlapEnd));
                }
            }
        }
        return intersections;
    }
}

record Participant(String name, List<TimeSlot> freeSlots) {
}

record TimeSlot(int startHour, int endHour) {
    int duration() {
        return endHour - startHour;
    }
}
