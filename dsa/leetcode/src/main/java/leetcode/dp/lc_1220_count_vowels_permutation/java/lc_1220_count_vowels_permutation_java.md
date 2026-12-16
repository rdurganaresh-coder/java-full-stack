<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1220 — Count Vowels Permutation

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1220** | 🔴 Hard | Dynamic Programming | [`Solution1220_CountVowelsPermutation.java`](./Solution1220_CountVowelsPermutation.java) | [Open Problem](https://leetcode.com/problems/count-vowels-permutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, your task is to count how many strings of length `n` can be formed under the following rules:

  * Each character is a lower case vowel (`'a'`, `'e'`, `'i'`, `'o'`, `'u'`)
  * Each vowel `'a'` may only be followed by an `'e'`.
  * Each vowel `'e'` may only be followed by an `'a'` or an `'i'`.
  * Each vowel `'i'` **may not** be followed by another `'i'`.
  * Each vowel `'o'` may only be followed by an `'i'` or a `'u'`.
  * Each vowel `'u'` may only be followed by an `'a'`.



Since the answer may be too large, return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 5
    **Explanation:** All possible strings are: "a", "e", "i" , "o" and "u".
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 10
    **Explanation:** All possible strings are: "ae", "ea", "ei", "ia", "ie", "io", "iu", "oi", "ou" and "ua".
    

**Example 3:**
    
    
    **Input:** n = 5
    **Output:** 68

**Constraints:**

  * `1 <= n <= 2 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1220_CountVowelsPermutation.java`](./Solution1220_CountVowelsPermutation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The essence of this problem lies in the transitions between vowels and how they form sequences. Given the constraints, not every vowel can follow every other vowel. This forms a sort of directed graph where each vowel points to the vowels it can be followed by. As we\'re tasked with counting the number of valid sequences, our intuition guides us to explore paths in this graph, starting from each vowel and expanding based on the transitions allowed.

**Live Coding & Logic**

**Logic Behind the Solution**

1. **Understanding Transitions**: The entire problem revolves around transitions. For a given vowel, the next character in the sequence can only be certain vowels. For instance, the vowel \'a\' can only be followed by \'e\'. This forms the backbone of our dynamic programming approach. By understanding these transitions, we can determine the number of sequences of length $ n $ ending in a particular vowel.

2. **Recursive Nature of Problem**: If we want to find the number of sequences of length $ n $ ending in vowel \'a\', we don\'t need to consider all possible sequences of length $ n-1 $. Instead, we only need to know the number of sequences of length $ n-1 $ ending in vowels that can precede \'a\'. This recursive nature, combined with transitions, is what makes dynamic programming apt for this problem.

3. **State Maintenance**: At each step (or length), we maintain the counts of sequences ending in each vowel. This forms the state of our dynamic programming solution. As we proceed, we update these counts based on the previous state and the transitions allowed.

4. **Linear Time Complexity**: By maintaining state and ensuring that we only consider valid transitions, we ensure that our solution runs in linear time. At each step, we\'re essentially doing constant work, updating counts for 5 vowels.

**Approach**

1. **Transition Matrix**: First, we need to understand the transition for each vowel. We can build this based on the rules provided:

    - \'a\' can only be followed by \'e\'
    - \'e\' can be followed by \'a\' or \'i\'
    - \'i\' cannot be followed by another \'i\'
    - \'o\' can be followed by \'i\' or \'u\'
    - \'u\' can only be followed by \'a\'

2. **Dynamic Programming**: We maintain a dynamic programming array for each vowel which will store the count of strings ending with that vowel for a particular length.

    - For $n = 1$, all vowels have a count of 1.
    - For each subsequent length, the count for each vowel is updated based on the previous counts of the other vowels.
    - For example, the count of strings of length $i$ ending with \'a\' will be equal to the count of strings of length $i-1$ ending with \'e\', because \'a\' can only be followed by \'e\'.

3. **Modulo Operation**: Since the answer can be large, we use modulo $10^9 + 7$ at each step to keep the numbers manageable.

4. **Final Answer**: The final answer will be the sum of counts of all vowels for length $n$.

**Complexity**

- **Time complexity**: $O(n)$
    - We iterate through the numbers from 1 to $n$ once, updating the count for each vowel in constant time.

- **Space complexity**: $O(1)$
    - We are using a fixed amount of space regardless of the value of $n$ since we only maintain counts for the 5 vowels.

**Performance**

| Language   | Time (ms) | Memory (MB) |
|------------|-----------|-------------|
| Rust       | 1 ms      | 2.2 MB      |
| Go         | 2 ms      | 1.9 MB      |
| C++        | 3 ms      | 6.2 MB      |
| Java       | 5 ms      | 39.7 MB     |
| PHP        | 17 ms     | 18.8 MB     |
| C#         | 20 ms     | 26.7 MB     |
| JavaScript | 54 ms     | 43.5 MB     |
| Python3    | 72 ms     | 16.2 MB     |

**Why It Works ?**

The given solution works primarily because of the transition rules provided and the state maintenance approach. By ensuring we only ever consider valid transitions and by utilizing previous results (counts for sequences of length $ n-1 $), we efficiently determine the counts for sequences of length $ n $.

**Why It\'s Optimal ?**

The solution leverages the power of dynamic programming. Instead of brute-forcing all possible sequences (which would be exponential in nature), the solution smartly reuses previously computed results, ensuring that the solution is linear in terms of time complexity. Additionally, since we\'re only maintaining counts for 5 vowels regardless of the length $ n $, our space complexity remains constant. This combination of linear time and constant space is what makes the solution optimal.

**What We Have Learned ?**

This problem teaches us the importance of recognizing patterns and formulating transition states in dynamic programming problems. By understanding the possible transitions for each vowel, we can optimize the solution to compute the counts in linear time. This is a classic example of how dynamic programming can turn a potentially exponential problem into a linear one.

_Explanation source: [original post](https://leetcode.com/problems/count-vowels-permutation/solutions/4216117/)_

```java
import java.util.*;

public class Solution1220_CountVowelsPermutation {
    int MOD = (int) 1e9+7; 

    public int countVowelPermutation(int n) {
        if (n == 1) {
            return 5;
        }

        long[][] dp = new long[n + 1][5];
        for (int j = 0; j < 5; j++) {
            dp[1][j] = 1;
        }

        for (int i = 2; i <= n; i++) {
            dp[i][0] = dp[i - 1][1];                            
            dp[i][1] = (dp[i - 1][0] + dp[i - 1][2]) % MOD;  
            dp[i][2] = (dp[i - 1][0] + dp[i - 1][1] + dp[i - 1][3] + dp[i - 1][4]) % MOD; 
            dp[i][3] = (dp[i - 1][2] + dp[i - 1][4]) % MOD;    
            dp[i][4] = dp[i - 1][0];                           
        }

        long result = 0;
        for (int j = 0; j < 5; j++) {
            result = (result + dp[n][j]) % MOD;
        }

        return (int)result;
    }
}

/*          Top Down Approach
-----------------------------------------
    Time Complexity : O(n)
    Space Complexity : O(n)
----------------------------------------*/

class Solution {
    HashMap<String, Integer> memo = new HashMap<>();
    int MOD = (int) 1e9+7; 

    public int countVowelPermutation(int n) {
        long[] counts = getBaseCounts();
        if(n == 1) {
            return getSum(counts);
        }
        
        Map<Integer, List<Integer>> mapNextCounting;
        mapNextCounting = getNextCountMapping();
    
        for(int i=1; i<n; i++) {
            counts = getNextCounts(counts, mapNextCounting);
        }
        
        return getSum(counts);
    }
}
/*          Bottom-Up Approach
-----------------------------------------
    Time Complexity : O(n)
    Space Complexity : O(n)
----------------------------------------*/

class Solution {
    int MOD = (int) 1e9 + 7; 

    public int countVowelPermutation(int n) {
        if (n == 1) {
            return 5;
        }

        long[][] dp = new long[n + 1][5];
        for (int j = 0; j < 5; j++) {
            dp[1][j] = 1;
        }

        for (int i = 2; i <= n; i++) {
            dp[i][0] = dp[i - 1][1];                            
            dp[i][1] = (dp[i - 1][0] + dp[i - 1][2]) % MOD;  
            dp[i][2] = (dp[i - 1][0] + dp[i - 1][1] + dp[i - 1][3] + dp[i - 1][4]) % MOD; 
            dp[i][3] = (dp[i - 1][2] + dp[i - 1][4]) % MOD;    
            dp[i][4] = dp[i - 1][0];                           
        }

        long result = 0;
        for (int j = 0; j < 5; j++) {
            result = (result + dp[n][j]) % MOD;
        }

        return (int)result;
    }
}

/*          Top Down Approach
-----------------------------------------
    Time Complexity : O(n)
    Space Complexity : O(n)
----------------------------------------*/

class Solution {
    HashMap<String, Integer> memo = new HashMap<>();
    int MOD = (int) 1e9 + 7; 

    public int countVowelPermutation(int n) {
        long ans = 0;
        ans = (ans + dfs('a', n, 1)) % MOD;
        ans = (ans + dfs('e', n, 1)) % MOD;
        ans = (ans + dfs('i', n, 1)) % MOD;
        ans = (ans + dfs('o', n, 1)) % MOD;
        ans = (ans + dfs('u', n, 1)) % MOD;
        return (int)ans;
    }

    private int dfs(char c, int n, int l){
        if(l == n)
            return 1;
        
        String key = c + "_" + l;
        if (memo.containsKey(key)) return memo.get(key);

        long res = 0;
        if (c == 'a') {
            res = dfs('e', n, l + 1);
        } else if (c == 'e') {
            res = (res + dfs('a', n, l + 1)) % MOD;
            res = (res + dfs('i', n, l + 1)) % MOD;
        } else if (c == 'i') {
            res = (res + dfs('a', n, l + 1)) % MOD;
            res = (res + dfs('e', n, l + 1)) % MOD;
            res = (res + dfs('o', n, l + 1)) % MOD;
            res = (res + dfs('u', n, l + 1)) % MOD;
        } else if (c == 'o') {
            res = (res + dfs('i', n, l + 1)) % MOD;
            res = (res + dfs('u', n, l + 1)) % MOD;
        } else {
            res = dfs('a', n, l + 1);
        }

        memo.put(key, (int)(res % MOD));
        return (int)(res % MOD);    
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1220_CountVowelsPermutationTest.java`](../../../../../../test/java/leetcode/dp/lc_1220_count_vowels_permutation/java/Solution1220_CountVowelsPermutationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
