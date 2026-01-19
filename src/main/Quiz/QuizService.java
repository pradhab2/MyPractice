package main.Quiz;

import java.util.Scanner;

public class QuizService {
    Question[] questions = new Question[5];
    String answerSelection[]= new String[5];

    public QuizService() {
        questions[0] = new Question(1, "Size of int in bytes", "1", "2", "4", "8", "4");
        questions[1] = new Question(2, "Size of float in bytes", "1", "2", "4", "8", "4");
        questions[2] = new Question(3, "Size of long in bytes", "1", "2", "4", "8", "8");
        questions[3] = new Question(4, "Size of char in bytes", "1", "2", "4", "8", "1");
        questions[4] = new Question(5, "Size of short in bytes", "1", "2", "4", "8", "2");
    }
    public void playQuiz(){
        int i = 0;
        for (Question q:questions){
            System.out.println("Question no. :"+q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            Scanner sc = new Scanner(System.in);
            answerSelection[i]=sc.nextLine();
            i++;


        }
        System.out.println("You have Answered");
        for (String s: answerSelection) {
           System.out.println(s);
        }
    }

    public void printScore(){
        int score=0;
        for (int i=0; i< questions.length;i++){
            Question q=questions[i];
            String actualAnswer=q.getAnswer();
            String userAnswer=answerSelection[i];
            if (actualAnswer.equals(userAnswer)){
                score++;
            }

        }
        System.out.println("Your score is: " +score);
    }
}
