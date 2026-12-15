
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean playAgain;

        do {
            runQuiz();

            System.out.print("\nPlay again? (y/n): ");
            String choice = scanner.nextLine().trim();

            playAgain = choice.equalsIgnoreCase("y");

        } while (playAgain);

        System.out.println("Thanks for playing!");

        scanner.close();
    }

    static void runQuiz() {

        String[] questions = {
            "Which keyword is used to declare a class in Java?",
            "Which method is the entry point of a Java program?",
            "Which data type stores true or false values?",
            "Which command prints text in Java?",
            "Which operator checks equality in Java?"
        };

        String[][] options = {
            {"1. class", "2. define", "3. new", "4. object"},
            {"1. start()", "2. main()", "3. run()", "4. begin()"},
            {"1. int", "2. String", "3. boolean", "4. char"},
            {"1. System.out.println()", "2. print.text()", "3. console.write()", "4. display()"},
            {"1. =", "2. !=", "3. >=", "4. =="}
        };

        int[] correctAnswers = {1, 2, 3, 1, 4};

        int score = 0;

        System.out.println("\n===== JAVA QUIZ GAME =====");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            int answer = readAnswer();

            if (answer == correctAnswers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Incorrect!");
                System.out.println("Correct answer: "
                        + correctAnswers[i]);
            }
        }

        double percentage =
                (score * 100.0) / questions.length;

        System.out.println("\n===== QUIZ RESULTS =====");
        System.out.println("Your score: "
                + score + "/" + questions.length);

        System.out.printf("Percentage: %.0f%%%n", percentage);
    }

    static int readAnswer() {

        while (true) {

            System.out.print("Your answer (1-4): ");

            String input = scanner.nextLine().trim();

            try {
                int answer = Integer.parseInt(input);

                if (answer >= 1 && answer <= 4) {
                    return answer;
                }

            } catch (NumberFormatException e) {
                // Invalid input
            }

            System.out.println(
                    "Invalid input! Please enter a number from 1 to 4."
            );
        }
    }
}
