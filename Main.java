import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random(); // to generate random numbers

        //Q1
        String name1;
        String role;
        System.out.println("please enter your name: ");
        name1 = input.nextLine();
        System.out.println("Hello " + name1 + " please enter your role: ");
        role = input.nextLine();

        if (role.equalsIgnoreCase("admin")){
            System.out.println("Welcome Admin");
        } else if (role.equalsIgnoreCase("superuser")){
            System.out.println("welcome superuser");
        } else {
            System.out.println("welcome user");
        }

        //Q2
        int n1, n2, n3;
        System.out.println("please enter the first number");
        n1 = input.nextInt();
        System.out.println("please enter the second number");
        n2 = input.nextInt();
        System.out.println("please enter the third number");
        n3 = input.nextInt();

        if (n1 > n2 && n1 > n3){
            System.out.println("the " + n1 +" number is the biggest");
        } else if (n2 > n1 && n2 > n3){
            System.out.println("the " + n2 +" number is the biggest");
        } else {
            System.out.println("the " + n3 +" number is the biggest");
        }

        //Q3
        int randomWeekDay = random.nextInt(1,8);

        switch (randomWeekDay){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("not a day");
        }


        //Q4
        int score;
        System.out.println("please enter your score: ");
        score = input.nextInt();
        if (score >= 90 && score <= 100) {
            System.out.println("Letter grade: A");
        } else if (score >= 80 && score < 90) {
            System.out.println("Letter grade: B");
        } else if (score >= 70 && score < 80) {
            System.out.println("Letter grade: C");
        } else if (score >= 60 && score < 70) {
            System.out.println("Letter grade: D");
        } else if (score >= 0 && score < 60) {
            System.out.println("Letter grade: F");
        }else {
            System.out.println("Enter your score from 100");
        }

        //Q5
        int age;
        System.out.println("enter your age: ");
        age = input.nextInt();

        if (age < 13 ){
            System.out.println("you are a child");
        } else if (age <= 19){
            System.out.println("you are a teenager");
        } else if (age > 20){
            System.out.println("you are an adult");
        } else {
            System.out.println("invalid age");
        }

        System.out.println("End of the Exercise");
    }
}