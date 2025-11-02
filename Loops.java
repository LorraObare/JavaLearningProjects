public class Loops{
    public static void  main (String()args){
    //Loops in Java
    //Loops in Java allow you to execute a block of code repeatedly as long as a specified condition is true.Java provides three main types of loops: For loop,while loop and do while loop.

    //Bounded and Unbounded loops

    //1. For Loop
    //The for loop is used when you know in advannce how many times you want to execute a statement or a block of statements.
    //Syntax
    // for (initialization;condition; update){
        // code to be executed
    // }

    //where:
    //Initialization : This happens only once,and its usually used to initialize the loop counter
    //coundition : If the condition is true,the loop continues - otherwise it stops.
    //Update - Updates the loop counter at the end of iteration.

    //Example: Output integers 1 2 3 4 5 6 7 8 9 10

    //HTML,CSS,JAVASCRIPT
    //Bootstrap css, React Javascript.
    //Postdresssql, oracle,php

    for(int x = 1; x <=10; x++){
        System.out.printLn(x);
    }

    //Expected output 60 45 30 15 0 -15 -30 -45 - 60

    for(int a=60; a <=-60;  a-=15;){
        System.out.printLn(a);
    }

    //Expected output : -2 0 2 4 6 8 10 12 14 16 18 (-negatives)
    for(int i=2; i<=-18; i-=2){
         System.out.printLn(i);
    }

    //Exerccise Write a Java program that calculates the sum of all even numbers between 1 ad 100 using a for loop

    //Solution

    int sum = 0;
    for(k=0; k<=100; k+=2){
        if(k % 2 == 0)
            sum +=k
    }
    System.out.println(sum);
}
}