<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3517 — Smallest Palindromic Rearrangement I

### *Strings · String, Sorting, Counting Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3517** | 🟡 Medium | String, Sorting, Counting Sort | [`Solution3517_SmallestPalindromicRearrangementI_Approach1.java`](./Solution3517_SmallestPalindromicRearrangementI_Approach1.java) · [`Solution3517_SmallestPalindromicRearrangementI_Approach2.java`](./Solution3517_SmallestPalindromicRearrangementI_Approach2.java) · [`Solution3517_SmallestPalindromicRearrangementI_Approach3.java`](./Solution3517_SmallestPalindromicRearrangementI_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-palindromic-rearrangement-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **palindromic** string `s`.

Return the **lexicographically smallest** palindromic permutation of `s`.

**Example 1:**

**Input:** s = "z"

**Output:** "z"

**Explanation:**

A string of only one character is already the lexicographically smallest palindrome.

**Example 2:**

**Input:** s = "babab"

**Output:** "abbba"

**Explanation:**

Rearranging `"babab"` → `"abbba"` gives the smallest lexicographic palindrome.

**Example 3:**

**Input:** s = "daccad"

**Output:** "acddca"

**Explanation:**

Rearranging `"daccad"` → `"acddca"` gives the smallest lexicographic palindrome.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.
  * `s` is guaranteed to be palindromic.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3517_SmallestPalindromicRearrangementI_Approach1.java`](./Solution3517_SmallestPalindromicRearrangementI_Approach1.java)

```java
import java.util.*;

public class Solution3517_SmallestPalindromicRearrangementI_Approach1 {

    public String smallestPalindrome(String s) {
        int len = s.length();
        int partition = len / 2;

        char[] chars = s.toCharArray();
        Arrays.sort(chars, 0, partition);

        for (int i = 0; i < partition; i++) {
            chars[len - 1 - i] = chars[i];
        }

        return new String(chars);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3517_SmallestPalindromicRearrangementI_Approach2.java`](./Solution3517_SmallestPalindromicRearrangementI_Approach2.java)

```java
import java.util.*;

public class Solution3517_SmallestPalindromicRearrangementI_Approach2 {

    public String smallestPalindrome(String s) {
        int partition = s.length() / 2;
        int[] bucket = new int[26];

        for (int i = 0; i < partition; i++) {
            bucket[s.charAt(i) - 'a'] += 1;
        }

        StringBuilder left = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            if (bucket[i] > 0) {
                left.append(String.valueOf((char) (i + 'a')).repeat(bucket[i]));
            }
        }

        String mid =
            s.length() % 2 != 0 ? String.valueOf(s.charAt(partition)) : "";
        String right = new StringBuilder(left).reverse().toString();

        return left.toString() + mid + right;
    }
}
```

### 💡 Approach 3: Sort the First Half and Reverse | Counting Sort | Beats 100% — [`Solution3517_SmallestPalindromicRearrangementI_Approach3.java`](./Solution3517_SmallestPalindromicRearrangementI_Approach3.java)

#### 📝 Explanation

---

**Intuition**

Since the input is guaranteed to be $palindromic$:

- By definition, the $first$ and $second$ halves of a $palindrome$ are symmetric (mirrors of each other).
  - Both halves contain the same multiset of characters, so we can safely $ignore$ the second half.
- Hence, we can reduce the problem to $constructing$ the $lexicographically$ $smallest$ first half of $s$.
- Then, we can $reconstruct$ the  $smallest~palindrome$ by appending the mirrored version of this string.

---

$Let:$

$$
\begin{aligned}
s=“cbaddabc”
\end{aligned}
$$

Each $character$ contributes half of its occurrences to the $first~half$.

$$
\begin{aligned}
s=“\underbrace{{cbad}}_{s_{half}}~\leftrightarrow~dabc”
\end{aligned}
$$

- Thus, $sorting$ these characters in $ascending~order$ produces the smallest possible string.

$$
\begin{aligned}
s_{half}&=“cbad”\longrightarrow“\underline{abcd}”\\
\end{aligned}
$$

- Then, we create the $mirrored~version$ by $reversing$ this string:

$$
\begin{aligned}
s'_{half}&=“abcd”\longrightarrow“\underline{dcba}”\\
\end{aligned}
$$

- Finally, we append both $s_{half}$ and  $s'_{half}$ to reconstruct the smallest palindrome:

$$
\begin{aligned}

ans&=“abcd”+“dcba”\\
&=“abcddcba”\\
\end{aligned}
$$

---

**Edge Case**

If the $length$ is $odd$, the $middle$ character is unpaired, and is $fixed$ in the center:
$$
\begin{aligned}
ans&=“cbad\color{orange}x\color{x}dabc”\\
&=“abcd”+“\color{orange}x\color{x}”+“dcba”\\
&=“abcd\color{orange}x\color{x}dcba”\\
\end{aligned}
$$

> Otherwise, the $middle$ character is an $empty~string$.
---

**Essentially**

$$
\begin{aligned}
\boxed{ans=sort(s_{half})+middle+reverse(sort(s_{half}))}
\end{aligned}
$$

---
**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$ $\color{gray}\text{(except for the output)}$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/smallest-palindromic-rearrangement-i/solutions/8424952/)_

```java
import java.util.*;

public class Solution3517_SmallestPalindromicRearrangementI_Approach3 {
public:
    string smallestPalindrome(string s) {
        int n = s.size(), j = 0;
        int freq[26]{};

        // Traverse the first half
        for (int i = 0; i < n >> 1; i++)            
            freq[(s[i] & 31) - 1]++;      // ASCII → char freq index

        for (int i = 0; i < 26; i++) {
            while (freq[i]--) {                
                s[j] = 'a' + i;           // construct 1st half →                
                s[n - 1 - j++] = 'a' + i; // construct 2nd half ←
            }
        }

        return s;
    }
};
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3517_SmallestPalindromicRearrangementI_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3517_smallest_palindromic_rearrangement_i/java/Solution3517_SmallestPalindromicRearrangementI_Approach1Test.java)
- [`Solution3517_SmallestPalindromicRearrangementI_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3517_smallest_palindromic_rearrangement_i/java/Solution3517_SmallestPalindromicRearrangementI_Approach2Test.java)
- [`Solution3517_SmallestPalindromicRearrangementI_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3517_smallest_palindromic_rearrangement_i/java/Solution3517_SmallestPalindromicRearrangementI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
