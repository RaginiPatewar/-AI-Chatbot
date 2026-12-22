import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ChatBot bot = new ChatBot();

        System.out.println("======================================== - Main.java:11");
        System.out.println("JAVA AI CHATBOT - Main.java:12");
        System.out.println("======================================== - Main.java:13");

        System.out.println("Type 'bye' to exit.\n - Main.java:15");

        while (true) {

            System.out.print("You : - Main.java:19");

            String input = sc.nextLine();

            String response = bot.getResponse(input);

            System.out.println("Bot : - Main.java:25" + response);

            if (input.equalsIgnoreCase("bye")) {
                break;
            }

            System.out.println();
        }

        sc.close();
    }
}