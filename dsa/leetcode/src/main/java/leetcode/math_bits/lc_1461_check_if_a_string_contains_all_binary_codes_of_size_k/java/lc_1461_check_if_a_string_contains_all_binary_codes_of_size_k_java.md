<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1461 — Check If a String Contains All Binary Codes of Size K

### *Bit Manipulation & Math · Hash Table, String, Bit Manipulation, Rolling Hash, Hash Function, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1461** | 🟡 Medium | Hash Table, String, Bit Manipulation, Rolling Hash, Hash Function, Directed Acyclic Graph | [`Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1.java`](./Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1.java) · [`Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach2.java`](./Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach2.java) · [`Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3.java`](./Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary string `s` and an integer `k`, return `true` _if every binary code of length_ `k` _is a substring of_ `s`. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** s = "00110110", k = 2
    **Output:** true
    **Explanation:** The binary codes of length 2 are "00", "01", "10" and "11". They can be all found as substrings at indices 0, 1, 3 and 2 respectively.
    

**Example 2:**
    
    
    **Input:** s = "0110", k = 1
    **Output:** true
    **Explanation:** The binary codes of length 1 are "0" and "1", it is clear that both exist as a substring. 
    

**Example 3:**
    
    
    **Input:** s = "0110", k = 2
    **Output:** false
    **Explanation:** The binary code "00" is of length 2 and does not exist in the array.
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^5`
  * `s[i]` is either `'0'` or `'1'`.
  * `1 <= k <= 20`

---

## ☕ Java Solutions

### 💡 Approach 1: Rolling Hash | Optimal Solution | Beats 1000% — [`Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1.java`](./Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1.java)

#### 📝 Explanation

**Approach**

There are at most $2^k$ unique binary strings, which means we can map each string to a number in $0$ to $2^k − 1$ in a boolean array/bitset.

We can treat the string as a binary number and use its decimal value as the hash.

- In this case, each binary number has a unique hash value.
- Also, the minimum is all $0$'s $(0)$, while the maximum is all $1$'s $(2^k − 1)$.

Since we can directly apply bitwise operations to integers, thus it is not necessary to explicitly convert the binary number to decimal.

**Rolling Hash**

We can derive the current hash from the previous one.

All we need to do is remove the most significant bit and add a new least significant bit using bitwise operations.

- For example, suppose $s =$ "$11010110$" and $k = 3$
  - we have hash of the substring "$110$".
  - The hash is $4 + 2 = 6$ ($110_2$).
  - Now we want the next hash, corresponding to "$101$".

---
Start from the binary form of the hash, $110$.

- First, shift left $→ 1100$.
   -  We do not need the first bit, so mask with $111$:
   -  $1100~&~111 = 100$.
   - The mask $111$ aligns the bits.
- Now apply the lowest bit of "$101$", which is $1$.
- Using bitwise OR: $100~|~1 = 101$.

Putting it together:

$$
\begin{aligned}
\text{hash}_{new} = ((\text{hash}_{old} \ll 1)~\&~111..1) ~|~\text{int}(s[i])
\end{aligned}
$$

With the rolling hash method, we only need $O(1)$ time to calculate the next hash.

We can use a simple boolean array or bitset to store our hashes, and there will be no hash collisions.

$\mathcal{TC: O(n)~~|~~~SC: O(2^k)}$

---

---

**Don't forget to upvote!**

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/solutions/7601051/)_

```java
import java.util.*;

public class Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1 {
    public boolean hasAllCodes(String s, int k) {
        int req = 1 << k;
        boolean[] seen = new boolean[req];
        int mask = req - 1;
        int hash = 0;

        for (int i = 0; i < s.length(); ++i) {
            hash = ((hash << 1) & mask) | (s.charAt(i) & 1);

            if (i >= k - 1 && !seen[hash]) {
                seen[hash] = true;
                req--;
                if (req == 0) return true;
            }
        }

        return false;
    }
}
```

### 💡 Approach 2:  Easy C++ | Optimal Solution | You DON’T Need to Generate 2^k Strings! 🤯 | C++, Java & Python — [`Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach2.java`](./Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach2.java)

#### 📝 Explanation

**Intuition**

A binary string of length `k` can form exactly `2^k` different possible codes.

Instead of generating all possible binary strings and checking if each exists in `s`, we reverse the thinking.

If we slide a window of size `k` over `s` and collect all distinct substrings of length `k`,
and if the number of distinct substrings equals `2^k`,

then `s` must contain every possible binary code of size `k`.

So the problem reduces to counting how many unique substrings of length `k` exist in `s`.

If that count equals `2^k`, return `true`, otherwise return `false`.

---

**Approach**

1. Initialize a set to store unique substrings.
2. Traverse the string `s` using a sliding window of size `k`.
3. For every index `i`:
   - Extract substring of length `k`
   - Insert it into the set.
4. After traversal:
   - Check if the set size equals `2^k`.
5. If equal → return `true`
   Otherwise → return `false`.

---

**⏱ Complexity**

- **Time Complexity:** `O(n * k)`
- **Space Complexity:** `O(2^k * k)`

---

**C++**

---

**Python**

---

**Java**

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/solutions/7601091/)_

```java
import java.util.*;

