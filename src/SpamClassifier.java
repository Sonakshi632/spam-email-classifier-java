import java.util.*;

public class SpamClassifier {
    // Very simple keyword-based spam classifier
    private static final Set<String> spamWords = new HashSet<>(Arrays.asList(
        "win", "free", "money", "offer", "lottery", "prize"
    ));

    public static boolean isSpam(String email) {
        String lower = email.toLowerCase();
        for (String word : spamWords) {
            if (lower.contains(word)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an email text:");
        String email = sc.nextLine();

        if (isSpam(email)) {
            System.out.println("⚠️ This email looks like SPAM!");
        } else {
            System.out.println("✅ This email looks SAFE.");
        }
    }
}
 
