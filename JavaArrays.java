import java.util.Arrays;


public class JavaArrays {
    //Arrays in Java 
    public static void main ( String [] args){
        //Arrays
        //

        int[] myNumbers = {10,20,30,40,50};

    //TWO DIMENSIONAL ARRAY
    //initialize with size
    int[][] twoDArray = new int[3][4];// 3 rows, 4 columns 

    //Initilize with values
    int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9},

        };

        //ARRAY MANIPULATION
        //1. Accessing Elements in an array
        //You can access individual elements of an array using their index:
        //Syntax
        //arrayName[index];
        //arrayName[row][column];

        //access the elements in myNumbers array



        //2.Modifying Elements

        int firstElement = myNumbers[0];
        System.out.println("The first element before modification is: " + firstElement);

        myNumbers[0] = 100;
        firstElement = myNumbers[0];
        System.out.println("The first element after modification is: " + firstElement);
        
        int matrixElement = matrixElement [2,0] ;
        System.out.println("The matrix element before modification is: " + matrixElement);

        matrixElement[2,0] = 75;
        System.out.println("The matrix element after modification is: " +matrixElement);

        //3.Getting the length
        //You can find the number of elements in an array using the length property:
        System.out.println("The Length of myNumbers array is: " + myNumbers.length);      
        
        //4.Iterating over arrays
        //You can use loops to iterate over the elements of an array:
        for (int i =0; i < myNumbers.length; i++){
            System.out.println("myNumbers[i] + " ");
        }
        System.out.println();

        //5. Sorting Arrays
        //The arrays class in Java provides a sort () method to sort the elements of an array in ascending order:
        int[] unsortedNumbers = {5, 2, 8, 1, 9};
        Arrays.sort(unsortedNumbers);

        for (int i = 0; i < unsortedNumbers.length; i++ ) {
        System.out.println(unsortedNumbers[i] + "");

        }

        // 6.Searching Arrays
        //The arrays class also provides a binarySearch()method to search for a specific element in asorted array:
        
        int[] sortedNumbers ={1, 3, 5, 7, 9};
        int idx = Arrays.binarySearch(sortedNumbers, 9);
        System.out.println("The index of 9 is: " +idx);

        // 7.Copying Arrays
        //You can create a copy of an array using the Arrays.copyOf() or Arrays.copyOfRange() methods:
        int[] originalArray = {10, 20, 30, 40, 50};
        int[] copy= Arrays.copyOf(originalArray, originalArray.length);
        int[] subset = Arrays.copyOfRange
        (originalArray,);


        //8.Filling Arrays: The Arrays.fill() method can be used to fill an array with a specific value:
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 20);


        //9.Comparing Arrays: The Arrays.equals() method can be used to check if two arrays are equal (i.e, Have the same elements in the same order);

        int[] array1 ={1, 2, 3};
        int[] array2 ={1, 2, 3};
        int[] array3 ={3, 2, 1};

        boolean areEqual1= Arrays.equals(array1, array2); //Returns true
        boolean areEqual2 = Arrays.equals(array1,array3); //Returns false

        System.out.println(areEqual1);
         System.out.println(areEqual2);



    }
}