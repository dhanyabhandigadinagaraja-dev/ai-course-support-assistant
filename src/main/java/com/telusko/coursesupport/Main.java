package com.telusko.coursesupport;

import com.telusko.coursesupport.service.CourseSupportService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in);
             CourseSupportService service = new CourseSupportService()) {

            System.out.println("================================");
            System.out.println("   AI COURSE SUPPORT ASSISTANT  ");
            System.out.println("================================");

            while (true) {

                System.out.print("\nStudent: ");
                String question = scanner.nextLine();

                // Type exit to leave the assistant.
                if (question.equalsIgnoreCase("exit")) {
                    System.out.println("Goodbye!");
                    break;
                }

                try {
                    // The supervisor handles the student request.
                    String response = service.ask(question);

                    System.out.println("\nAI Assistant:");
                    System.out.println(response);

                } catch (Exception e) {

                    // Report errors without terminating the console loop.
                    System.err.println(
                            "Request failed: " + e.getMessage()
                    );
                }
            }
        }
    }
}