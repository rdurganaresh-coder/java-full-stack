<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2002 — Maximum Product of the Length of Two Palindromic Subsequences

### *Dynamic Programming · String, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2002** | 🟡 Medium | String, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask | [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1.java`](./Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1.java) · [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2.java`](./Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, find two **disjoint palindromic subsequences** of `s` such that the **product** of their lengths is **maximized**. The two subsequences are **disjoint** if they do not both pick a character at the same index.

Return _the**maximum** possible **product** of the lengths of the two palindromic subsequences_.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters. A string is **palindromic** if it reads the same forward and backward.

**Example 1:**

![example-1](./images/lc_2002_maximum_product_of_the_length_of_two_palindromic_subsequences_img1.png)
    
    
    **Input:** s = "leetcodecom"
    **Output:** 9
    **Explanation** : An optimal solution is to choose "ete" for the 1^st subsequence and "cdc" for the 2^nd subsequence.
    The product of their lengths is: 3 * 3 = 9.
    

**Example 2:**
    
    
    **Input:** s = "bb"
    **Output:** 1
    **Explanation** : An optimal solution is to choose "b" (the first character) for the 1^st subsequence and "b" (the second character) for the 2^nd subsequence.
    The product of their lengths is: 1 * 1 = 1.
    

**Example 3:**
    
    
    **Input:** s = "accbcaxxcxx"
    **Output:** 25
    **Explanation** : An optimal solution is to choose "accca" for the 1^st subsequence and "xxcxx" for the 2^nd subsequence.
    The product of their lengths is: 5 * 5 = 25.
    

**Constraints:**

  * `2 <= s.length <= 12`
  * `s` consists of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy to understand solution — [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1.java`](./Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
Solve using recurssion .

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-subsequences/solutions/7131510/)_

```java
import java.util.*;

public class Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1 {
    int res =0;
    public int maxProduct(String s) {
        char[] strArr = s.toCharArray();
        dfs(strArr , 0, "" ,"");
        return res; 
     }
     public void dfs(char[] strArr , int i , String s1 , String s2){
        if(i>=strArr.length){
        if(isPalindrom(s1) && isPalindrom(s2)){
            res = Math.max(res , s1.length()*s2.length());
        }
            return;
        }
        dfs(strArr , i+1 , s1+ strArr[i] , s2);
         dfs(strArr , i+1 , s1 , s2+ strArr[i]);
          dfs(strArr , i+1 , s1 , s2);
     }
     public boolean isPalindrom(String str){
        int j= str.length()-1;
        char[] strArr = str.toCharArray();
        for(int i=0;i< str.length() ;i++){
            if(strArr[i] != strArr[j]){
                return false;
            }
            j--;
        }
        return true;
     }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2.java`](./Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2.java)

```java
import java.util.*;

public class Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2 {
    public int maxProduct(String s) {
    int[] dp = new int[4096];
    int res = 0, mask = (1 << s.length()) - 1;
    for (int m = 1; m <= mask; ++m)
        dp[m] = palSize(s, m);
    for (int m1 = mask; m1 > 0; --m1)
        if (dp[m1] * (s.length() - dp[m1]) > res)
            for(int m2 = mask ^ m1; m2 > 0; m2 = (m2 - 1) & (mask ^ m1))
                res = Math.max(res, dp[m1] * dp[m2]);
    return res;
}
private int palSize(String s, int mask) {
    int p1 = 0, p2 = s.length(), res = 0;
    while (p1 <= p2) {
        if ((mask & (1 << p1)) == 0)
            ++p1;
        else if ((mask & (1 << p2)) == 0)
            --p2;
        else if (s.charAt(p1) != s.charAt(p2))
            return 0;
        else
            res += 1 + (p1++ != p2-- ? 1 : 0);
    }
    return res;
}
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2002_maximum_product_of_the_length_of_two_palindromic_subsequences/java/Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1Test.java)
- [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2002_maximum_product_of_the_length_of_two_palindromic_subsequences/java/Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
