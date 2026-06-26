import java.util.Scanner;

public class Quiz {

    Question[] questions = {
        new Question(
            "Which language is used for Android Development?",
            "Java", "Python", "HTML", "C++", 1),

        new Question(
            "Who developed Java?",
            "Google", "Apple", "Sun Microsystems", "Microsoft", 3),

        new Question(
            "Which keyword creates an object?",
            "class", "new", "object", "create", 2),

        new Question(
            "Which method is the entry point of Java?",
            "run()", "execute()", "main()", "start()", 3),

        new Question(
            "Which collection allows duplicates?",
            "HashSet", "TreeSet", "ArrayList", "HashMap", 3)
    };

    public void startQuiz() {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        for (Question q : questions) {

            System.out.println("\n" + q.question);
            System.out.println("1. " + q.option1);
            System.out.println("2. " + q.option2);
            System.out.println("3. " + q.option3);
            System.out.println("4. " + q.option4);

            System.out.print("Enter your answer (1-4): ");
            int ans = sc.nextInt();

            if (ans == q.answer) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong!");
            }
        }

        System.out.println("\nQuiz Completed!");
        System.out.println("Your Score: " + score + "/" + questions.length);
    }
}