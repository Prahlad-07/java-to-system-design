/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package Optionals;

/*
 * Topic: Optional and null safety.
 * Important 1: Optional makes missing values explicit and avoids accidental NullPointerException cases.
 * Important 2: Use Optional to model absence clearly, but do not overuse it for every field.
 */
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class NPEDemo {
    private static final Map<Integer, UserProfile> USERS = new LinkedHashMap<>();

    static {
        USERS.put(1, new UserProfile("prahlad", "pk"));
        USERS.put(2, new UserProfile("sonal", "sonu"));
    }

    public static void main(String[] args) {
        try {
            System.out.println("Unsafe nickname lookup: " + getNicknameUnsafe(99));
        } catch (NullPointerException exception) {
            System.out.println("Unsafe lookup failed because the user was missing.");
        }

        String safeNickname = getNicknameSafe(99).orElse("GUEST");
        System.out.println("Safe nickname lookup: " + safeNickname);
        System.out.println("Existing nickname: " + getNicknameSafe(1).orElse("GUEST"));
    }

    private static String getNicknameUnsafe(int userId) {
        return USERS.get(userId).getNickname().toUpperCase();
    }

    private static Optional<String> getNicknameSafe(int userId) {
        return Optional.ofNullable(USERS.get(userId))
                .map(UserProfile::getNickname)
                .map(String::toUpperCase);
    }

    private static final class UserProfile {
        private final String username;
        private final String nickname;

        private UserProfile(String username, String nickname) {
            this.username = username;
            this.nickname = nickname;
        }

        private String getUsername() {
            return username;
        }

        private String getNickname() {
            return nickname;
        }
    }
}
