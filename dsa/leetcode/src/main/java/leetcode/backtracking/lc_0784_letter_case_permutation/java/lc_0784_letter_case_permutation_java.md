<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #784 — Letter Case Permutation

### *Backtracking · String, Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#784** | 🟡 Medium | String, Backtracking, Bit Manipulation | [`Solution0784_LetterCasePermutation.java`](./Solution0784_LetterCasePermutation.java) | [Open Problem](https://leetcode.com/problems/letter-case-permutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, you can transform every letter individually to be lowercase or uppercase to create another string.

Return _a list of all possible strings we could create_. Return the output in **any order**.

**Example 1:**
    
    
    **Input:** s = "a1b2"
    **Output:** ["a1b2","a1B2","A1b2","A1B2"]
    

**Example 2:**
    
    
    **Input:** s = "3z4"
    **Output:** ["3z4","3Z4"]
    

**Constraints:**

  * `1 <= s.length <= 12`
  * `s` consists of lowercase English letters, uppercase English letters, and digits.

---

## ☕ Java Solutions

### 💡 Approach 1: 💯✅Understanding The Recursion Logic✅🚀& Problem pattern🔥✔| JAVA 🍵| PYTHON🐍 | C++ ©| JAVASCRIPT✔ — [`Solution0784_LetterCasePermutation.java`](./Solution0784_LetterCasePermutation.java)

#### 📝 Explanation

**🔍 **Problem Pattern**

This is a **combinatorial backtracking 🧩** problem where each 🅰️ character in the input string triggers a branching factor of 2️⃣ (🔡 lowercase or 🔠 uppercase), while numeric characters 🔢 remain fixed 🔒. The goal 🎯 is to generate all possible letter case permutations 🔁 of the entire string ✨, exploring every variation and ensuring all combinations are included.

---

**💡 **Intuition**

Each 🅰️ has exactly 2️⃣ choices: 🔡 lowercase or 🔠 uppercase. Numbers 🔢 don’t change 🔒 and are used as-is. By recursively 🔁 and intelligently exploring both case options for letters and maintaining 1️⃣ fixed path for digits, we can efficiently ⚡ cover the full permutation space.

---

**🧠 **Explanation**

* 🔀 **Branching**: When encountering letters 🔤, split ➗ into 2 paths — one 🔡 lowercase, the other 🔠 uppercase.
* 🔢 **Digits**: Do not branch ❌. Just added ➕ to all ongoing paths.
* 🔁 **Backtracking**: We build possible permutations 📜 one character at a time, then backtrack ↩️ to explore alternative paths 🧭.

---

**🛠️ **Approach**

1. 🔁 **Recursive Backtracking** 🔙:

   * Begin with `output = ""` 🆕
   * For every character in `input` 📥:

     * If it’s a digit 🔢 ➡️ append and move ➡️
     * If it’s a letter 🔠🔡 ➡️ branch both ways
   * When `input == ""` ➡️ Save current `output` to results 📦

---

**❓ **Why Recursion?**

* ✅ Recursion naturally breaks the problem into subproblems 📦🪜
* 🧮 State is implicitly managed by the function stack 📚
* 🔁 Enables elegant traversal of all possibilities 🌐

---

**⏱️ **Complexity**

* 🕒 **Time**: $O(n \times 2^k)$, where `n` = length of string 📏, `k` = number of letters 🔤 that branch.
* 💾 **Space**: $O(n \times 2^k)$ to hold permutations 🧠 + $O(n)$ for the recursion stack 🪜

---

**🧱 **Base Case**

If `input.length() == 0` 🅾️ ➡️ add `output` to final result list 📋✔️

---

**✅ **Feasibility Check**

* All paths are valid ✅
* No pruning ✂️ necessary — every combination is legal and meaningful 🎯

---

**💻 **Code**

---

**🔄 **Recursive Breakdown**

1. 🟢 **Start**: `output = ""`, `input = "a1b2"`
2. `'a'` ➡️ two branches 🌱 — "a" 🔡 & "A" 🔠
3. `'1'` ➕ to both paths ➡️ "a1", "A1"
4. `'b'` splits again 🔁 ➗ ➡️ "a1b", "a1B", "A1b", "A1B"
5. `'2'` ➕ to all branches, resulting in 4️⃣ final outcomes ✅

---

**🧪 **Step-by-Step Example**

**Input**: `s = "a1b2"`

| 🔢 Step | ✍️ Output Path |
| ------- | -------------- |
| 1️⃣     | a1b2           |
| 2️⃣     | a1B2           |
| 3️⃣     | A1b2           |
| 4️⃣     | A1B2           |

✅ **Final Result**: `['a1b2', 'a1B2', 'A1b2', 'A1B2']`

---

**💎 **Key Insights**

* 🔤 **Letters** ➡️ double the combinations (×2️⃣)
* 🔢 **Digits** ➡️ no branching ❌
* 🔁 **Recursive logic** gives complete coverage 🧭
* 🔐 Useful where exhaustive testing is vital ⚙️

---

**🌍 **Real-World Application**

Imagine testing 🧪 a form field on a website 🌐 where the user can input values like `"A1b2"`. You may need to validate or normalize every possible variation of capitalization 🔄 for security, matching, or DB 🔐 indexing.

It’s also incredibly valuable in automation 🤖, fuzz testing 🧪, case-insensitive matching 🔍, and more — ensuring thorough 🔎 coverage and robust reliability 💪.

---
> Feel free to comment if you guys are having any doubts or problems

---

**⬆️UpVote Please👍**

---

_Explanation source: [original post](https://leetcode.com/problems/letter-case-permutation/solutions/6737630/)_

```java
import java.util.*;

public class Solution0784_LetterCasePermutation {
    public List<String> letterCasePermutation(String s) {
        List<String> result = new ArrayList<>();
        backtrack("", s, result);
        return result;
    }

    private void backtrack(String output, String input, List<String> result) {
        if (input.isEmpty()) {
            result.add(output);
            return;
        }
        char c = input.charAt(0);
        String remaining = input.substring(1);
        if (Character.isDigit(c)) {
            backtrack(output + c, remaining, result);
        } else {
            backtrack(output + Character.toLowerCase(c), remaining, result);
            backtrack(output + Character.toUpperCase(c), remaining, result);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0784_LetterCasePermutationTest.java`](../../../../../../test/java/leetcode/backtracking/lc_0784_letter_case_permutation/java/Solution0784_LetterCasePermutationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
