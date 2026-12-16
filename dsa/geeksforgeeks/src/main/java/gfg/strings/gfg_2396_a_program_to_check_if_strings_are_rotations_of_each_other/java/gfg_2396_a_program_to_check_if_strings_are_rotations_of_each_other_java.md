[← Back to topic](../../strings_README.md)

# A Program To Check If Strings Are Rotations Of Each Other (Java)

**Difficulty:** Easy | **Source:** [https://www.geeksforgeeks.org/a-program-to-check-if-strings-are-rotations-of-each-other/](https://www.geeksforgeeks.org/a-program-to-check-if-strings-are-rotations-of-each-other/)

---

Given two strings ****s1**** and ****s2**** of equal length, determine whether s2 is a rotation of s1.  
A string is said to be a rotation of another if it can be obtained by shifting some leading characters of the original string to its end without changing the order of characters.

****Examples:****

> ****Input:**** s1 = "abcd", s2 = "cdab"  
> ****Output:**** true  
> ****Explanation:**** After 2 right rotations, s1 will become equal to s2.
> 
> ****Input:**** s1 = "aab", s2 = "aba"  
> ****Output:**** true  
> ****Explanation:**** After 1 left rotation, s1 will become equal to s2.
> 
> ****Input:**** s1 = "abcd", s2 = "acbd"  
> ****Output:**** false  
> ****Explanation:**** Strings are not rotations of each other.

[Try It Yourself![redirect icon](./images/gfg_2396_a_program_to_check_if_strings_are_rotations_of_each_other_diagram_1.svg)](https://www.geeksforgeeks.org/problems/check-if-strings-are-rotations-of-each-other-or-not-1587115620/1)

Table of Content

  * [Naive Approach] Generate All Rotations - O(n^2) Time and O(1) Space 
  * [Expected Approach] KMP Algorithm - O(n) Time and O(n) Space

### [Naive Approach] Generate All Rotations - O(n^2) Time and O(1) Space 

> The idea is to generate all possible rotations of the first string and check if any of these rotations match the second string. 
> 
> If any rotation matches, the two strings are rotations of each other, otherwise they are not.

  
**Output**

### [Expected Approach] KMP Algorithm - O(n) Time and O(n) Space

> When a string is concatenated with itself, all possible rotations of the string will naturally appear as substrings within this concatenated string. 
> 
> To find if another string is a rotation of the first, we use [KMP Algorithm](https://www.geeksforgeeks.org/dsa/kmp-algorithm-for-pattern-searching/) to check if the second string exists as a substring in the concatenated form of the first string. 

  
**Output**

---

## Java Solutions

### Approach 1 — [`Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach1.java`](./Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach1.java)

```java
import java.util.*;
public class Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach1 {
        static boolean areRotations(String s1, String s2) {
        int n = s1.length();

        // generate and check all possible rotations of s1
        for (int i = 0; i < n; ++i) {
            
            // if current rotation is equal to s2 return true
            if (s1.equals(s2)) {
                return true;
            }

            // Right rotate s1
            char last = s1.charAt(s1.length() - 1);
            s1 = last + s1.substring(0, s1.length() - 1);
        }
        return false;
    }

    public static void main(String[] args) {
        String s1 = "aab";
        String s2 = "aba";

        System.out.println(areRotations(s1, s2));
    }
}
```

### Approach 2 — [`Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach2.java`](./Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach2.java)

```java
import java.util.*;
import java.util.Arrays;

public class Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach2 {
    
    static int[] computeLPSArray(String pat) {
        int n = pat.length();
        int[] lps = new int[n];
      
        // length of the previous longest prefix suffix
        int len = 0;

        // lps[0] is always 0
        lps[0] = 0;

        // loop calculates lps[i] for i = 1 to n-1
        int i = 1;
        while (i < n) {
          
            // if the characters match, increment len 
            // and extend the matching prefix
            if (pat.charAt(i) == pat.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            }
          
            // if there is a mismatch
            else {
              
                // if len is not zero, update len to
                // last known prefix length
                if (len != 0) {
                    len = lps[len - 1];
                }
              
                // no prefix matches, set lps[i] = 0
                // and move to the next character
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    // function to check if s1 and s2 are rotations of each other
    static boolean areRotations(String s1, String s2) {
        String txt = s1 + s1;
        String pat = s2;
        
        // search the pattern string s2 in the concatenation string 
        int n = txt.length();
        int m = pat.length();

        // create lps[] that will hold the longest prefix suffix
        // values for pattern
        int[] lps = computeLPSArray(pat);
      
        int i = 0; 
        int j = 0;
        while (i < n) {
            if (pat.charAt(j) == txt.charAt(i)) {
                j++;
                i++;
            }

            if (j == m) {
                return true;
            }

            // mismatch after j matches
            else if (i < n && pat.charAt(j) != txt.charAt(i)) {

                // do not match lps[0..lps[j-1]] characters,
                // they will match anyway
                if (j != 0)
                    j = lps[j - 1];
                else
                    i = i + 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String s1 = "aab"; 
        String s2 = "aba";
        System.out.println(areRotations(s1, s2) ? "true" : "false");
    }
}
```

### Approach 3 — [`Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach3.java`](./Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach3.java)

```java
import java.util.*;
public class Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach3   { 

      static   bool   areRotations ( string   s1 ,   string   s2 )   { 
          int   n   =   s1 . Length ; 

          // generate and check all possible rotations of s1 
          for   ( int   i   =   0 ;   i   <   n ;   ++ i )   { 
              
              // if current rotation is equal to s2 return true 
              if   ( s1   ==   s2 )   { 
                  return   true ; 
              } 

              // Right rotate s1 
              char   last   =   s1 [ s1 . Length   -   1 ]; 
              s1   =   last   +   s1 . Substring ( 0 ,   s1 . Length   -   1 ); 
          } 
          return   false ; 
      } 

      static   void   Main ()   { 
          string   s1   =   "aab" ; 
          string   s2   =   "aba" ; 

          Console . WriteLine ( areRotations ( s1 ,   s2 )   ?   "true"   :   "false" ); 
      } 
 }
```

### Approach 4 — [`Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach4.java`](./Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach4.java)

```java
import java.util.*;
public class Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach4   { 
      static   int []   computeLPSArray ( string   pat )   { 
          int   n   =   pat . Length ; 
          int []   lps   =   new   int [ n ]; 
    
          // Length of the previous longest prefix suffix 
          int   len   =   0 ; 

          // lps[0] is always 0 
          lps [ 0 ]   =   0 ; 

          // loop calculates lps[i] for i = 1 to n-1 
          int   i   =   1 ; 
          while   ( i   <   n )   { 
            
              // if the characters match, increment len  
              // and extend the matching prefix 
              if   ( pat [ i ]   ==   pat [ len ])   { 
                  len ++ ; 
                  lps [ i ]   =   len ; 
                  i ++ ; 
              } 
              
              // if there is a mismatch 
              else   { 
                  
                  // if len is not zero, update len to 
                  // last known prefix length 
                  if   ( len   !=   0 )   { 
                      len   =   lps [ len   -   1 ]; 
                  } 
                  
                  // No prefix matches, set lps[i] = 0 
                  // and move to the next character 
                  else   { 
                      lps [ i ]   =   0 ; 
                      i ++ ; 
                  } 
              } 
          } 
          return   lps ; 
      } 

      // function to check if s1 and s2 are rotations of each other 
      static   bool   areRotations ( string   s1 ,   string   s2 )   { 
          string   txt   =   s1   +   s1 ; 
          string   pat   =   s2 ; 
          
          // search the pattern string s2 in the concatenation string  
          int   n   =   txt . Length ; 
          int   m   =   pat . Length ; 

          // create lps[] that will hold the longest prefix suffix 
          // values for pattern 
          int []   lps   =   computeLPSArray ( pat ); 
    
          int   i   =   0 ;   
          int   j   =   0 ; 
          while   ( i   <   n )   { 
              if   ( pat [ j ]   ==   txt [ i ])   { 
                  j ++ ; 
                  i ++ ; 
              } 

              if   ( j   ==   m )    { 
                  return   true ; 
              } 

              // mismatch after j matches 
              else   if   ( i   <   n   &&   pat [ j ]   !=   txt [ i ])   { 
                
                  // do not match lps[0..lps[j-1]] characters, 
                  // they will match anyway 
                  if   ( j   !=   0 ) 
                      j   =   lps [ j   -   1 ]; 
                  else 
                      i ++ ; 
              } 
          } 
          return   false ; 
      } 

      static   void   Main ()   { 
          string   s1   =   "aab" ;   
          string   s2   =   "aba" ; 
          Console . WriteLine ( areRotations ( s1 ,   s2 )   ?   "true"   :   "false" ); 
      } 
 }
```

## Tests

- [`Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach1Test.java`](../../../../../../test/java/gfg/strings/gfg_2396_a_program_to_check_if_strings_are_rotations_of_each_other/java/Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach1Test.java)
- [`Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach2Test.java`](../../../../../../test/java/gfg/strings/gfg_2396_a_program_to_check_if_strings_are_rotations_of_each_other/java/Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach2Test.java)
- [`Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach3Test.java`](../../../../../../test/java/gfg/strings/gfg_2396_a_program_to_check_if_strings_are_rotations_of_each_other/java/Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach3Test.java)
- [`Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach4Test.java`](../../../../../../test/java/gfg/strings/gfg_2396_a_program_to_check_if_strings_are_rotations_of_each_other/java/Solution2396_AProgramToCheckIfStringsAreRotationsOfEachOther_Approach4Test.java)
