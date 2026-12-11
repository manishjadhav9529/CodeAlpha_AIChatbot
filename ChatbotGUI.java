package com.manish;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    private Chatbot bot;

    public ChatbotGUI() {

        bot = new Chatbot();

        setTitle("CodeAlpha AI Chatbot");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        chatArea.setText("Chatbot: Hello! Welcome to CodeAlpha AI Chatbot.\n");
        chatArea.append("Chatbot: Type 'bye' to exit.\n\n");

        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        setVisible(true);
    }

    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String response = bot.getResponse(message);

        chatArea.append("Chatbot: " + response + "\n\n");

        inputField.setText("");

        if (message.equalsIgnoreCase("bye")) {
            inputField.setEnabled(false);
            sendButton.setEnabled(false);
        }
    }

    public static void main(String[] args) {

        new ChatbotGUI();
    }
}

