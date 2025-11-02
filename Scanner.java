import java.util.Scanner
public class Scanner Tutorial{

public static void main(String[] args) {
//step 1: What is scanner ?
//Scanner is a java class that helps us get input from various sources most commonly from the keyboard. It's like a tool that can read and understand what users type into your program.
//Step 2: Create a scanner object 
 
Scanner reader = new Scanner(System.in);

//Step 3:Use scanner to get input
//System.out.print("Please enter your name: ");
//String name = reader.nextLine();

//Step 4:Use the input
//System.out.println("Hello" + name + "!");

//Step 5:Close the Scanner when done 
//reader.close();

//1. Reading Strings
// nextLine()->reads the entire line
//System.out.print("Please enter your name: ");
//String fullName = reader.nextLine();

//2. Reading Integers 
// nextInt()-> reads a number 
//System.out.print("Enter your age: ");
//int age = reader.nextInt();

//3.Reading decimals 
//nextDouble()-> reads the decimal number
//System.out.print("Enter your Height in meters: ");
//double height = reader.nextDouble();

//4.Reading Single words 
//next()-> reads just one word
//System.out.print("Enter your favorite color: ");
//String color = reader.next();

//Print all the information
//System.out.println("\nYour Information");
//System.out.println("Name: " + fullName);
// System.out.println("Age: " + age);
// System.out.println("Height: " + height);
// System.out.println("Favorite colour: "+ color);

//close the scanner object
//reader.close();

//Step 4: Important Things to know 
//Different input methods:
// nextLine()- reads an entire line (until enter is pressed)
//next()- reads just one word
//nextInt()- reads just one word


//common problems- the Scanner skip
// System.out.print("Enter your name: ");
// String name = reader.next(); // This gets skipped 

// System.out.print("Enter your age too: ");
// String 


//Step 5:Error Handling 
//It's good practice to handle possible errors 

// system.out.println("Enter your age: ");
 
// try {
//     int age = reader.nextInt();
//     System.out.println("Your age is: " + age + ".");
// } catch (Exception e) {
//     System.out.println("That's not a valid age!");
//     //System.out.println(e.getMessage());
// }
//    reader.close();
  try {
      System.out.println("Enter your fullname: ");
      String fullName = reader.nextLine();

      System.out.println("Enter Your age: ");
      int age = reader.nextInt();
      reader.nextLine();

      System.out.println("Enter your city: ");
      String city = reader.nextLine();

      System.out.println("Enter your height in meters: ");
      double height = reader.nextDouble();

//Print all the information 
System.out.println("\n---User Information---");
System.out.println("Name: " + fullName);
System.out.println("Age: " + age);
System.out.println("City:" + city);
System.out.println("Height: " +height + meters");
    
  } catch (Exception e) {
   System.out.println("An error occured: " +e.getMessage());
  } finally {
   reader.close();

}

