import java.io.*;


public class GettingInputFrom
    public static void  main (String[]args){

    //BufferedReader will come to the exam 6 mks
    //BufferedReader class is found in the Java.This uses a console and the JOptionPanel class is the graphic user interface.These are two ways of getting input from the user.
    //NB: Do a linux and CCNA certificate.
    //BufferedReader class is found in the java.io package and is used to get input.

    //Steps to get input
    //Add this to the top of your code:
  //  import java.io*;

    //Add this statement
    BufferedReader dataIn = new BufferedReader(new InputStreamReader(System.in));
    }

    //Steps to get input
            //1. Using BufferedReader
            //Import the class from java.io
            //Create a BufferedReader object

           // BufferedReader dataIn = new BufferedReader(new InputStreamReader(System.in));

            //a variable to store the user input 
            //String userName = "";

            //Ask the user for input
           // System.out.println("Please enter your name:" );

           // try{
                //Get the user username using dataIn
                    //userName = dataIn.readline();

           // }catch(IOException e){
                //Print an error
                   // System.out.printtln("Error Getting Input!!!");
            }

            //Print the user name with greetings
          //  System.out.println("Hello,"  username  "!");




//Using JOptionPane Class 
//Another way to get input from the user is by using the JoptionPane class which is found in the javax.swing package 
//JOptionPane makes it easy to pop up a standard dialog box that prompts user for a value or informs them of something.

// create a variable tos tore the user data 
 String myName = ""

 //Display an input dialog box for the user to input their name and save it in myName variable
 myName = JOptionPane.showInputDialog("Please enter your name");

 //Construct a greeting string message
 String message = "Hello" +myName + "!";

 //Output the username with a greeting 
 JOptionPane.showMessageDialog(null,message);

 //Next Scanner class ->  create a new file called ScannerTutorial.java

