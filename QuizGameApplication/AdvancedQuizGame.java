import java.util.*;

class Question {
    String question, A, B, C, D, correct, hint;

    Question(String q, String A, String B, String C, String D, String correct, String hint) {
        this.question = q;
        this.A = A;
        this.B = B;
        this.C = C;
        this.D = D;
        this.correct = correct;
        this.hint = hint;
    }
}

public class AdvancedQuizGame {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.println("\nSelect Category:");
            System.out.println("1. General Knowledge");
            System.out.println("2. Programming");
            int category = sc.nextInt();
            sc.nextLine();

            ArrayList<Question> questions = loadQuestions(category);
            Collections.shuffle(questions);

            double score = 0;
            int correctAns = 0, wrongAns = 0;

            boolean fiftyUsed = false, hintUsed = false, skipUsed = false;

            for (int i = 0; i < 5; i++) {
                Question q = questions.get(i);

                System.out.println("\n-----------------------------");
                System.out.println("Question " + (i + 1) + " of 5");
                System.out.println("Q: " + q.question);

                System.out.println("A. " + q.A);
                System.out.println("B. " + q.B);
                System.out.println("C. " + q.C);
                System.out.println("D. " + q.D);

                System.out.println("\nOptions: A/B/C/D | H-Hint | F-50-50 | S-Skip");

                String ans = sc.next().toUpperCase();

                // Hint
                if (ans.equals("H") && !hintUsed) {
                    System.out.println("Hint: " + q.hint);
                    hintUsed = true;
                    i--; 
                    continue;
                }

                // Skip
                if (ans.equals("S") && !skipUsed) {
                    System.out.println("Question Skipped!");
                    skipUsed = true;
                    continue;
                }

                // 50-50
                if (ans.equals("F") && !fiftyUsed) {
                    fiftyUsed = true;
                    System.out.println("50-50 Applied!");

                    // Show correct + one random wrong option
                    ArrayList<String> options = new ArrayList<>(Arrays.asList("A","B","C","D"));
                    options.remove(q.correct);
                    Collections.shuffle(options);

                    String wrongOption = options.get(0);

                    System.out.println(q.correct + ". " + getOptionText(q, q.correct));
                    System.out.println(wrongOption + ". " + getOptionText(q, wrongOption));

                    ans = sc.next().toUpperCase();
                }

                // Validate input
                while (!ans.matches("[ABCD]")) {
                    System.out.print("Invalid! Enter A/B/C/D: ");
                    ans = sc.next().toUpperCase();
                }

                // Check answer
                if (ans.equals(q.correct)) {
                    System.out.println("Correct!");
                    score += 1;
                    correctAns++;
                } else {
                    System.out.println("Wrong! Correct answer is " + q.correct);
                    score -= 0.25;
                    wrongAns++;
                }

                // 🔥 REAL-TIME SCORE DISPLAY
                System.out.println("\n----- LIVE SCORE -----");
                System.out.println("Score: " + score);
                System.out.println("Correct: " + correctAns);
                System.out.println("Wrong: " + wrongAns);

                double accuracy = (correctAns / (double)(i + 1)) * 100;
                System.out.printf("Accuracy: %.2f%%\n", accuracy);
            }

            // Final Result
            double percentage = (correctAns / 5.0) * 100;
            String grade;

            if (percentage >= 80) grade = "A";
            else if (percentage >= 60) grade = "B";
            else if (percentage >= 40) grade = "C";
            else grade = "Fail";

            System.out.println("\n========== FINAL RESULT ==========");
            System.out.println("Player: " + name);
            System.out.println("Final Score: " + score);
            System.out.println("Correct Answers: " + correctAns);
            System.out.println("Wrong Answers: " + wrongAns);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);

            System.out.println("\n1. Restart");
            System.out.println("2. Exit");
            choice = sc.nextInt();
            sc.nextLine();

        } while (choice == 1);

        System.out.println("Thank you!");
    }

    // Helper method for 50-50
    static String getOptionText(Question q, String option) {
        switch (option) {
            case "A": return q.A;
            case "B": return q.B;
            case "C": return q.C;
            case "D": return q.D;
        }
        return "";
    }

    static ArrayList<Question> loadQuestions(int category) {
        ArrayList<Question> list = new ArrayList<>();

        if (category == 1) {
            list.add(new Question("Capital of India?", "Mumbai", "Delhi", "Chennai", "Kolkata", "B", "It's in North India"));
            list.add(new Question("National Animal?", "Lion", "Tiger", "Elephant", "Deer", "B", "Striped animal"));
            list.add(new Question("5 + 3 = ?", "6", "7", "8", "9", "C", "Simple addition"));
            list.add(new Question("Sun rises in?", "West", "East", "North", "South", "B", "Opposite of West"));
            list.add(new Question("Largest planet?", "Earth", "Mars", "Jupiter", "Venus", "C", "Gas giant"));
            list.add(new Question("Currency of India?", "Dollar", "Rupee", "Euro", "Yen", "B", "₹ symbol"));
        } else {
            list.add(new Question("Java is?", "OS", "Language", "Browser", "Hardware", "B", "Used for coding"));
            list.add(new Question("FIFO used in?", "Stack", "Queue", "Tree", "Graph", "B", "First In First Out"));
            list.add(new Question("OOP stands for?", "Object Oriented Programming", "Only One Program", "Output Operation", "None", "A", "Full form"));
            list.add(new Question("Extension of Java file?", ".py", ".c", ".java", ".txt", "C", "Programming file"));
            list.add(new Question("Which is loop?", "if", "for", "class", "int", "B", "Iteration"));
            list.add(new Question("Which is not data type?", "int", "float", "print", "char", "C", "Function"));
        }

        return list;
    }
}