<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #38 — Count and Say

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#38** | 🟡 Medium | String | [`Solution0038_CountAndSay_Approach1.java`](./Solution0038_CountAndSay_Approach1.java) · [`Solution0038_CountAndSay_Approach2.java`](./Solution0038_CountAndSay_Approach2.java) · [`Solution0038_CountAndSay_Approach3.java`](./Solution0038_CountAndSay_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-and-say/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **count-and-say** sequence is a sequence of digit strings defined by the recursive formula:

  * `countAndSay(1) = "1"`
  * `countAndSay(n)` is the run-length encoding of `countAndSay(n - 1)`.



[Run-length encoding](http://en.wikipedia.org/wiki/Run-length_encoding) (RLE) is a string compression method that works by replacing each maximal group of consecutive identical characters with the concatenation of the length of the group followed by the character itself. For example, to compress the string `"3322251"` we replace `"33"` with `"23"`, replace `"222"` with `"32"`, replace `"5"` with `"15"`, and replace `"1"` with `"11"`. Thus the compressed string becomes `"23321511"`.

Given a positive integer `n`, return _the_`n^th` _element of the**count-and-say** sequence_.

**Example 1:**

**Input:** n = 4

**Output:** "1211"

**Explanation:**
    
    
    countAndSay(1) = "1"
    countAndSay(2) = RLE of "1" = "11"
    countAndSay(3) = RLE of "11" = "21"
    countAndSay(4) = RLE of "21" = "1211"
    

**Example 2:**

**Input:** n = 1

**Output:** "1"

**Explanation:**

This is the base case.

**Constraints:**

  * `1 <= n <= 30`



**Follow up:** Could you solve it iteratively?

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥 AOT VIDEO 🎥: COUNT TITANS!? TATAKAE⚔️ 2 Methods | Non-Anime & Anime Friendly 🔥 — [`Solution0038_CountAndSay_Approach1.java`](./Solution0038_CountAndSay_Approach1.java)

#### 📝 Explanation

> 👀🎥 Check this out for a complete walkthrough – problem, concept, code, complexity, and examples:🏃🏻‍♀️

---

**❓ **“What Do You See, Eren?”**

*(A Count and Say AOT-style Walkthrough)*

---

**🧠 **Problem in Real Words**

You're given a number `n`. Start with `"1"` and say what you *see* in the previous term — describe it using counts.

This is like building a secret Titan message — each one reveals the pattern of the last.

**🎭 **AOT-Style Explanation**

🧍‍♂️ **Levi**: *“Wait, you’re telling me ‘1211’ means one 1, one 2, and two 1s? That’s it? That’s the mission?”*

🧠 **Armin**: *“Yes. It’s called run-length encoding. But we make it fashion.”*

👀 **Jean**: *“So... just stare at numbers and talk about what you see? My grades finally make sense.”*

🪓 **Mikasa**: *“Observe. Count. Say it. No mercy.”*

👨🏻‍💻 **Erwin**: *“Each term *describes* the last. It’s strategy — but for numbers.”*

---

**🧮 **n-wise Breakdown (Visual Steps)**

---

**❓**How would Levi do this?**

➡️ *“Observe. Count each group. Say it out loud. Repeat `n` times.”*

---

**⚔️ **Strategy 1: Brute Yet Clean (Iterative)**

**🔍 **Intuition**

We build the sequence **one step at a time** by describing the previous term., just like how the **Survey Corps** builds a formation — line by line, calculating what's in front based on what they just saw.
No recursion. Just logic, and pure Eren Yeager "keep moving forward" energy.

**🧠 **Step-by-Step Plan**

1. Start with `res = "1"`
2. Loop `n-1` times
3. For each char group, count how many times it repeats
4. Add `count + char` to new string
5. Set `res = new_string`

**💻 Code**

**🧮 **Time & Space Complexity**

> Imagine each term in the sequence as a growing Titan army.
> At `n = 1`, we’ve got 1 Titan.
> At `n = 2`, 11 Titans.
> By `n = 5`, you’re already needing a full squad of Levi clones to manage the count.
> It doesn’t grow linearly — it’s almost like **the Rumbling**. Every step doubles the threat.

- **🕰️ Time Complexity:** `O(2^n)`
  Because every new term almost **doubles in length** (Term 30 is ~4.4K characters long!) — you loop `n` times and rebuild a string up to `2^n` long each time. So yes, it’s exponential — just like how fast Titans start showing up once Eren screams.

- **🧠 Space Complexity:** `O(2^n)`
  Since we only store one term at a time, but that one term can be as long as the entire **Shiganshina district** — space also blows up exponentially.

---

**🧩 **Strategy 2: Recursion**

**🔍 **Intuition**

**[Let recursion handle the “build-up” — we just describe the result of `countAndSay(n-1)`.]**
Why fight manually when you can **let recursion do the marching**?
This is like Zeke just screaming once and letting every previous generation of Titans rise up in order. You call `countAndSay(n)`, which awakens `countAndSay(n-1)`, which summons `countAndSay(n-2)`...
Until finally, the base case wakes up — the **Founding Titan** of strings: `"1"`.

**🔥 Anime Twist**

📢 **Zeke**: *“We’re going back to the past... to understand the future.”*
🧠 **Armin**: *“Let recursion guide us.”*

**💻 Code**

javascript []
var countAndSay = function(n) {
    if (n === 1) return "1";

    const prev = countAndSay(n - 1);
    let res = "", i = 0;

    while (i < prev.length) {
        let count = 1;
        while (i + 1 < prev.length && prev[i] === prev[i + 1]) {
            i++;
            count++;
        }
        res += count + prev[i];
        i++;
    }

    return res;
};
```

**🧮 **Time & Space Complexity**

- **🕰️ Time Complexity:** `O(2^n)`
  Even though recursion looks fancy, you still process each string of length `2^n`. So yeah, Zeke’s method is cool, but you still gotta face the full Rumbling.

- **🧠 Space Complexity:** `O(n + 2^n)`
  - `O(n)` for the recursive **call stack** (each generation of Titan rising)
  - `O(2^n)` for building the string at each level — because memory doesn’t scale with your screaming power.

> 🎤 “Recursion is elegant, but the Rumbling doesn’t care about elegance. It just keeps going.”

---

**🎬 **Final Wrap-Up (AOT Style)**

💥 **Eren**: *“Every term builds on the last. Just like us. We move forward — by counting and saying what we’ve seen.”*

🧼 **Levi**: *“Tch. If you mess this up, go clean the walls.”*

🧠 **Armin**: *“Simple logic. Deep recursion. Just like war strategies.”*

---

**KEEP CODING! ⚔️💥**

**PLEASE UPVOTE! 💪🏻🔥**

_Explanation source: [original post](https://leetcode.com/problems/count-and-say/solutions/6661708/)_

```java
import java.util.*;

public class Solution0038_CountAndSay_Approach1 {
    public String countAndSay(int n) {
        String res = "1";
        for (int i = 1; i < n; i++) {
            StringBuilder temp = new StringBuilder();
            int count = 1;
            for (int j = 1; j < res.length(); j++) {
                if (res.charAt(j) == res.charAt(j - 1)) {
                    count++;
                } else {
                    temp.append(count).append(res.charAt(j - 1));
                    count = 1;
                }
            }
            temp.append(count).append(res.charAt(res.length() - 1));
            res = temp.toString();
        }
        return res;
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯%🎯 | 2 : Approach For loop & REC|✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PY | DART — [`Solution0038_CountAndSay_Approach2.java`](./Solution0038_CountAndSay_Approach2.java)

#### 📝 Explanation

---
---

-----

Approach 1 (For Loop)
---
-----

**💡 Intuition**

The *Count and Say* sequence is a recursive sequence of digit strings where each term describes the previous one.
The base case is `"1"`, and from there, each new string is constructed by reading off the digits of the previous string, counting the number of digits in groups of the same digit.

For example:
- `1` → one 1 → `"11"`
- `11` → two 1s → `"21"`
- `21` → one 2, then one 1 → `"1211"`
- and so on...

This resembles a **run-length encoding** strategy applied recursively.

---

**🛠️ Approach**

1. Start from the base case: `"1"`.
2. Iterate `n - 1` times:
   - In each iteration, build the new string by reading and encoding the current string.
3. To construct the next string:
   - Count consecutive occurrences of the same digit.
   - Append `<count><digit>` to the result.
4. Repeat until the nth term is generated.

---

**⏱️ Complexity**

- **Time Complexity**:
  $$O(2^n)$$
  This is because each term approximately doubles in size compared to the previous term (though not exactly). Therefore, constructing each term takes time proportional to its length, and the final term is roughly of length \( O(2^n) \).

- **Space Complexity**:
  $$O(2^n)$$
  For the same reason: we store and build a string that grows exponentially.

---

**✅ Code Implementations**

----

----

**Approach (recursion)**

---
Here’s a complete, well-structured explanation for the recursive version of the **Count and Say** problem, including the **intuition**, **approach**, **complexity**, and **Dart** implementation you've provided.

---

**💡 Intuition**

The problem is asking us to generate the *n-th term* in the Count and Say sequence. Each term describes the previous term by counting consecutive digits. This naturally hints at a **recursive solution**, where each term depends directly on the term before it.

The base case is `"1"`, and each subsequent term is a "verbal description" of the digits in the previous term. This makes recursion a good fit since you can build from the base case up to the desired term.

---

**🛠️ Approach**

**Step-by-step**

1. **Base Case**:
   If `n == 1`, return `"1"`.

2. **Recursive Call**:
   Recursively get the `(n-1)`th term.

3. **Run-Length Encoding (RLE)**:
   Use a helper function to process the string and count consecutive occurrences of each digit. Append the count and digit to build the current term.

4. **Return Result**:
   Return the encoded string as the n-th term.

**RLE Logic in Detail**

- Traverse the input string `s`.
- Keep track of a group of identical digits.
- When the digit changes, append the count and digit to the result.
- At the end, append the final group.

---

**⏱️ Complexity**

- **Time Complexity**:
  $$O(2^n)$$
  Because each string approximately doubles in size from the previous term, and we compute RLE for each one recursively, the total time is exponential in `n`.

- **Space Complexity**:
  $$O(2^n)$$
  Due to recursive call stack and the exponential growth in string size, space also grows exponentially.

---

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-and-say/solutions/6662478/)_

```java
import java.util.*;

public class Solution0038_CountAndSay_Approach2 {
    public String countAndSay(int n) {
        String result = "1";
        for (int i = 1; i < n; i++) {
            result = describe(result);
        }
        return result;
    }

    private String describe(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(count).append(s.charAt(i - 1));
                count = 1;
            }
        }

        sb.append(count).append(s.charAt(s.length() - 1));
        return sb.toString();
    }
}
```

### 💡 Approach 3: 🔝 100% Time & Space Efficient | Count and Say Problem 💡 — [`Solution0038_CountAndSay_Approach3.java`](./Solution0038_CountAndSay_Approach3.java)

#### 📝 Explanation

**📌 Intuition**

The problem is about generating the **"Count and Say"** sequence. Starting from `"1"`, each term is formed by reading the previous term out loud — counting **consecutive** digits and then saying the digit.
For example:
- "1" is read as **"one 1"** → "11"
- "11" is read as **"two 1s"** → "21"
- "21" is read as **"one 2, then one 1"** → "1211"

So the idea is to repeatedly process the previous term to generate the next one 🔁.

---

**🧠 Approach**

We use **recursion** to go from the 1st term to the nth term.
Here's how it works:
1. Start with `res = "1"` (base case).
2. Use a helper function to build the sequence up to the nth term.
3. For each term:
   - Traverse the string.
   - Count how many times a digit repeats consecutively 👀.
   - Append the count and the digit to the result string 🧩.
4. Recursively call the helper until we've reached term `n`.

The helper updates the `res` string in-place at each step to build the next term.

---

**⏱️ Complexity**

- **Time complexity:**
  $$O(n \cdot m)$$
  Where \(n\) is the number of terms to generate and \(m\) is the average length of the strings. The length of the string grows roughly by 1.3x each time, so it's not constant.

- **Space complexity:**
  $$O(m)$$
  Since we only store two strings at each recursive call — the current and the previous term.

---

---

**💻 Code**

---

_Explanation source: [original post](https://leetcode.com/problems/count-and-say/solutions/6661768/)_

```java
import java.util.*;

public class Solution0038_CountAndSay_Approach3 {
    public String countAndSay(int n) {
        String res = "1";
        for (int i = 1; i < n; i++) {
            res = buildNext(res);
        }
        return res;
    }

    private String buildNext(String s) {
        StringBuilder result = new StringBuilder();
        int count = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                result.append(count).append(s.charAt(i - 1));
                count = 1;
            }
        }
        result.append(count).append(s.charAt(s.length() - 1));
        return result.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0038_CountAndSay_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0038_count_and_say/java/Solution0038_CountAndSay_Approach1Test.java)
- [`Solution0038_CountAndSay_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0038_count_and_say/java/Solution0038_CountAndSay_Approach2Test.java)
- [`Solution0038_CountAndSay_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0038_count_and_say/java/Solution0038_CountAndSay_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
