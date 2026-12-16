<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3271 — Hash Divided String

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3271** | 🟡 Medium | String, Simulation | [`Solution3271_HashDividedString_Approach1.java`](./Solution3271_HashDividedString_Approach1.java) · [`Solution3271_HashDividedString_Approach2.java`](./Solution3271_HashDividedString_Approach2.java) · [`Solution3271_HashDividedString_Approach3.java`](./Solution3271_HashDividedString_Approach3.java) | [Open Problem](https://leetcode.com/problems/hash-divided-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` of length `n` and an integer `k`, where `n` is a **multiple** of `k`. Your task is to hash the string `s` into a new string called `result`, which has a length of `n / k`.

First, divide `s` into `n / k` **substrings** , each with a length of `k`. Then, initialize `result` as an **empty** string.

For each **substring** in order from the beginning:

  * The **hash value** of a character is the index of that character in the **English alphabet** (e.g., `'a' → 0`, `'b' → 1`, ..., `'z' → 25`).
  * Calculate the _sum_ of all the **hash values** of the characters in the substring.
  * Find the remainder of this sum when divided by 26, which is called `hashedChar`.
  * Identify the character in the English lowercase alphabet that corresponds to `hashedChar`.
  * Append that character to the end of `result`.



Return `result`.

**Example 1:**

**Input:** s = "abcd", k = 2

**Output:** "bf"

**Explanation:**

First substring: `"ab"`, `0 + 1 = 1`, `1 % 26 = 1`, `result[0] = 'b'`.

Second substring: `"cd"`, `2 + 3 = 5`, `5 % 26 = 5`, `result[1] = 'f'`.

**Example 2:**

**Input:** s = "mxz", k = 3

**Output:** "i"

**Explanation:**

The only substring: `"mxz"`, `12 + 23 + 25 = 60`, `60 % 26 = 8`, `result[0] = 'i'`.

**Constraints:**

  * `1 <= k <= 100`
  * `k <= s.length <= 1000`
  * `s.length` is divisible by `k`.
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: String Hash Made Easy -O(n) Time, Beginner friendly🔥🧨 Simple and Intuitive Approach 🚀 — [`Solution3271_HashDividedString_Approach1.java`](./Solution3271_HashDividedString_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The main idea is to split the string `s` into chunks of size `k`.
For each chunk, we want to find a single character that represents it.
To do this, we can convert each letter into a number (`'a'` = 0, `'b'` = 1, etc.), sum them up, and then map the sum back to a letter.
Using modulo 26 ensures that the result always stays within `'a'` to `'z'`.

**Approach**

<!-- Describe your approach to solving the problem. -->
We loop through the string in steps of `k`.
For each group of characters:
- We calculate the total sum of their alphabet positions.
- Then, we take that sum modulo 26 to make sure it wraps around correctly within the lowercase alphabet.
- Finally, we convert that number back into a character and add it to our result.
**Using a `StringBuilder` makes it efficient to build the final string since string concatenation in Java can be costly inside loops.**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
**O(n)** — we visit each character once while forming the hash.**

- Space complexity:**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**Space complexity:**

**  **O(n / k)** — the output string has one character per group, plus a small constant space for variables.**

_Explanation source: [original post](https://leetcode.com/problems/hash-divided-string/solutions/7260447/)_

```java
import java.util.*;

public class Solution3271_HashDividedString_Approach1 {
    public String stringHash(String s, int k) {
        int left=0,rigth=k-1;
        int n= s.length();
        StringBuilder sb= new StringBuilder();
        int sum=0;
        while(rigth<n){
            char ch=s.charAt(left);
            if(left==rigth){
                sum+= ch - 'a';
                sb.append((char)('a'+(sum % 26)));
                rigth=rigth+k;
                left++;
                sum=0;
            }
            else{
                sum+= ch - 'a';
                left++;
            }
        }
        return sb.toString();          
    }
}
```

### 💡 Approach 2: Simulation | Easy & Simple Solution — [`Solution3271_HashDividedString_Approach2.java`](./Solution3271_HashDividedString_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n/k)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/hash-divided-string/solutions/8505631/)_

```java
import java.util.*;

public class Solution3271_HashDividedString_Approach2 {
    public String stringHash(String s, int k) {
        StringBuilder sb = new StringBuilder();

        int cnt=0;
        int sum=0;
        for(int i=0;i<s.length();i++){
            sum+=(s.charAt(i)-'a');
            cnt++;

            if(cnt==k){
                cnt=0;
                sb.append((char)('a'+sum%26));
                sum=0;
            }
        }

        return sb.toString();
    }
}
```

### 💡 Approach 3: Direct Group Hashing | O(n) Time | O(n) Extra Space | Java — [`Solution3271_HashDividedString_Approach3.java`](./Solution3271_HashDividedString_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The string is divided into groups of exactly k consecutive characters.

For each group:

1. Convert every character into its zero-based alphabet value:

2. Add the values of all `k` characters.
3. Take the sum modulo `26`.
4. Convert the resulting value back into a lowercase character.

The character produced for each group forms the final hashed string.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Traverse the string in steps of `k`.
2. For each group, calculate the sum of its character values.
3. Use `sum % 26` to obtain the resulting character.
4. Append it to the answer.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/hash-divided-string/solutions/8453073/)_

```java
import java.util.*;

public class Solution3271_HashDividedString_Approach3 {
    public String stringHash(String s, int k) {
        char[] ch = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ch.length; i += k) {
            int sum = 0;
            for (int j = i; j < i + k; j++) sum += ch[j] - 'a';
            sb.append((char)('a' + (sum % 26)));
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3271_HashDividedString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3271_hash_divided_string/java/Solution3271_HashDividedString_Approach1Test.java)
- [`Solution3271_HashDividedString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3271_hash_divided_string/java/Solution3271_HashDividedString_Approach2Test.java)
- [`Solution3271_HashDividedString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3271_hash_divided_string/java/Solution3271_HashDividedString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
