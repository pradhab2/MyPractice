package main.Quiz;

public class Main {
    public static void main(String[] args) {
        QuizService qs= new QuizService();
        qs.playQuiz();
        qs.printScore();
    }
}
