public class ControlFlowStructures{
    public static void main (String()args){
    
    //CONTROL FLOW STATEMENTS (This topic is worth 20 / 50 marks)
    //In programming,control flow statements are used to control the prder of execution or statements 
    //Based on certain conditions or loops,Java provides several control flow statements to facilitate this:

    //Decision statements:
    //Decision statements : Are used to make decisions based on conditions.They help in controlling the flow of execution depending on whether a certain condition is true or false.
    //The most common decision statements in Java are:if, if-else, if-else-if(ladder) and switch statements

    //1. If Statements
    //The if statement executes a block of code if the specified condition evaluates to true.
    //Syntax
    //if (condition) {
            //code to execute if condition is true
    //}

    //int age = 18;

    //if (age>=18){
       // System.out.println("You are eligible to vote");
    //}

    //2. If-else Statements
    //The if-else statement allows you to execute one block of code if the condition is true and another block if the condition is false.
    //Syntax
    //if (condition) {
          //code to execute if condition is true
    //}
    //else{
          //code to exeute if condition is false.
    //}

   // int age = 18;

    //if (age>=18){
       // System.out.println("You are eligible to vote");
    //}
    //else{
       // System.out.println("You are not eligible to vote.");
    //}

    //3. If-else-if Statements (Ladder)
    //It is used when you have multiple conditions to evaluate/It checks conditions one by one.and the first condition that evaluates to true will have its corresponding  block of coe executes.

    //Syntax
    //if(condition 1){
        //code to execute of conditio one is true
    //}
    // else if (condition 2){
        //code to execute if condition 1 is false and condition 2 is true
    //}
    // else if (Condition 3){
        //code to execute if condition 1 and condition 2 is false but condition 3 is true
    //}
    //  else{
        //code to execute if all conditions are false.
    // }

    //int score = 85;

    //if(score >=90){
        //System.out.println{"Grade - A"};
    //}
    //else if(score >=80){
        //System.out.println{"Grade - B"};
   // }
    //else if(score>=70){
        //System.out.println{"Grade - C"};
    //}
    //else{
        //System.out.println{"Grade - D"};
    //}

    //4. Switch Statements
    //Is an alternative to if-else-if when you are checking a single variable aganist multiple variables.It evaluates the expresiion and executes the matching case block.

    //syntax.
    // switch (expression){
    // case value1:
        //code to execute if expression == value1
        // break;
    // case value2:
        //code to execute if expression == value2
        //break;
    //More cases ...
    //default:
        //code to execute if no cases match
    // }

    int DayoftheWeek = 1;

    switch (DayoftheWeek){
        case 1:
            System,out.println("Sunday");
            break;
        case 2:
            System,out.println("Monday");
            break;
        case 3:
            System,out.println("Tuesday");
            break;
        case 4:
            System,out.println("Wednesday");
            break;
        case 5:
            System,out.println("Thurday");
            break;
        case 6:
            System,out.println("Friday");
            break;
        case 7:
            System,out.println("Saturday");
            break;
        default:
            System,out.println("Invalid Day!");
    }

    String Favcolour = "blue";
    switch(Favcolour){
        case "red":
            System.out.println("Your favourite colour is red!");
            break;
        case "green":
            System.out.println("Your favourite colour is green!");
            break;
        case "blue":
            System.out.println("Your favourite colour is blue!");
            break;
        default:
            System.out.println("We dont know your favourite colour");
    }

    //Write a java program that checks if a number is positive,negative or 0 using 0 using an if-else statement eg -5 the umber is negative.

    int Number = 5;
    if(Number < 0){
        System.out.println("This number is negative!");
    }
    else if (Number = 0){
        System.out.println("This number is 0!");
    }
    else{
        System.out.println("This number is positive!");
    }
 }
}