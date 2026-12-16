<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2839 — Check if Strings Can be Made Equal With Operations I

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2839** | 🟢 Easy | String | [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1.java`](./Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1.java) · [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2.java`](./Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2.java) · [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3.java`](./Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s1` and `s2`, both of length `4`, consisting of **lowercase** English letters.

You can apply the following operation on any of the two strings **any** number of times:

  * Choose any two indices `i` and `j` such that `j - i = 2`, then **swap** the two characters at those indices in the string.



Return `true` _if you can make the strings_`s1` _and_`s2` _equal, and_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** s1 = "abcd", s2 = "cdab"
    **Output:** true
    **Explanation:** We can do the following operations on s1:
    - Choose the indices i = 0, j = 2. The resulting string is s1 = "cbad".
    - Choose the indices i = 1, j = 3. The resulting string is s1 = "cdab" = s2.
    

**Example 2:**
    
    
    **Input:** s1 = "abcd", s2 = "dacb"
    **Output:** false
    **Explanation:** It is not possible to make the two strings equal.
    

**Constraints:**

  * `s1.length == s2.length == 4`
  * `s1` and `s2` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1.java`](./Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1.java)

```java
import java.util.*;

public class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1 {

    public boolean canBeEqual(String s1, String s2) {
        if (s1.equals(s2)) {
            return true;
        } else if (
            s1.charAt(0) == s2.charAt(2) &&
            s1.charAt(2) == s2.charAt(0) &&
            s1.charAt(1) == s2.charAt(3) &&
            s1.charAt(3) == s2.charAt(1)
        ) {
            return true;
        } else if (
            s1.charAt(0) == s2.charAt(0) &&
            s1.charAt(2) == s2.charAt(2) &&
            s1.charAt(1) == s2.charAt(3) &&
            s1.charAt(3) == s2.charAt(1)
        ) {
            return true;
        } else if (
            s1.charAt(1) == s2.charAt(1) &&
            s1.charAt(3) == s2.charAt(3) &&
            s1.charAt(0) == s2.charAt(2) &&
            s1.charAt(2) == s2.charAt(0)
        ) {
            return true;
        }
        return false;
    }
}
```

### 💡 Approach 2: 【Video】Even group and Odd group — [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2.java`](./Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2.java)

#### 📝 Explanation

**Intuition**

Creating an even group and an odd group.

---

