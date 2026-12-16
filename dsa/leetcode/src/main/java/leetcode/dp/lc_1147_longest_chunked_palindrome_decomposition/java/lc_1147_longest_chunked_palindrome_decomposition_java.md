<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1147 — Longest Chunked Palindrome Decomposition

### *Dynamic Programming · Two Pointers, String, Dynamic Programming, Greedy, Rolling Hash, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1147** | 🔴 Hard | Two Pointers, String, Dynamic Programming, Greedy, Rolling Hash, Hash Function | [`Solution1147_LongestChunkedPalindromeDecomposition_Approach1.java`](./Solution1147_LongestChunkedPalindromeDecomposition_Approach1.java) · [`Solution1147_LongestChunkedPalindromeDecomposition_Approach2.java`](./Solution1147_LongestChunkedPalindromeDecomposition_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-chunked-palindrome-decomposition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `text`. You should split it to k substrings `(subtext_1, subtext_2, ..., subtext_k)` such that:

  * `subtext_i` is a **non-empty** string.
  * The concatenation of all the substrings is equal to `text` (i.e., `subtext_1 + subtext_2 + ... + subtext_k == text`).
  * `subtext_i == subtext_k - i + 1` for all valid values of `i` (i.e., `1 <= i <= k`).



Return the largest possible value of `k`.

**Example 1:**
    
    
    **Input:** text = "ghiabcdefhelloadamhelloabcdefghi"
    **Output:** 7
    **Explanation:** We can split the string on "(ghi)(abcdef)(hello)(adam)(hello)(abcdef)(ghi)".
    

**Example 2:**
    
    
    **Input:** text = "merchant"
    **Output:** 1
    **Explanation:** We can split the string on "(merchant)".
    

**Example 3:**
    
    
    **Input:** text = "antaprezatepzapreanta"
    **Output:** 11
    **Explanation:** We can split the string on "(a)(nt)(a)(pre)(za)(tep)(za)(pre)(a)(nt)(a)".
    

**Constraints:**

  * `1 <= text.length <= 1000`
  * `text` consists only of lowercase English characters.

---

## ☕ Java Solutions

### 💡 Approach 1: Most Easiest Approach Without DP and Rolling Hash , Works 100 %  — [`Solution1147_LongestChunkedPalindromeDecomposition_Approach1.java`](./Solution1147_LongestChunkedPalindromeDecomposition_Approach1.java)

#### 📝 Explanation

**Intuition**

The problem is to divide the string text into maximmum possible substrings such that
- subtext is a non-empty string.
- The concatenation of all the substrings is equal to text (i.e., subtext1 + subtext2 + ... + subtextk == text).
- subtexti == subtextk - i + 1 for all valid values of i (i.e., 1 <= i <= k).

So In order to identify similar strings from the start and the end , I took the 4 pointer approach.
> Making 2 pointers as start and end of starting substring
Making another 2 pointers as start and end of the ending substring
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
I have taken 4 pointers mainly
- str1_start = 0
- str1_end = 0
- str2_start = n-1
- str2_end = n
So Now we use the while condition to ensure the str1_end does not overlap with the str2_start , and if that case arises ,then the loop will stop.

We are going to check whether the first letter and last letter is same , if not we will **increment the str1_end** and **decrement the str2_end** respectively until we find a match .

Now if we find a match then we have to update all the four pointers , Since the str1_end and str2_start updates at the end of each iteration,  We wil update the **str1_start=str1_end+1** and **str2_end=str2_start**

We have a pointer k as well to count the number of sub strings we are dividing finally ,

The totallen (totallength) variable is used to address the issue where if there exists exactly the same words from either sides and leaves no odd strings ,
Then we need to return k * 2
Or else we need to return k * 2 + 1

The total len calcualtes the length of the substrings once it is foud on the both ends.

**Complexity**

- Time complexity:
<$$O(n)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/longest-chunked-palindrome-decomposition/solutions/6253836/)_

```java
import java.util.*;

public class Solution1147_LongestChunkedPalindromeDecomposition_Approach1 {
    public int longestDecomposition(String text) {
        int n = text.length();
        int k = 0, totalLength = 0;
        int str1Start = 0, str1End = 0;
        int str2Start = n-1, str2End = n;
        while (str1End < str2Start) {
            if (text.substring(str1Start, str1End + 1).equals(text.substring(str2Start, str2End))) {
                totalLength += (str2End - str2Start) * 2; 
                k++;
                str1Start = str1End + 1; 
                str2End = str2Start; 
            }
            str1End++;
            str2Start--;
        }
        if (totalLength < n) return (k * 2) + 1;
        return k * 2;
    }
}
```

### 💡 Approach 2: BEGINNER FRIENDLY SOLUTION !!!!!!!! — [`Solution1147_LongestChunkedPalindromeDecomposition_Approach2.java`](./Solution1147_LongestChunkedPalindromeDecomposition_Approach2.java)

```java
import java.util.*;

public class Solution1147_LongestChunkedPalindromeDecomposition_Approach2 {
    public int longestDecomposition(String text) {

        int left=0; int right=text.length()-1;
        int cnt=0;

        StringBuilder sb1=new StringBuilder();
        StringBuilder sb2=new StringBuilder();

        while(left <= right)
        {
            sb1.append(text.charAt(left));
            sb2.append(text.charAt(right));

            if((sb1.toString()).equals(sb2.reverse().toString()))
            {
                if(left == right) cnt += 1;
                else cnt+=2;
                
                sb1.setLength(0);
                sb2.setLength(0);
            }
            else{
                sb2.reverse();
            }
            left++;
            right--;
        }

        if(sb1.length()>0) cnt += 1;
        return cnt;       
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1147_LongestChunkedPalindromeDecomposition_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1147_longest_chunked_palindrome_decomposition/java/Solution1147_LongestChunkedPalindromeDecomposition_Approach1Test.java)
- [`Solution1147_LongestChunkedPalindromeDecomposition_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1147_longest_chunked_palindrome_decomposition/java/Solution1147_LongestChunkedPalindromeDecomposition_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
