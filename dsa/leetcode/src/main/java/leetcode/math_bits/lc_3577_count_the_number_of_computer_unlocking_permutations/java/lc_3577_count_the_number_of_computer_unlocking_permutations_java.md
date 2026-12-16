<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3577 — Count the Number of Computer Unlocking Permutations

### *Bit Manipulation & Math · Array, Math, Brainteaser, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3577** | 🟡 Medium | Array, Math, Brainteaser, Combinatorics | [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1.java`](./Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1.java) · [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2.java`](./Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2.java) · [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3.java`](./Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-computer-unlocking-permutations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `complexity` of length `n`.

There are `n` **locked** computers in a room with labels from 0 to `n - 1`, each with its own **unique** password. The password of the computer `i` has a complexity `complexity[i]`.

The password for the computer labeled 0 is **already** decrypted and serves as the root. All other computers must be unlocked using it or another previously unlocked computer, following this information:

  * You can decrypt the password for the computer `i` using the password for computer `j`, where `j` is **any** integer less than `i` with a lower complexity. (i.e. `j < i` and `complexity[j] < complexity[i]`)
  * To decrypt the password for computer `i`, you must have already unlocked a computer `j` such that `j < i` and `complexity[j] < complexity[i]`.



Find the number of permutations of `[0, 1, 2, ..., (n - 1)]` that represent a valid order in which the computers can be unlocked, starting from computer 0 as the only initially unlocked one.

Since the answer may be large, return it **modulo** 10^9 + 7.

**Note** that the password for the computer **with label** 0 is decrypted, and _not_ the computer with the first position in the permutation.

**Example 1:**

**Input:** complexity = [1,2,3]

**Output:** 2

**Explanation:**

The valid permutations are:

  * [0, 1, 2] 
    * Unlock computer 0 first with root password.
    * Unlock computer 1 with password of computer 0 since `complexity[0] < complexity[1]`.
    * Unlock computer 2 with password of computer 1 since `complexity[1] < complexity[2]`.
  * [0, 2, 1] 
    * Unlock computer 0 first with root password.
    * Unlock computer 2 with password of computer 0 since `complexity[0] < complexity[2]`.
    * Unlock computer 1 with password of computer 0 since `complexity[0] < complexity[1]`.



**Example 2:**

**Input:** complexity = [3,3,3,4,4,4]

**Output:** 0

**Explanation:**

There are no possible permutations which can unlock all computers.

**Constraints:**

  * `2 <= complexity.length <= 10^5`
  * `1 <= complexity[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1.java`](./Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1.java)

```java
import java.util.*;

public class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1 {

    public int countPermutations(int[] complexity) {
        int n = complexity.length;
        for (int i = 1; i < n; i++) {
            if (complexity[i] <= complexity[0]) {
                return 0;
            }
        }

        int ans = 1;
        int mod = 1000000007;
        for (int i = 2; i < n; i++) {
            ans = (int) (((long) ans * i) % mod);
        }
        return ans;
    }
}
```

### 💡 Approach 2: ✅ MOST OPTIMAL ✅ ⚡EXPLAINED⚡ — [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2.java`](./Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2.java)

```java
import java.util.*;

public class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2 {
    static final int MOD = 1_000_000_007;

    public int countPermutations(int[] comp) {
        int n = comp.length;
        int first = comp[0];

        // Check that first is the unique minimum
        for (int i = 1; i < n; i++) {
            if (comp[i] <= first) return 0;
        }

        // Compute factorial (n-1)!
        long fact = 1;
        for (int i = 2; i < n; i++) {
            fact = (fact * i) % MOD;
        }

        return (int) fact;
    }
}
```

### 💡 Approach 3: Optimal Appracoh || easy Solution || c++|| java|| python || explantion with example || Beats 100% — [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3.java`](./Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3.java)

#### 📝 Explanation

**Count Valid Permutations -**

**🔍 Problem Statement**

You are given an array `complexity` of size `n`.

There are `n` locked computers labeled from `0` to `n - 1`. Each computer has its own unique password, with the password complexity given in the array.

* Computer 0's password is already decrypted.
* To unlock computer `i`, you must find a previously unlocked computer `j` such that:

  * `j < i`
  * `complexity[j] < complexity[i]`

You need to find the number of **valid permutations** of `[0, 1, 2, ..., n-1]` that represent a possible order to unlock the computers starting from computer 0.

Return the count modulo `10^9 + 7`.

---

**📆 Easier Explanation**

You want to unlock all computers in a valid order. Start from computer 0. Then, for every next computer `i`, you must choose one that can be unlocked using some computer before it that has lower complexity.

We count how many such full permutations (orderings) exist.

---

**💡 Intuition**

To have a valid permutation:

1. The first element **must be** the smallest.
2. This smallest value **must occur only once** in the array.

Why?

* If the smallest number is not at the front, then it's invalid.
* If there are **multiple occurrences** of the smallest number, then some permutation will place another occurrence at a later index — which violates uniqueness.

Once validated, the rest of the `n - 1` elements can appear in **any order**. So, total valid permutations = **(n - 1)!**

---

**💪  Code**

---

**🧰 Example**

---

**📊 Time & Space Complexity**

* **Time:** O(N) – one pass to check constraints, another for factorial
* **Space:** O(1) – constant extra space

---

**🔝 Summary**

* Simple constraint validation followed by factorial computation.
* Fast and efficient approach.
* Great example of **greedy validation + math**!

**🙌 Found this helpful?**

**Give it an upvote!**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-computer-unlocking-permutations/solutions/6821859/)_

```java
import java.util.*;

public class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3 {
    public int countPermutations(int[] nums) {
        int MOD = (int)1e9 + 7;
        int n = nums.length;
        int mini = Integer.MAX_VALUE;
        for (int num : nums) {
            mini = Math.min(mini, num);
        }

        if (nums[0] != mini) return 0;

        int cnt = 0;
        for (int num : nums) {
            if (num == mini) cnt++;
            if (cnt > 1) return 0;
        }

        long ans = 1;
        for (int i = 1; i < n; i++) {
            ans = (ans * i) % MOD;
        }

        return (int)ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3577_count_the_number_of_computer_unlocking_permutations/java/Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1Test.java)
- [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3577_count_the_number_of_computer_unlocking_permutations/java/Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2Test.java)
- [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3577_count_the_number_of_computer_unlocking_permutations/java/Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
