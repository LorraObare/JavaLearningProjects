public class OperatorsandExpresssions{
    public static void main (String{} args) {
        //Operators and Expressions

        //A.Arithmetic Operators
        //Java provides several arithmetic operators to perform mathematical operations on numerical values.
        //These operators are:
        int x = 20;
        int y = 6;
        //1. Addition (+) : adds two values
        int sum = x + y;
        System.out.println("The sum is : " + sum);
        //2. Subtraction (-): Subrtacts the second value from the first value
        int difference = x - y;
        System.out.println("The difference is : " + difference );
        //3.Multiplication (*): Multiples two values
        int product = x * y;
        System.out.println("The product is : " + product );
        //4.Division (/): Divides the first value bythe second value.
        double quotient = (double) x / (double) y;
        System.out.println("The quotient is : " + quotient);
        //5.Modulus (%):Returs the remainder after dividing the first value by the second value
        int modulo = x % y;
        System.out.println("The modulo is : " + modulo);

        //B.Relational Operators
        //Lets consider the values of x and y are 20 and 6 respectively
        System.out.printIn(x);
        System.out.printIn(y);
        //Relational operators are used to compare two va values and return a boolean result(true or false)
        //The ralational operators in Java are:
        //1.Equal to (==): Checks if two vales are equal
        boolean isEqual = (x == y);
        System.out.println("Is 20 equal to 6 ? : " + isEqual);
        //2.Not Equal to (!=):Checks if two values are not equal
        boolean Notequalto =(x != y);
        System.out.println("Is 20 not equal to 6? : " + Notequalto);
        //3.Greater than(>):Checks if the first value is greater than the second value
        boolean greaterThan = (x > y);
        System.out.println("Is 20 greater than 6 : " + greaterThan );
        //4.Less than(<):Checks if the first value is less than the second value.
        boolean lessThan = (x < y);
        System.out.println("Is 20 less than 6 : " + lessThan);
        //5.Greater than or equal to(>=):Checks if the first value is greater or equal to the second.
        boolean greaterThanorequalTo = (x >= y);
        System.out.println("Is 20 greater than or equal to 6 : " + greaterThanorequalTo);
        //6.Less than or equal to (<=):Checks if teh first value is less than or equal to the second value.
        boolean lessThanorequalTo = (x <= y);
        System.out.println("Is 20 less than or equal to 6 : " + lessThanorequalTo);

        //C.Logical Operators
        //Logical operators are used to combine or negate boolean expressions
        //The Logical operators in Java are 
        boolean a = true;
        boolean b = false;
        //The logical operators in Java are:
        //1.Logical AND(&&):Returns true if both operands are true,otherwise false.
        boolean andResult = (a && b); //retuns false
        System.out.println ("True and false is? " +andResult);
        //2.Logical OR(||): Returns true if at least one operand is true,otherwise false.
         boolean orResult = (a || b); //retuns true
        System.out.println ("True and false is? " +orResult);
        //3.Logical NOT(!):Negates the boolean value of the operand returns true if the operand is false 
        //and false if the operand is true.
        boolean notResult = (!a); //retuns false 
        System.out.println ("Not true is" +notResult);
        //Logical Operators Applications:
        //1.Authentication System.
        //2.User imput data.
         String userName = "Leila";
        String passWord = "p@$$word";
        //3.User data in the database.
        String userNameDB = "Leila";
        String passWordDB = "p@$$word";
        //4.Login the user if their credentials are valid.
        If((userName == userNameDB)&&(password == passwordDB)) {
            //login the user
             System.out.println ("User Logged in Successfully!");
        }else{
            //Raise an error
            System.out.println ("Invalid User or Password!");
        }

        //D.Assignment Operands.
        //Assignment operands are used to assign values to variables.The basic assignment operator in Java is the equal sign (=).
        //Additionally,Java provides compound assignment operators that combine an arithmetic or bitwise operation with an assignment.
        //Lets consider 10 
        //1.Simple Assignment (=):Assigns the value of the right operand to the left operand and asigns the result to the left operand.
        int z = 5;
        //2.Addition Assignment (+=):Adds the value of the right operand to the left operand and assigns the result to the left operand.
        z += 5; // z = z + 5
        System.out.println ("z"); // returns 15
        //3.Subtraction Assignment (-=):Subtracts the value of the right operand from the left operandand ssigns the result to the left operand.
        z -= 3; // z = z - 3
        System.out.println ("z"); // returns 12
        //4.Multiplication Assignment (*=):Multiplies the left operand by the right operanf and assigns the resuilt to the left operand.
        z *= 2; // z = z * 2
        System.out.println ("z"); // returns 24
        //5.Division Assignment(/=):Divides the left operand by the right operand and assigns the result to the left operand.
        z /= 4; // z = z / 4
        System.out.println ("z"); // returns 6
        //6.Modular Assignment (%=):Calculates the modulus of the left operand divided by the right operand and assigns the result to the left operand.
        z %= 3; // z = z % 3
        System.out.println ("z"); // returns 0

        //Exercise : Write a Java Program that checks if a given number is even or odd using the modulus operator
        //  Ternary Operator  espression1?
        // Syntax
        // Expresssion 1 ? expression2 : expression3;
        //Where : expression is a boolean expression been evaluated.Expression2 will be returned if expression1 equates to true and expression3 will be returned if expression1 equates to false.

        String result = (number % 2 == 0) ? "The number is even" : "The number is odd";
        System.out.println(result);

        //next -> Conditional Structures.
}
}