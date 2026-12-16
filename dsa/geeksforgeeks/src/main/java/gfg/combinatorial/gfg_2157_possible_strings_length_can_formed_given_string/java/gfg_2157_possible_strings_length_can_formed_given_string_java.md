[← Back to topic](../../combinatorial_README.md)

# Possible Strings Length Can Formed Given String (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/possible-strings-length-can-formed-given-string/](https://www.geeksforgeeks.org/possible-strings-length-can-formed-given-string/)

---

Given a string of distinct characters, print all possible strings of any length that can be formed from given string characters. Examples:
    
    
    Input: abc  
    Output: a b c abc ab ac bc bac bca   
             cb ca ba cab cba acb  
    Input: abcd  
    Output: a b ab ba c ac ca bc cb abc acb bac  
             bca cab cba d ad da bd db abd adb bad   
             bda dab dba cd dc acd adc cad cda dac   
             dca bcd bdc cbd cdb dbc dcb abcd abdc   
             acbd acdb adbc adcb bacd badc bcad bcda   
             bdac bdca cabd cadb cbad cbda cdab cdba   
             dabc dacb dbac dbca dcab dcba   
    

****Approach 1:****

The generation of all strings include the following steps. 

1) [Generate all subsequences of given string](https://www.geeksforgeeks.org/dsa/subarraysubstring-vs-subsequence-and-programs-to-generate-them/). 

2) For every subsequence 'subs', print all permutations of 'subs'   
Below is C++ implementation. It uses [next_permutation function in C++](https://www.geeksforgeeks.org/cpp/lexicographically-next-permutation-in-cpp/). 

  
**Output**

****Time complexity: O(n * 2^n * n!)****  
****Auxiliary Space : O(2^n * n)****

****Approach 2 :****

>   * Generate all possible combinations of the given string using a bitmask.
>   * For each combination, generate all possible permutations of the characters in that combination.
>   * Print each permutation.
> 

Below is the code for the above approach:

  
**Output**

****Time complexity :**** O(n * 2^n * n!)

****Auxiliary Space :**** O(n)

---

## Java Solutions

### Approach 1 — [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach1.java`](./Solution2157_PossibleStringsLengthCanFormedGivenString_Approach1.java)

```java
import java.util.*;

public class Solution2157_PossibleStringsLengthCanFormedGivenString_Approach1 {
    static void printAll(String str) {
        /* Number of subsequences is (2**n -1)*/
        int n = str.length();
        int opsize = (int)Math.pow(2, n);

        /* Generate all subsequences of a given string.
           using counter 000..1 to 111..1*/
        for (int counter = 1; counter < opsize; counter++) {
            StringBuilder subs = new StringBuilder();
            for (int j = 0; j < n; j++) {
                /* Check if jth bit in the counter is set
                    If set then print jth element from arr[] */
                if ((counter & (1 << j)) != 0)
                    subs.append(str.charAt(j));
            }

            /* Print all permutations of current subsequence */
            char[] chars = subs.toString().toCharArray();
            Arrays.sort(chars);
            do {
                System.out.print(String.valueOf(chars) + " ");
            } while (nextPermutation(chars));
        }
    }
   // next permutation function
    static boolean nextPermutation(char[] arr) {
        int i = arr.length - 2;
        while (i >= 0 && arr[i] >= arr[i + 1])
            i--;
        if (i < 0)
            return false;
        int j = arr.length - 1;
        while (arr[j] <= arr[i])
            j--;
      // Swap function
        swap(arr, i, j);
      // Reversing
        reverse(arr, i + 1, arr.length - 1);
        return true;
    }
   // Swap function
    static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
 // Reverse function
    static void reverse(char[] arr, int i, int j) {
        while (i < j)
            swap(arr, i++, j--);
    }

    // Driver program
    public static void main(String[] args) {
        String str = "abc";
        printAll(str);
    }
}
```

### Approach 2 — [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2.java`](./Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2.java)

```java
import java.util.*;
import java.util.Arrays;

public class Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2 {

    static void printAll(String str) {
        int n = str.length();
        // Total number of possible combinations
        int combos = (1 << n);

        // Generate all possible combinations
        for (int i = 1; i < combos; i++) {
            StringBuilder curr_combination = new StringBuilder();
            // Generate current combination using bitmask
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0)
                    curr_combination.append(str.charAt(j));
            }

            // Generate all possible permutations of the current combination
            char[] curr_combination_chars = curr_combination.toString().toCharArray();
            Arrays.sort(curr_combination_chars);
            do {
                System.out.print(new String(curr_combination_chars) + " ");
            } while (nextPermutation(curr_combination_chars));
        }
    }

    // Function to generate next permutation
    static boolean nextPermutation(char[] arr) {
        int i = arr.length - 2;
        while (i >= 0 && arr[i] >= arr[i + 1])
            i--;

        if (i < 0)
            return false;

        int j = arr.length - 1;
        while (arr[j] <= arr[i])
            j--;

        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        Arrays.sort(arr, i + 1, arr.length);

        return true;
    }

    // Driver code
    public static void main(String[] args) {
        String str = "abc";
        printAll(str);
    }
}
```

### Approach 3 — [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach3.java`](./Solution2157_PossibleStringsLengthCanFormedGivenString_Approach3.java)

```java
import java.util.*;
public class Solution2157_PossibleStringsLengthCanFormedGivenString_Approach3   { 
      static   void   printAll ( string   str ) 
      { 
          /* Number of subsequences is (2**n -1)*/ 
          int   n   =   str . Length ; 
          int   opsize   =   ( int ) Math . Pow ( 2 ,   n ); 

          /* Generate all subsequences of a given string. 
            using counter 000..1 to 111..1*/ 
          for   ( int   counter   =   1 ;   counter   <   opsize ;   counter ++ )   { 
              var   subs   =   new   StringBuilder (); 
              for   ( int   j   =   0 ;   j   <   n ;   j ++ )   { 
                  /* Check if jth bit in the counter is set 
                     If set then print jth element from arr[] 
                  */ 
                  if   (( counter   &   ( 1   <<   j ))   !=   0 ) 
                      subs . Append ( str [ j ]); 
              } 

              /* Print all permutations of current subsequence 
              */ 
              char []   chars   =   subs . ToString (). ToCharArray (); 
              Array . Sort ( chars ); 
              do   { 
                  Console . Write ( new   string ( chars )   +   " " ); 
              }   while   ( nextPermutation ( chars )); 
          } 
      } 
      // next permutation function 
      static   bool   nextPermutation ( char []   arr ) 
      { 
          int   i   =   arr . Length   -   2 ; 
          while   ( i   >=   0   &&   arr [ i ]   >=   arr [ i   +   1 ]) 
              i -- ; 
          if   ( i   <   0 ) 
              return   false ; 
          int   j   =   arr . Length   -   1 ; 
          while   ( arr [ j ]   <=   arr [ i ]) 
              j -- ; 
          // Swap function 
          swap ( arr ,   i ,   j ); 
          // Reversing 
          reverse ( arr ,   i   +   1 ,   arr . Length   -   1 ); 
          return   true ; 
      } 
      // Swap function 
      static   void   swap ( char []   arr ,   int   i ,   int   j ) 
      { 
          char   temp   =   arr [ i ]; 
          arr [ i ]   =   arr [ j ]; 
          arr [ j ]   =   temp ; 
      } 
      // Reverse function 
      static   void   reverse ( char []   arr ,   int   i ,   int   j ) 
      { 
          while   ( i   <   j ) 
              swap ( arr ,   i ++ ,   j -- ); 
      } 

      // Driver program 
      public   static   void   Main ( string []   args ) 
      { 
          string   str   =   "abc" ; 
          printAll ( str ); 
      } 
 }
```

### Approach 4 — [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach4.java`](./Solution2157_PossibleStringsLengthCanFormedGivenString_Approach4.java)

```java
import java.util.*;
public class Solution2157_PossibleStringsLengthCanFormedGivenString_Approach4 
 { 
      static   void   Main ( string []   args ) 
      { 
          string   str   =   "abc" ; 
          PrintAll ( str ); 
      } 

      static   void   PrintAll ( string   str ) 
      { 
          int   n   =   str . Length ; 
          // Total number of possible combinations 
          int   combos   =   ( 1   <<   n ); 

          // Generate all possible combinations 
          for   ( int   i   =   1 ;   i   <   combos ;   i ++ ) 
          { 
              List < char >   currCombination   =   new   List < char > (); 
              // Generate current combination using bitmask 
              for   ( int   j   =   0 ;   j   <   n ;   j ++ ) 
              { 
                  if   (( i   &   ( 1   <<   j ))   !=   0 ) 
                      currCombination . Add ( str [ j ]); 
              } 

              // Generate all possible permutations of the current combination 
              currCombination . Sort (); 
              GeneratePermutations ( currCombination ,   0 ); 
          } 
      } 

      static   void   GeneratePermutations ( List < char >   combination ,   int   startIndex ) 
      { 
          if   ( startIndex   ==   combination . Count ) 
          { 
              Console . Write ( new   string ( combination . ToArray ())   +   " " ); 
              return ; 
          } 

          for   ( int   i   =   startIndex ;   i   <   combination . Count ;   i ++ ) 
          { 
              Swap ( combination ,   startIndex ,   i ); 
              GeneratePermutations ( combination ,   startIndex   +   1 ); 
              Swap ( combination ,   startIndex ,   i );   // Backtrack 
          } 
      } 

      static   void   Swap ( List < char >   list ,   int   i ,   int   j ) 
      { 
          char   temp   =   list [ i ]; 
          list [ i ]   =   list [ j ]; 
          list [ j ]   =   temp ; 
      } 
 }
```

## Tests

- [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach1Test.java`](../../../../../../test/java/gfg/combinatorial/gfg_2157_possible_strings_length_can_formed_given_string/java/Solution2157_PossibleStringsLengthCanFormedGivenString_Approach1Test.java)
- [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2Test.java`](../../../../../../test/java/gfg/combinatorial/gfg_2157_possible_strings_length_can_formed_given_string/java/Solution2157_PossibleStringsLengthCanFormedGivenString_Approach2Test.java)
- [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach3Test.java`](../../../../../../test/java/gfg/combinatorial/gfg_2157_possible_strings_length_can_formed_given_string/java/Solution2157_PossibleStringsLengthCanFormedGivenString_Approach3Test.java)
- [`Solution2157_PossibleStringsLengthCanFormedGivenString_Approach4Test.java`](../../../../../../test/java/gfg/combinatorial/gfg_2157_possible_strings_length_can_formed_given_string/java/Solution2157_PossibleStringsLengthCanFormedGivenString_Approach4Test.java)
