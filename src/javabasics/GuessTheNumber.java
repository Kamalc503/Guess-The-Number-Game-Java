package javabasics;

import java.util.Scanner;

public class GuessTheNumber {
    public static void main(String[] args) {
        System.out.println("Welcome to Java Basics This is the Guess The Number Game.");
        System.out.println("Guess any number from 1 to 100 until you win");
        Scanner sc=new Scanner(System.in);
        int correctNumber= (int) (Math.random() * 100);
        int number=sc.nextInt();
        while(number>0){
            if(number==correctNumber){
                System.out.println("Congratulations! You win!");
                break;
            }
            else if(number<correctNumber){
                System.out.println("Sorry, you entered a less number! try again");
            }
            else {
                System.out.println("Sorry, you entered a large number! try again");
            }
            number=sc.nextInt();
        }
        System.out.println("!!!!!!   The End   !!!!!!");
    }
}