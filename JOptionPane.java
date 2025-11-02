public class JOptionPane {
    //Using JOptionPane Class 
//Another way to get input from the user is by using the JoptionPabe class which is found in the javax.swing package 
//JOptionPane makes it easy to pop up a standard dialog box that prompts user for a value or informs them of something.

// create a variable tos tore the user data 
 String myName = ""

 //Display an input dialog box for the user to input their name and save it in myNmae variable
 myName = JOptionPane.showInputDialog("Please enter your name");

 //Construct a greeting string message
 String message = "Hello" +myName + "!";

 //Output the username with a greeting 
 JOptionPane.showMessageDialogue(null,message);


    
}
