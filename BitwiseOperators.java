public class BitwiseOperators {
    public static void main(String[] args) {
      
        
        // 1. (14 is greater than 1) true. (11 is less than 14) true. true & true = true
        boolean result1 = (14 > 11) & (11 < 14 );
        
        // 2. 14 (1110) & 11 (1011) = 10 (1010)
        int result2 = 14 & 11;
        
        // 3. (14 is greater than 11) is true, (11 is greater than 14) is false. true & false = false
        boolean result3 = (5 > 1) & (1 > 5);
        
        // 4. 14 (1110) | 11 (1011) = 15 (1111)
        int result4 = 14 | 11;

        System.out.println(result1 + ", " + result2 + ", " + result3 + ", " + result4);
    
// ternary

        int x = 50;
        int y = 100;

        // 1. Produce "true"
        boolean res1 = (x < y) ? true : false;

        // 2. Produce "false"
        boolean res2 = (x > y) ? true : false;

        // 3. Produce "25"
        int res3 = (x == 50) ? 25 : 0;

        // 4. Produce "30"
        int res4 = (y == 100) ? 30 : 0;

        // Output formatting
        System.out.println(res1 + ", " + res2 + ", " + res3 + ", " + res4);



    //Assign
          int value; 

          // 1. Addition
            value = 100;
            value += 20; 
            System.out.println("Addition : " + value);
          // 2. Subtraction
            value = 100;
            value -=30;       
            System.out.println("Subtraction : " + value);
          // 3. Multiplication
            value = 12;
            value *=12;
            System.out.println("Multiplication : " + value);          
          // 4. Division
            value = 160;
            value /= 10;
            System.out.println("Division : " + value);

  // All
  
 
        int A = 20;
        int B = 20;
        int C = 4;
        int Sum = A + B; // Arithmetic (+)
        int product = B * C; // Arithmetic (*)

        // Unary (!) + Relational (<)
        System.out.println(!(C < B) ? "TRUE" : "FALSE"); 
        // Logical (||)
        System.out.println((C < B) || (A > B) ? "TRUE" : "FALSE");
        // Relational (!=)
        System.out.println(A != C ? "TRUE" : "FALSE");

        // Arithmetic value
        System.out.println(Sum);

        // Logical (&&)
        System.out.println((C < B) && (B > C) ? "TRUE" : "FALSE");

        // Relational (>)
        System.out.println(A > B ? "TRUE" : "FALSE");
        // Unary (!)
        System.out.println(!(A == 20) ? "TRUE" : "FALSE");
        // Arithmetic value
        System.out.println(product);

       
      }
}
    


