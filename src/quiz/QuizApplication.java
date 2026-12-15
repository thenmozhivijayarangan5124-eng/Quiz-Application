
package quiz;

import java.util.Scanner;

public class QuizApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "1. Which language is used for Android development?",
            "2. Who developed Java?",
            "3. Which keyword is used to create an object?",
            "4. Which symbol is used to end a Java statement?",
            "5. Which method is the starting point of Java?"
        };

        String[][] options = {
            {"A. HTML", "B. Java", "C. CSS", "D. SQL"},
            {"A. James Gosling", "B. Dennis Ritchie", "C. Bill Gates", "D. Guido van Rossum"},
            {"A. class", "B. static", "C. new", "D. void"},
            {"A. .", "B. :", "C. ,", "D. ;"},
            {"A. start()", "B. main()", "C. run()", "D. execute()"}
        };

        char[] answers = {'B', 'A', 'C', 'D', 'B'};

        int score = 0;

        System.out.println("===== JAVA QUIZ APPLICATION =====");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = Character.toUpperCase(sc.next().charAt(0));

            if (userAnswer == answers[i]) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
                System.out.println("Correct answer: " + answers[i]);
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        if (score >= 4) {
            System.out.println("Excellent Performance!");
        } else if (score >= 2) {
            System.out.println("Good Try!");
        } else {
            System.out.println("Keep Practicing!");
        }

        sc.close();
    }
}
