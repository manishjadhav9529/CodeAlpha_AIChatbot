package com.manish;


import java.util.Scanner;

public class ChatbotApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Chatbot bot = new Chatbot();

        System.out.println("================================");
        System.out.println("         AI CHATBOT          ");
        System.out.println("================================");

        System.out.println("Chatbot: Hello! Welcome to AI Chatbot.");
        System.out.println("Chatbot: Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou: ");

            String message = sc.nextLine();

            String response = bot.getResponse(message);

            System.out.println("Chatbot: " + response);

            if (message.trim().equalsIgnoreCase("bye")) {
                break;
            }
        }

        System.out.println("\nChat session ended.");

        sc.close();
    }
}

