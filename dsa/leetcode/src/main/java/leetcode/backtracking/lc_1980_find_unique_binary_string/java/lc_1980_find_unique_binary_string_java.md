<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1980 — Find Unique Binary String

### *Backtracking · Array, Hash Table, String, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1980** | 🟡 Medium | Array, Hash Table, String, Backtracking | [`Solution1980_FindUniqueBinaryString_Approach1.java`](./Solution1980_FindUniqueBinaryString_Approach1.java) · [`Solution1980_FindUniqueBinaryString_Approach2.java`](./Solution1980_FindUniqueBinaryString_Approach2.java) · [`Solution1980_FindUniqueBinaryString_Approach3.java`](./Solution1980_FindUniqueBinaryString_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-unique-binary-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `nums` containing `n` **unique** binary strings each of length `n`, return _a binary string of length_`n` _that**does not appear** in _`nums` _. If there are multiple answers, you may return**any** of them_.

**Example 1:**
    
    
    **Input:** nums = ["01","10"]
    **Output:** "11"
    **Explanation:** "11" does not appear in nums. "00" would also be correct.
    

**Example 2:**
    
    
    **Input:** nums = ["00","01"]
    **Output:** "11"
    **Explanation:** "11" does not appear in nums. "10" would also be correct.
    

**Example 3:**
    
    
    **Input:** nums = ["111","011","001"]
    **Output:** "101"
    **Explanation:** "101" does not appear in nums. "000", "010", "100", and "110" would also be correct.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 16`
  * `nums[i].length == n`
  * `nums[i] `is either `'0'` or `'1'`.
  * All the strings of `nums` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1980_FindUniqueBinaryString_Approach1.java`](./Solution1980_FindUniqueBinaryString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The trick to do this question is somewhat similar to **Cantor\'s Diagonalization**. You can read about it in detail [here](https://en.wikipedia.org/wiki/Cantor%27s_diagonal_argument).

Since we are given that number of bits in the number is equal to number of elements.
What we can do is we create a binary string which differs from first binary at 1st position, second binary at 2nd position, third binary at 3rd position,...and so on.

This will make sure that the binary we have made is unique (as it differs from all others at atleast one position).

We create an empty string first.
And simply iterate through the binary strings while putting the flipped bit of ith bit of "binary at ith position".

I have created this image explaining the process for test case ["111", "001", "010"] :

**C++:**

**Java:**   (0ms , faster than 100% in time)

**Python:**      (faster than 100% in time & space both)

**Python 1 liner :** (faster than 100% in time & space both)

**Time Complexity Analysis:**
Time: O(N)  :     We iterated throught the array just once.
Space: O(1) :      No extra space used.

_Explanation source: [original post](https://leetcode.com/problems/find-unique-binary-string/solutions/1418687/)_

```java
import java.util.*;

public class Solution1980_FindUniqueBinaryString_Approach1 {
    int n;
    Set<String> numsSet = new HashSet();
    
    private String generate(String curr) {
        if (curr.length() == n) {
            if (!numsSet.contains(curr)) {
                return curr;
            }
            
            return "";
        }
        
        String addZero = generate(curr + "0");
        if (addZero.length() > 0) {
            return addZero;
        }
        
        return generate(curr + "1");
    }
    
    public String findDifferentBinaryString(String[] nums) {
        n = nums.length;
        for (String s : nums) {
            numsSet.add(s);
        }
        
        return generate("");
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1980_FindUniqueBinaryString_Approach2.java`](./Solution1980_FindUniqueBinaryString_Approach2.java)

```java
import java.util.*;

public class Solution1980_FindUniqueBinaryString_Approach2 {
    public String findDifferentBinaryString(String[] nums) {
        Set<Integer> integers = new HashSet();
        for (String num : nums) {
            integers.add(Integer.parseInt(num, 2));
        }
        
        int n = nums.length;
        for (int num = 0; num <= n; num++) {
            if (!integers.contains(num)) {
                String ans = Integer.toBinaryString(num);
                while (ans.length() < n) {
                    ans = "0" + ans;
                }
                
                return ans;
            }
        }
        
        return "";
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1980_FindUniqueBinaryString_Approach3.java`](./Solution1980_FindUniqueBinaryString_Approach3.java)

```java
import java.util.*;

public class Solution1980_FindUniqueBinaryString_Approach3 {
    public String findDifferentBinaryString(String[] nums) {
        Set<Integer> integers = new HashSet();
        for (String num : nums) {
            integers.add(Integer.parseInt(num, 2));
        }
        
        int ans = Integer.parseInt(nums[0], 2);
        int n = nums.length;
        Random rand = new Random();
        
        while (integers.contains(ans)) {
            ans = rand.nextInt((int) Math.pow(2, n));
        }

        String s = Integer.toBinaryString(ans);
        while (s.length() < n) {
            s = "0" + s;
        }
        
        return s;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1980_FindUniqueBinaryString_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1980_find_unique_binary_string/java/Solution1980_FindUniqueBinaryString_Approach1Test.java)
- [`Solution1980_FindUniqueBinaryString_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1980_find_unique_binary_string/java/Solution1980_FindUniqueBinaryString_Approach2Test.java)
- [`Solution1980_FindUniqueBinaryString_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1980_find_unique_binary_string/java/Solution1980_FindUniqueBinaryString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
