import java.util.Scanner;
public class QuizApp {
    static class Question {
        String text;
        int correctAnswerHash; // stores a hash instead of the real letter
        Question(String text, char correctAnswer) {
            this.text = text;
            this.correctAnswerHash = hash(correctAnswer);
        }
        // Simple hash function to obscure the real answer
        static int hash(char answer) {
            return Character.toString(answer).toLowerCase().hashCode() * 31 + 7;
        }
        boolean isCorrect(char userAnswer) {
            return hash(userAnswer) == correctAnswerHash;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Question[] quiz = {
            new Question("1. What is the capital of India?\n a) Mumbai  b) Delhi  c) Chennai  d) Kolkata", 'b'),
            new Question("2. Which language runs in a web browser?\n a) Java  b) C  c) Python  d) JavaScript", 'd'),
            new Question("3. Who developed the Java language?\n a) James Gosling  b) Guido van Rossum  c) Dennis Ritchie  d) Bjarne Stroustrup", 'a'),
            new Question("4. What does OOP stand for?\n a) Object Oriented Programming  b) Object Oriented Process  c) Only Object Programming  d) None", 'a'),
            new Question("5. Which keyword is used to inherit a class in Java?\n a) this  b) super  c) extends  d) implements", 'c')
        };

        int score = 0;
        int total = quiz.length;
        System.out.println("        WELCOME TO THE QUIZ       ");
        System.out.println("Answer each question with a, b, c, or d.\n");
        for (Question q : quiz) {
            System.out.println(q.text);
            System.out.print("Your answer: ");
            char userAnswer = sc.next().trim().toLowerCase().charAt(0);
            if (q.isCorrect(userAnswer)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong!\n"); // real answer is never revealed
            }
        }
        sc.close();
        displayResult(score, total);
    }
    static void displayResult(int score, int total) {
        double percentage = ((double) score / total) * 100;
        System.out.println("***********************************");
        System.out.println("           QUIZ COMPLETED          ");
        System.out.println("***********************************");
        System.out.println("Score: " + score + " / " + total);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        String grade;
        if (percentage >= 80) grade = "A (Excellent!)";
        else if (percentage >= 60) grade = "B (Good Job!)";
        else if (percentage >= 40) grade = "C (Can Improve)";
        else grade = "D (Needs Practice)";
        System.out.println("Grade: " + grade);
    }
}