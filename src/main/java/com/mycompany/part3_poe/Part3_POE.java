package com.mycompany.part3_poe;

import java.util.Scanner;

public class Part3_POE {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Login authSystem = new Login();
        
        System.out.println("=== QuickChat Registration ===");
        System.out.print("Enter First Name: ");
        String fName = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lName = scanner.nextLine();
        System.out.print("Enter Username (Must contain '_' and max 5 characters): ");
        String user = scanner.nextLine();
        System.out.print("Enter Password (Min 8 chars, with 1 uppercase, 1 digit and 1 Special): ");
        String pass = scanner.nextLine();
        System.out.print("Enter South African Cell Phone Number (with Country Code +27): ");
        String cell = scanner.nextLine();

        String regResult = authSystem.registerUser(user, pass, fName, lName, cell);
        System.out.println("\n" + regResult);

        System.out.println("\n=== QuickChat Login ===");
        System.out.print("Enter Username: ");
        String loginUser = scanner.nextLine();
        System.out.print("Enter Password: ");
        String loginPass = scanner.nextLine();

        boolean isSuccess = authSystem.loginUser(loginUser, loginPass);
        System.out.println(authSystem.returnLoginStatus(isSuccess));

        if (!isSuccess) {
            System.out.println("Application locked due to authentication failure.");
            return;
        }

        System.out.println("\nWelcome to QuickChat.");
        
        System.out.print("How many messages do you wish to enter during this session? ");
        int totalAllowed = scanner.nextInt();
        scanner.nextLine();

        // Instantiate our messaging system sizing our fixed arrays perfectly
        Message messagingSystem = new Message(totalAllowed);

        int currentCount = 0;
        boolean keepRunning = true;

        while (keepRunning) {
            System.out.println("\n===Menu Option===");
            System.out.println("Main Menu:");
            System.out.println("Option 1) Send Messages");
            System.out.println("Option 2) Show recently sent messages");
            System.out.println("Option 3) Quit");
            System.out.println("Option 4) Stored Messages");
            System.out.print("Select an option: ");
            
            int menuChoice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (menuChoice) {
                case 1:
                    if (currentCount >= totalAllowed) {
                        System.out.println("Execution Limit reached! You cannot send more than " + totalAllowed + " messages.");
                        break;
                    }
                    
                    System.out.print("Enter recipient cell phone number: ");
                    String targetCell = scanner.nextLine();
                    System.out.print("Enter message content: ");
                    String text = scanner.nextLine();

                    String status = messagingSystem.processMessageInput(targetCell, text);
                    System.out.println(status);

                    if (status.equals("Message ready to send.")) {
                        System.out.println("\nAction Options:");
                        System.out.println("1): Send Message");
                        System.out.println("2): Disregard Message");
                        System.out.println("3): Store Message");
                        System.out.print("Select handling code: ");
                        int action = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println(messagingSystem.SentMessage(action, targetCell, text));
                        messagingSystem.displayMessageDetails();
                        currentCount++;
                    }
                    break;

                case 2:
                    System.out.println("=== Recently Sent Messages ===");
                    messagingSystem.displaySentMessages();
                    break;

                case 3:
                    keepRunning = false;
                    System.out.println("Exiting application... Total processing completed.");
                    System.out.println("Total accumulation of messages processed: " + messagingSystem.returnTotalMessagesSent());
                    break;

                case 4:
                    
                    //START OF PART 3
                    
                    boolean inSubMenu = true;
                    while (inSubMenu) {
                        System.out.println("\n--- Stored Messages Sub-Menu ---");
                        System.out.println("a. Display sender and recipient of all stored messages");
                        System.out.println("b. Display the longest stored message");
                        System.out.println("c. Search for a message ID");
                        System.out.println("d. Search for all messages by a particular recipient");
                        System.out.println("e. Delete a message using message hash");
                        System.out.println("f. Display full report details");
                        System.out.println("g. Return to Main Menu");
                        System.out.print("Select a feature (a-g): ");
                        String choice = scanner.nextLine().toLowerCase().trim();

                        switch (choice) {
                            case "a":
                                messagingSystem.displaySendersAndRecipients();
                                break;
                            case "b":
                                System.out.println(messagingSystem.getLongestMessage());
                                break;
                            case "c":
                                System.out.print("Enter Message ID to search: ");
                                String searchId = scanner.nextLine();
                                System.out.println(messagingSystem.searchByMessageId(searchId));
                                break;
                            case "d":
                                System.out.print("Enter Recipient Number to search: ");
                                String searchRecipient = scanner.nextLine();
                                messagingSystem.searchByRecipient(searchRecipient);
                                break;
                            case "e":
                                System.out.print("Enter Message Hash to delete: ");
                                String targetHash = scanner.nextLine();
                                System.out.println(messagingSystem.deleteMessageByHash(targetHash));
                                break;
                            case "f":
                                messagingSystem.displayFullReport();
                                break;
                            case "g":
                                inSubMenu = false;
                                break;
                            default:
                                System.out.println("Invalid choice. Please select from a to g.");
                        }
                    }
                    
                    // END OF PART 3
                    
                    break;

                default:
                    System.out.println("Invalid numeric option chosen. Please select 1, 2, 3, or 4.");
            }
        }
        scanner.close();
    }
}