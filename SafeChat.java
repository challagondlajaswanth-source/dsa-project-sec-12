import java.util.Scanner;

public class SafeChat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] badWords = {
            "idiot", "stupid", "hate", "abuse",
            "fool", "damn"
        };

        System.out.println("===== SAFECHAT =====");
        System.out.print("Enter your message: ");
        String message = sc.nextLine().toLowerCase();

        boolean harmful = false;

        for (String word : badWords) {
            if (message.matches(".*\\b" + word + "\\b.*")) {
                harmful = true;
                break;
            }
        }

        if (harmful) {
            System.out.println("Message Status: BLOCKED");
            System.out.println("Warning: Harmful content detected!");
        } else {
            System.out.println("Message Status: SAFE");
            System.out.println("Message sent successfully.");
        }

        sc.close();
    }
}
