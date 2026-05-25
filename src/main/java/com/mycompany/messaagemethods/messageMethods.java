/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.messaagemethods;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.Random;

public class messageMethods { 

    Scanner input = new Scanner(System.in);
    Random random = new Random();
    

    String[] sentMessages = new String[100];
    String[] storedMessages = new String[100];
    String[] disregardedMessages = new String[100];
    String[] messageHashes = new String[100];
    String[] recipients = new String[100];

    int sentCount = 0;
    int storedCount = 0;
    int disregardCount = 0;
    private String recipient;
    private String message;

    public boolean checkMessageID(String message) {
        return message.length() <= 250;
    }

    public boolean checkRecipientCell(String number) {
        return number.startsWith("+27") && number.length() <= 13;
    }

    public String createMessageHash(String message, int number) {
        int randomNum = random.nextInt(999999);
        return "MSG" + number + randomNum;
    }

    public void sendMessage() {

        System.out.print("Enter recipient number: ");
        String recipient = input.nextLine();

        if (!checkRecipientCell(recipient)) {
            System.out.println("Cell phone number incorrectly formatted");
            return;
        }

        System.out.print("Enter your message: ");
        String message = input.nextLine();

        if (!checkMessageID(message)) {
            System.out.println("Message must be less than 250 characters");
            return;
        }

        System.out.println("0. Send");
        System.out.println("1. Disregard");
        System.out.println("2. Store");

        int choice = input.nextInt();
        input.nextLine();

        String hash = createMessageHash(message, sentCount);

        switch (choice) {

            case 0:
                sentMessages[sentCount] = message;
                recipients[sentCount] = recipient;
                messageHashes[sentCount] = hash;
                sentCount++;
                System.out.println("Message sent");
                break;

            case 1:
                disregardedMessages[disregardCount++] = message;
                System.out.println("Message disregarded");
                break;

            case 2:
                storedMessages[storedCount++] = message;
                System.out.println("Message stored");
                break;

            default:
                System.out.println("Invalid choice");
        }
    }

    public void displaySentMessages() {

        if (sentCount == 0) {
            System.out.println("No sent messages");
            return;
        }

        for (int i = 0; i < sentCount; i++) {
            System.out.println("Message: " + sentMessages[i]);
            System.out.println("Recipient: " + recipients[i]);
            System.out.println("Hash: " + messageHashes[i]);
        }
    }

    public void displayLongestMessage() {

        if (sentCount == 0) {
            System.out.println("No messages");
            return;
        }

        String longest = sentMessages[0];

        for (int i = 1; i < sentCount; i++) {
            if (sentMessages[i].length() > longest.length()) {
                longest = sentMessages[i];
            }
        }

        System.out.println("Longest message: " + longest);
    }

    public void searchMessage(String hash) {

        for (int i = 0; i < sentCount; i++) {
            if (messageHashes[i].equals(hash)) {
                System.out.println("Found: " + sentMessages[i]);
                return;
            }
        }

        System.out.println("Message not found");
    }

    public void displayReport() {

        if (sentCount == 0) {
            System.out.println("No messages");
            return;
        }

        System.out.println("\nMESSAGE REPORT");

        for (int i = 0; i < sentCount; i++) {
            System.out.println("Hash: " + messageHashes[i]);
            System.out.println("Recipient: " + recipients[i]);
            System.out.println("Message: " + sentMessages[i]);
            System.out.println();
        }

        try (FileWriter writer = new FileWriter("messages.json", true)) {

            writer.write("{");
            String messageID = null;
            writer.write("\"MessageID\":\"" + messageID + "\",");
            writer.write("\"Recipient\":\"" + recipient + "\",");
            writer.write("\"Message\":\"" + message + "\"");
            writer.write("}\n");
        } catch (IOException e) {
            System.out.println("Error storing message.");
        }
    }
}