**[⭐️ 2839. Check if Strings Can be Made Equal With Operations I video is available from here](https://youtu.be/jihhD6vmJyA)**

---

**Approach**

**Problem Overview**

We are given two strings, `s1` and `s2`, each of length 4. We are allowed to perform the following operation any number of times:

> Swap two characters that are exactly 2 indices apart.

This means:

* You can swap index **0 and 2**
* You can swap index **1 and 3**

Additionally, this operation can be applied independently to both `s1` and `s2`.

**Goal**

Determine whether it is possible to make `s1` equal to `s2` using these operations.

---

**Key Intuition**

To solve this problem efficiently, we need to understand how the allowed swaps behave.

Consider the indices:

The allowed swaps are:

* (0 ↔ 2)
* (1 ↔ 3)

Now, notice something important:

* You **cannot** swap 0 and 1
* You **cannot** swap 0 and 3
* You **cannot** swap 1 and 2

**Critical Insight**

The indices naturally form two independent groups:

* **Even indices:** (0, 2)
* **Odd indices:** (1, 3)

Characters in these groups can only move within their own group.

> A character at an even index can never move to an odd index, and vice versa.

This separation is the key to solving the problem.

---

**Deriving the Solution**

Now that we understand the grouping, let’s think about what is required for `s1` and `s2` to become equal.

**Step 1: Even Indices**

The characters at indices (0, 2) can be rearranged freely within that group.

So, for both strings:

* Extract characters at even indices
* Check if they contain the same characters

**Step 2: Odd Indices**

Do the same for indices (1, 3).

**Final Condition**

We can make the strings equal if and only if:

> The even-index characters match, AND the odd-index characters match.

---

**Example Walkthrough**

**Example 1**

* Even indices: `"ac"` vs `"ca"` → match ✅
* Odd indices: `"bd"` vs `"db"` → match ✅

**Result: True**

---

**Example 2**

* Even indices: `"ac"` vs `"ca"` → match ✅
* Odd indices: `"bd"` vs `"ba"` → mismatch ❌

**Result: False**

In this case, no amount of swapping can fix the mismatch in the odd group.

---

**Time and Space Complexity**

**Time Complexity**

The input size is fixed (length = 4), so all operations are constant.

> **Time Complexity: O(1)**

If the string length were `n`, it would become:

> **O(n log n)** due to sorting

---

**Space Complexity**

We create small slices and sorted lists of constant size.

> **Space Complexity: O(1)**

---

**Conclusion**

The key to this problem is recognizing that:

* Even indices and odd indices form independent groups
* Characters cannot move between these groups
* We only need to compare the characters within each group

Once you see this pattern, the solution becomes simple and elegant.

---

**Final Thoughts**

This “grouping” idea appears in many string and array problems. Learning to identify these patterns can significantly improve your problem-solving skills in coding interviews.

If you found this helpful, consider practicing similar problems to reinforce the concept.

**[⭐️ 242. Valid Anagram video is available from here](https://youtu.be/UR9geRGBvhk)**

_Explanation source: [original post](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/solutions/7714778/)_

```java
import java.util.*;

public class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2 {
    public boolean canBeEqual(String s1, String s2) {
        char[] even1 = new char[]{s1.charAt(0), s1.charAt(2)};
        char[] even2 = new char[]{s2.charAt(0), s2.charAt(2)};
        
        char[] odd1 = new char[]{s1.charAt(1), s1.charAt(3)};
        char[] odd2 = new char[]{s2.charAt(1), s2.charAt(3)};
        
        Arrays.sort(even1);
        Arrays.sort(even2);
        Arrays.sort(odd1);
        Arrays.sort(odd2);
        
        return Arrays.equals(even1, even2) &&
               Arrays.equals(odd1, odd2);        
    }
}
```

### 💡 Approach 3: ✔️ You don't understand? You'll understand NOW! ✔️ — [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3.java`](./Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**The Essence of the Problem**

We have two strings, each exactly **4** characters long. The only allowed operation is swapping characters at positions that are exactly **2 apart** — so indices `(0,2)` or `(1,3)`. You can do this any number of times on either string. The question: can you make the two strings identical?

**Key Insight:** The operation splits the string into two independent groups. Characters at even indices (`0` and `2`) can only swap with each other. Characters at odd indices (`1` and `3`) can only swap with each other. There is no way to move a character from an even position to an odd position, or vice versa.

So the problem reduces to a simple check:
- The multiset of characters at even positions in `s1` must equal the multiset of characters at even positions in `s2`.
- The multiset of characters at odd positions in `s1` must equal the multiset of characters at odd positions in `s2`.

If both conditions hold → `true`, otherwise `false`. No actual swaps need to be simulated — just compare after sorting.

Think of it like two separate shelves: the top shelf (even indices) holds two books, the bottom shelf (odd indices) holds two books. You can rearrange books on each shelf freely, but you can never move a book from the top shelf to the bottom shelf. So to make two bookcases identical, each shelf must contain the same set of books.

---

**Examples of Work**

**◼️ Example 1**

- Even positions (0,2): `s1` → `'a','c'` ; `s2` → `'c','a'` → after sorting both are `{'a','c'}` ✅
- Odd positions (1,3): `s1` → `'b','d'` ; `s2` → `'d','b'` → after sorting both are `{'b','d'}` ✅
**Output:** `true`

**◼️ Example 2**

- Even positions: `s1` → `{'a','c'}` ; `s2` → `{'d','c'}` → `{'a','c'}` ≠ `{'c','d'}` ❌
**Output:** `false`

**◼️ Example 3 (additional)**

- Even: `s1` → `{'a','b'}` ; `s2` → `{'a','a'}` → `{'a','b'}` ≠ `{'a','a'}` ❌
**Output:** `false`

---

**Line‑by‑Line Explanation of the Code**

**Step 1: Extract the two groups**

- We create two small arrays of length 2: `even1` holds characters from `s1` at indices 0 and 2 (the even positions).
- `even2` does the same for `s2`.
- Using `char[]` is efficient and simple because we know the exact size.

- Similarly, `odd1` and `odd2` hold the characters from indices 1 and 3 (the odd positions).

> **Why this works:** The operation never mixes even and odd indices. So the only way to make the strings equal is if the even‑index characters of `s1` can be rearranged to match those of `s2`, and the same for odd indices.

---

**Step 2: Sort each group**

- Sorting transforms the array into a canonical order. Now `{'a','c'}` and `{'c','a'}` both become `{'a','c'}`.
- This allows us to compare multisets without caring about original order.

- Same for the odd‑position groups.

> **Why sort?** Because the operation allows arbitrary swaps *within* each group, the actual order inside the group does not matter. Sorting gives us a quick way to check if the two groups contain exactly the same characters.

---

**Step 3: Compare and return**

- `Arrays.equals` compares the sorted arrays element by element.
- If both pairs of arrays are identical, then `s1` can be transformed into `s2` (and vice versa).
- If any pair differs → impossible → `false`.

---

---

_Explanation source: [original post](https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-i/solutions/7713563/)_

```java
import java.util.*;

public class Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3 {
    public boolean canBeEqual(String s1, String s2) {
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2839_check_if_strings_can_be_made_equal_with_operations_i/java/Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach1Test.java)
- [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2839_check_if_strings_can_be_made_equal_with_operations_i/java/Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach2Test.java)
- [`Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2839_check_if_strings_can_be_made_equal_with_operations_i/java/Solution2839_CheckIfStringsCanBeMadeEqualWithOperationsI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
