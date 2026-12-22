public class ChatBot {

    public String getResponse(String message) {

        message = message.toLowerCase().trim();

        if (message.contains("hello") || message.contains("hi")) {
            return "Hello! How can I help you today?";
        }

        else if (message.contains("how are you")) {
            return "I'm doing great! Thanks for asking.";
        }

        else if (message.contains("your name")) {
            return "I'm a Java AI Chatbot.";
        }

        else if (message.contains("java")) {
            return "Java is a high-level, object-oriented programming language.";
        }

        else if (message.contains("oops")) {
            return "OOP stands for Object-Oriented Programming. It includes Encapsulation, Inheritance, Polymorphism and Abstraction.";
        }

        else if (message.contains("ai")) {
            return "Artificial Intelligence enables machines to learn, reason and solve problems.";
        }

        else if (message.contains("creator") || message.contains("created java")) {
            return "Java was developed by James Gosling at Sun Microsystems.";
        }

        else if (message.contains("bye")) {
            return "Goodbye! Have a wonderful day.";
        }

        else if (message.contains("thank")) {
            return "You're welcome!";
        }

        else {
            return "Sorry, I don't understand that question.";
        }
    }
}