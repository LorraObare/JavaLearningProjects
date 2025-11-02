public class Datatypes {
    public static void main (String{} args){
        //There are 8 primitive building blocks for storing and manipulating data
        //Primitive data types represent single values pof a specific kind amd have a fixed size in memory

        //1. byte -The byte data type is an 8 bit signed integer that cam store vakues from -128 to 127
        
        byte myByte = -128;
        system.out.println("My byte value is : "+ myByte);

        //2.Short - The short data type is a 16 bit signed integer that can store values from -32768 to32767

        short myShort = -32768;
        system.out.println("My short value is : "+ myShort);

        //3.Int -The int data type is a 32 bit signed integer that can store values from -2,147,483,648 to 2,147,483,647

        int myInt = 2,147,483,647;
        system.out.println("My int value is : "+ myInt);

        //4.Long - The long data type is a 64 bit signed integer that can store values from -9,223,372,036,854,775,808  to 9,223,372,036,854,775,807. Suffix is L or l

        long myLong = -9223372036854775808L;
        system.out.println("My long value is : "+ myLong);

        //5.float - The float data type is a  32 bit single-precision floating point number that can store values upto approximately 7 decimal digits.Suffix is F or f

        float myFloat = 23.7698F;
        system.out.println("My float value is : "+ myFloat);

        //6.Double - The double data type is a  64 bit larger-precision floating point number that can store values upto approximately 16 decimal digits.It is the default for decimal values in Java.Suffix is d or D

        double myDouble = 23.76498003D;
        system.out.println("My double value is : "+ myDouble);

        //7.Character - A character represents a single unicode character.A unicode character  is a 16 bit character set that replaces the 8-bit ASCII character set.To use a character literal,enclose the character in single quote delimiter.

        char myChar = 'A';
        system.out.println("My Character Value is : "+ myChar);

        //8.Boolean - A boolean data type represents two states : True and False

        boolean myBoolean = true;
        system.out.println("My Boolean Value is : "+ myBoolean);

        //Reference data type 

        //In addition to priimitive data types,Java also has reference data types which are objects that store comples data structures or instances of classes.The main referemve data types in Java are

        //1.Classes : A class is a blueprint ot template for creating objects.It defines the properties(fields) and behaviours (methods) that objects of that class will have.
        //2.Objects : An object is an instance of a class.It has its own unique set of values for the fields defined in the class and it can access and execute the methods defined in the class.
        //3.Array : An array is a data structure that can store a collectoon of values of the same data type.Arrays can be single dimentional (a list) or multi dimentional (a matric of higher dimentional structure).
        //4.Strings : The string class represents a sequence of characters.Strings are immutable in Java,meaning their value cannot be changed after they are created.
        //5.Interfaces : An interface defines a contract or a set of methods that a class must implement.It provides a way to achieve abstraction and multiple inheritance in Java.
        //Type casting : type casting is the process of converting a value from one data type to another.There are two types of type casting in Java;- 1. 

        // 2. Explicit- This type of casting  is required when you want to convert a value from a larger data type 
           double pi = 3.14159;
           int approxiamtePi = (int) pi;
           system.out.printIn("Initial value of PI:" + pi);
           system.out.printIn("The New Value of PI:" +approxiamtePi);

         // NB : It is important to note that explicit casting can lead to data loss if the value being cast is too karge or too small to fit in the target data type.

         //Vaiable declaration and initialization 
         //In Java variables are used to store data values .Before a variable can be used you must declare it with a specific data type and an identifier(name).Here is the syntax for variable declaration:

         //dataType variableName;

         //for example:
         int age;

         //After declaring a avriable you can asssign a value to it using the assignment operator(=).This process is called initialisation.
         age = 18;
         System.out.println("I am" + age + " years old");
         //You can also declare an initialise a variable in a single sentence.
         int score = 90;
         system.out.println("My score is : " +score);

         //Scope of Variables.
         //The scope of variables refers to the region of the program where the variable is accesible.In Java,tehre are three types of variable scopes:
         //Local Scope : A Variables declared within a method constructor or block (such as a loop of if statement)have local scope.They are only accesible within the block where they are definedd and cannit be accesssed outside that block.
         //2.Object (Instance) scope : Variables declared at the class level outside of any method or block are called instance variables or fields.They belomg to the instance if the classs and are accessible throughout the class 
         //3.Static(Class)Scope : Variables declared with the static keyword at the class level are called static variables or class variables.They belong to the class itself not to any instance of the class itself not to any instance of the class and are shared among all instances of the class.

        //NB : It is important to note that local variables muct be initialised before they can be used while instance and static variables are automatically initialised with default valuews (0 for numeric tyypes,false for booleans and null for object references).

        //Exercise 2.1 : Write a Java program that calclates the area of a circle given its radius.USse type casting to ensure the result is an integer

        double PI = Math.PI;
        double r = 7;
        double area = PI * radius * radius

        //Typecast the area
        int CastedArea = int(area);

        system.out.println("The area of a circle whose radius is" + r + "is" + CastedArea +"cm/u00b2");
    }
}  