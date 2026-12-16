<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2193 — Minimum Number of Moves to Make Palindrome

### *Trees & Tries · Two Pointers, String, Greedy, Binary Indexed Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2193** | 🔴 Hard | Two Pointers, String, Greedy, Binary Indexed Tree | [`Solution2193_MinimumNumberOfMovesToMakePalindrome.java`](./Solution2193_MinimumNumberOfMovesToMakePalindrome.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-moves-to-make-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting only of lowercase English letters.

In one **move** , you can select any two **adjacent** characters of `s` and swap them.

Return _the**minimum number of moves** needed to make_ `s` _a palindrome_.

**Note** that the input will be generated such that `s` can always be converted to a palindrome.

**Example 1:**
    
    
    **Input:** s = "aabb"
    **Output:** 2
    **Explanation:**
    We can obtain two palindromes from s, "abba" and "baab". 
    - We can obtain "abba" from s in 2 moves: "a _**ab**_ b" -> "ab _**ab**_ " -> "abba".
    - We can obtain "baab" from s in 2 moves: "a _**ab**_ b" -> "_**ab**_ ab" -> "baab".
    Thus, the minimum number of moves needed to make s a palindrome is 2.
    

**Example 2:**
    
    
    **Input:** s = "letelt"
    **Output:** 2
    **Explanation:**
    One of the palindromes we can obtain from s in 2 moves is "lettel".
    One of the ways we can obtain it is "lete _**lt**_ " -> "let _**et**_ l" -> "lettel".
    Other palindromes such as "tleelt" can also be obtained in 2 moves.
    It can be shown that it is not possible to obtain a palindrome in less than 2 moves.
    