public class Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach2 {
    public boolean hasAllCodes(String s, int k) {
        HashSet<String> st = new HashSet<>();

        for (int i = 0; i + k <= s.length(); i++) {
            st.add(s.substring(i, i + k));
        }

        return st.size() == (int)Math.pow(2, k);
    }
}
```

### 💡 Approach 3: 🔥Naruto's Way | See It in Action 🔥 — [`Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3.java`](./Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3.java)

#### 📝 Explanation

**🔗🔥[SEE IT IN ACTION](https://code-crusaders-lc.vercel.app/potd/1461-check-binary-codes)🔥🔗**

> potd/1461-check-binary-codes

**What Are We Actually Doing?**

We have:

* A binary string `s`
* An integer `k`

Task:

* Check if **every possible binary string of length `k`** appears **somewhere in `s`**.

Example:

All binary codes of length 2:

Check if each one appears in `s`.
If yes → return `True`, otherwise → `False`.

> We are sliding a window of size `k` over the string and recording all unique substrings of size `k`. Then we check if the number of unique substrings equals `2^k`.

> Naruto: “So basically we’re counting all the little patterns of size `k`?”
Shikamaru: “Yeah, like checking every jutsu combination exists in your scroll.”

---

**Underlying Concept**

This problem belongs to **Sliding Window + Hashing** pattern:

* We are checking all **substrings of length k**.
* We only care about **unique substrings**.
* The maximum number of substrings possible = `2^k`.
* So we can stop early if we reach `2^k` unique substrings.

**Pattern Being Used + Template**

**Pattern Name:** Sliding Window + HashSet/Bitmask

Template:

Key ideas:

* Slide a window of size `k`
* Store substrings in a **set**
* Compare size of set with `2^k`

---

**Intuition**

Think of it as:

* You have a big string
* Imagine a “magnifying glass” of size `k`
* Slide it from left to right
* Collect every pattern you see
* If you collected all possible `2^k` patterns → done

> Naruto: “It’s like making sure I have learned every type of Rasengan before the exam.”

---

**Example Walkthrough**

**Input:** `s = "00110110"`, `k = 2`

* Initialize empty set → `seen = {}`
* Slide window of size 2:

| Window | Add to set | Set after step                                       |
| ------ | ---------- | ---------------------------------------------------- |
| "00"   | add        | {"00"}                                               |
| "01"   | add        | {"00","01"}                                          |
| "11"   | add        | {"00","01","11"}                                     |
| "10"   | add        | {"00","01","11","10"} → size = 4 = 2^2 → return True |

✅ Correct.

**Input:** `s = "0110"`, `k = 2`

* Windows: "01", "11", "10"
* Set: {"01","11","10"} → size = 3 < 4 → return False

---

**Complexity Analysis**

**Time Complexity:**

O(n·k)
We slide n−k+1 windows. Each substring extraction takes O(k). With rolling hash it reduces to O(n), but this clean version is O(n·k).

**Space Complexity:**

O(2ᵏ · k)
The set stores up to 2ᵏ strings, each of length k. In practice k is small so this stays manageable.

---

**Recall**

* Slide a window of size `k`
* Record all unique substrings
* Check if count = 2^k
* Return True/False

> Naruto: “So just make sure all Rasengan combos are in my notebook.”
> Shikamaru: “Exactly. Track, count, and stop when done.”

---

**Please Upvote If It Helped 👍**

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/solutions/7601541/)_

```java
import java.util.*;

public class Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3 {
    public boolean hasAllCodes(String s, int k) {
        Set<String> seen = new HashSet<>();
        int target = 1 << k; // 2^k

        for (int i = 0; i <= s.length() - k; i++) {
            String substring = s.substring(i, i + k);
            seen.add(substring);
            if (seen.size() == target) {
                return true;
            }
        }

        return seen.size() == target;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1461_check_if_a_string_contains_all_binary_codes_of_size_k/java/Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1Test.java)
- [`Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1461_check_if_a_string_contains_all_binary_codes_of_size_k/java/Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach2Test.java)
- [`Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1461_check_if_a_string_contains_all_binary_codes_of_size_k/java/Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
