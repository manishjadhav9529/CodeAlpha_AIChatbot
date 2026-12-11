package com.manish;



public class Chatbot {

    public String getResponse(String message) {

        message = message.toLowerCase().trim();

        if (message.equals("hi") ||
            message.equals("hello") ||
            message.equals("hallo") ||
            message.equals("hey")) {

            return "Hello! Welcome to CodeAlpha AI Chatbot.";

        } else if (message.contains("good morning")) {

            return "Good morning! Have a great day.";

        } else if (message.contains("good evening")) {

            return "Good evening! How can I help you?";

        } else if (message.contains("your name")) {

            return "I am CodeAlpha AI Chatbot.";

        } else if (message.contains("how are you")) {

            return "I am fine! How can I help you?";

        } else if (message.contains("java")) {

            return "Java is a popular object-oriented programming language.";

        } else if (message.contains("python")) {

            return "Python is a simple and powerful programming language.";

        } else if (message.contains("internship")) {

            return "Welcome to CodeAlpha Java Programming Internship!";

        } else if (message.contains("help")) {

            return "I can answer questions about Java, Python and internships.";

        } else if (message.contains("thank")) {

            return "You're welcome! Happy to help.";

        } else if (message.equals("bye")) {

            return "Goodbye! Have a nice day.";

        } else {

            return "Sorry, I don't understand. Please ask something else.";
        }
    }
}
