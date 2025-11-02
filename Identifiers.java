public class Identifiers {
//Java Identifiers 

public static void main ( String [] args) {
// Identifiers Rules
//1. Java identifiers are case sensitive
// the identifier Hello is not the same as hello , age is not equal to Age and also not equal to AGE
String Hello = "Hello";
String hello = "Everyone";
System.out. println(hello);

//2. Identifiers must begin with either a letter or an underscore, or a dollar sign. Letter mays be lower or uppercase letters. The subsequent characters may use numbers, 0-9
String _name, $age, discount;

//3. Identifiers cannot use Java keywords like class, public, void
//Naming conventions
//Pascal -> PartTimeStudents
//Camel Case-> getPartTimeStudent
//Snake Case->

//Java Literals
// are tokens that do not change- they are constant- contain fixed values
//Integer literals (Whole numbers)
/**Integer literals come in different formats
 * 1. Decimal; Base 10 e.g 10
 * 2. Hexadecimal: base 16, preceeded by 0X or 0x e.g 0xC
 * 3. Octal :base 8, any number preceeded by 0 e.g 014
 */
   
   int myDecimal = 10; //Decimal
   int myHexDecimal = 0xC;
   int myOctal =14; //Octal 
   // revise for the the above example(could be set for exams)

   //Floating- point Literals
   //Represent decimals with fractional parts e.g 3.1415
   // can be represented in standard or scientific notation e.g 583.45 
   (standard), 5.8345e2 (scientific)

   //Boolean Literals 
   //have only two values -> true or false
   //boolean isWindy = false;

   // Character Literals
   //To use a character literal, enclose the character in single quote delimiter
   char mySymbolCharacter ='&'; //ampersand, ()- Parentheses {}- curly braces []- Square bracket

   // String Literals
   // represent multiple characters and are enclosed by double quotes.
   // String myStringLiteral ="Java is cool"
}

}