**Constraints:**

  * `1 <= s.length <= 2000`
  * `s` consists only of lowercase English letters.
  * `s` can be converted to a palindrome using a finite number of moves.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2193_MinimumNumberOfMovesToMakePalindrome.java`](./Solution2193_MinimumNumberOfMovesToMakePalindrome.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

\t
**\tComplexity**

\tTime: O(n^2), Space: O(n)
\t
**\tApproach**

\tIntially, steps = 0.
\t* \tWe will use 2 index pointers initially - "l" as Left and "r" as right.
\t* \t\'l\' will move to right and \'r\' will move to left in each iteration. ( l -->    <-- r )
\t* \tEach time, we want to check whether characters at "l" & "r" are equal.
\t\t* \tIf yes, then we dont need to do anything as both characters on left & right boundry already are palindrome. Hence, we do l++ & r--.
\t\t* \tElse, we assign a index pointer "k" at same index as "r". It\'s purpose is to find kth index of character matching with (equal to)
\t\t\tcharacter at lth index. So,  keep moving this pointer towards left until we find the character.  We did this in code using
\t\t    method findKthIndexMatchingwithLthIndex().
\t\t\t* \tIf character not found, k index will reach at index of l.  (k==l).
\t\t\t* \tElse, if found, now we want to bring this character to the index of "r". Hence keep swapping while(k < r).
\t* \tRepeat above steps. \t

**\t\tExample & Dry-run**

        "a   l   e   t   e   l   t"
         l                       r                  // strArr[l] != strArr[r].  initiate index k = r
                                 k                  // loop through k using method findKthIndexMatchingwithLthIndex(), until strArr[l] == strArr[k]

         "a   l   e   t   e   l   t"
          l                       r
          k                                         // k reached to index l but did not find any index of k which is equal to strArr[l]
                                                    // So, now swap strArr[l] & strArr[l+1]   => now steps = 1

         "l   a   e   t   e   l   t"
          l                       r                 // strArr[l] != strArr[r].  initiate index k = r
                                  k                 // loop through k using method findKthIndexMatchingwithLthIndex(), until strArr[l] == strArr[k]

         "l   a   e   t   e   l   t"
          l                       r
                              k                     // reached k, where strArr[l] == strArr[k]
                                                    // Here k != l, so using while loop, keep swapping element at k and k+1, until k < r.
\t\t\t\t\t\t\t\t\t\t\t\t\t// Here "steps" will be updated to 2 i.e steps now = 2

          "l   a   e   t   e   t   l"
           l                       r
                                   k                // now do l++ and r--

          "l   a   e   t   e   t   l"
               l               r
                               k

    Similarly, keep following above steps or below code, below will be rest of the dry run.

           "l   a   e   t   e   t   l"              // strArr[l] != strArr[r]
                l               r
                                k

           "l   a   e   t   e   t   l"
                l               r
                k                                   // k reached to index l but did not find any index of k which is equal to str[l]
                                                    // So, now swap strArr[l] & strArr[l+1]  => now steps = 3

           "l   e   a   t   e   t   l"              // strArr[l] != strArr[r]
                l               r
                                k

           "l   e   a   t   e   t   l"
                l               r
                            k                       // reached k, where strArr[l] == strArr[k]
                                                    // Here k != l, so using while loop, keep swapping element at k and k+1, until k < r.
\t\t\t\t\t\t\t\t\t\t\t\t\tHere "steps" will be updated to 4 i.e steps now = 4

           "l   e   a   t   t   e   l"
                l               r
                                k

           "l   e   a   t   t   e   l"
                    l       r
                            k

           "l   e   a   t   t   e   l"
                    l       r
                    k                               // k reached to index l but did not find any index of k which is equal to str[l]
                                                    // So, now swap strArr[l] & strArr[l+1]   => now steps = 5

           "l   e   t   a   t   e   l"              //  We have got palindrome by now
                    l       r
                            k
\t\t\t\t\t\t\t
\t\t
\t\t
**JAVA code**

\tclass Solution {

\t\tpublic int minMovesToMakePalindrome(String s) {
\t\t\tint len = s.length();
\t\t\tchar[] strArr = s.toCharArray();
\t\t\tint steps = 0;
\t\t\tint l = 0, r = len-1;                                           // use two pointers l for left and r for right.

\t\t\twhile(l < r){
\t\t\t\tif(strArr[l] == strArr[r]){                                 // Both characters are equal. so keep going futher.
\t\t\t\t\tl++; r--;
\t\t\t\t}else{                                                      // Both characters are not equal.
\t\t\t\t\tint k = r;
\t\t\t\t\tk = findKthIndexMatchingwithLthIndex(strArr, l, k);     // loop through k, until char at index k = char at index l

\t\t\t\t\tif(k == l){                                             // we did not find any char at k = char at index l
\t\t\t\t\t\tswap(strArr, l);
\t\t\t\t\t\tsteps++;
\t\t\t\t\t}else{
\t\t\t\t\t\twhile(k < r){
\t\t\t\t\t\t\tswap(strArr, k);
\t\t\t\t\t\t\tsteps++;
\t\t\t\t\t\t\tk++;
\t\t\t\t\t\t}
\t\t\t\t\t\tl++; r--;
\t\t\t\t\t}
\t\t\t\t}// end of else

\t\t\t}   // end of while
\t\t\tSystem.out.println("palindrome: "+String.valueOf(strArr));
\t\t\treturn steps;

\t\t}

\t\tpublic int findKthIndexMatchingwithLthIndex(char[] strArr, int l, int k){
\t\t\twhile(k > l){
\t\t\t\tif(strArr[k] == strArr[l]){  return k;  }
\t\t\t\tk--;
\t\t\t}
\t\t\treturn k;
\t\t}

\t\tpublic void swap(char[] strArr, int l){
\t\t\tif(l+1 < strArr.length){
\t\t\t\tchar tempCh = strArr[l];
\t\t\t\tstrArr[l] = strArr[l+1];
\t\t\t\tstrArr[l+1] = tempCh;
\t\t\t}
\t\t}
\t}
//
//
//
//
\t
**\tC++ Code**

\t
\tclass Solution {
\tpublic:
\t\tint minMovesToMakePalindrome(string s) {
\t\t\tint len = s.length();
\t\t\tstring strArr = s;
\t\t\tint steps = 0;
\t\t\tint l = 0, r = len-1;                                           // use two pointers l for left and r for right.

\t\t\twhile(l < r){
\t\t\t\tif(strArr[l] == strArr[r]){                                 // Both characters are equal. so keep going futher.
\t\t\t\t\tl++; r--;
\t\t\t\t}else{                                                      // Both characters are not equal.
\t\t\t\t\tint k = r;
\t\t\t\t\tk = findKthIndexMatchingwithLthIndex(strArr, l, k);     // loop through k, until char at index k = char at index l

\t\t\t\t\tif(k == l){                                             // we did not find any char at k = char at index l
\t\t\t\t\t\tswap(strArr[l], strArr[l+1]);
\t\t\t\t\t\tsteps++;
\t\t\t\t\t}else{
\t\t\t\t\t\twhile(k < r){
\t\t\t\t\t\t\tswap(strArr[k], strArr[k+1]);
\t\t\t\t\t\t\tsteps++;
\t\t\t\t\t\t\tk++;
\t\t\t\t\t\t}
\t\t\t\t\t\tl++; r--;
\t\t\t\t\t}
\t\t\t\t}   // end of else

\t\t\t}   // end of while
\t\t\treturn steps;
\t\t}

\t\tint findKthIndexMatchingwithLthIndex(string strArr, int l, int k){
\t\t\twhile(k > l){
\t\t\t\tif(strArr[k] == strArr[l]){  return k;  }
\t\t\t\tk--;
\t\t\t}
\t\t\treturn k;
\t\t}
\t};

Any suggestions, question, or more optimized solution is welcomed.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-moves-to-make-palindrome/solutions/1823173/)_

```java
import java.util.*;

public class Solution2193_MinimumNumberOfMovesToMakePalindrome {
    public int minMovesToMakePalindrome(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2193_MinimumNumberOfMovesToMakePalindromeTest.java`](../../../../../../test/java/leetcode/trees/lc_2193_minimum_number_of_moves_to_make_palindrome/java/Solution2193_MinimumNumberOfMovesToMakePalindromeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
