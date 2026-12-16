<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #761 — Special Binary String

### *Strings · String, Divide and Conquer, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#761** | 🔴 Hard | String, Divide and Conquer, Sorting | [`Solution0761_SpecialBinaryString_Approach1.java`](./Solution0761_SpecialBinaryString_Approach1.java) · [`Solution0761_SpecialBinaryString_Approach2.java`](./Solution0761_SpecialBinaryString_Approach2.java) · [`Solution0761_SpecialBinaryString_Approach3.java`](./Solution0761_SpecialBinaryString_Approach3.java) | [Open Problem](https://leetcode.com/problems/special-binary-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

**Special binary strings** are binary strings with the following two properties:

  * The number of `0`'s is equal to the number of `1`'s.
  * Every prefix of the binary string has at least as many `1`'s as `0`'s.



You are given a **special binary** string `s`.

A move consists of choosing two consecutive, non-empty, special substrings of `s`, and swapping them. Two strings are consecutive if the last character of the first string is exactly one index before the first character of the second string.

Return _the lexicographically largest resulting string possible after applying the mentioned operations on the string_.

**Example 1:**
    
    
    **Input:** s = "11011000"
    **Output:** "11100100"
    **Explanation:** The strings "10" [occuring at s[1]] and "1100" [at s[3]] are swapped.
    This is the lexicographically largest string possible after some number of swaps.
    

**Example 2:**
    
    
    **Input:** s = "10"
    **Output:** "10"
    

**Constraints:**

  * `1 <= s.length <= 50`
  * `s[i]` is either `'0'` or `'1'`.
  * `s` is a special binary string.

---

## ☕ Java Solutions

### 💡 Approach 1: Recursive Divide & Conquer | Sort Balanced Chunks | O(n²logn) | Java, C++, Python — [`Solution0761_SpecialBinaryString_Approach1.java`](./Solution0761_SpecialBinaryString_Approach1.java)

#### 📝 Explanation

**Intuition**

A special binary string has equal 1s and 0s with the property that any prefix has more or equal 1s than 0s. The key insight: we can recursively find "special" substrings (balanced chunks), make each chunk largest recursively, then sort these chunks in descending order to get the overall largest arrangement.

**Approach**

**The Strategy**

**Step 1: Find balanced special substrings**
- Use a counter: increment for '1', decrement for '0'
- When counter hits 0, we've found a complete balanced chunk
- This chunk can be treated independently

**Step 2: Recursively process each chunk**
- Extract the inner content (remove outer '1' and '0')
- Recursively make the inner part largest
- Wrap result back with '1' and '0'

**Step 3: Sort chunks in descending order**
- Larger lexicographic chunks should come first
- Join all sorted chunks to form the result

**Step 4: Base case**
- Empty or single-level strings return as-is

**Visual Representation**

**Example Walkthrough**

**How the Algorithm Actually Works**

**Why Sorting Works**

**Recursive Structure**

**Complexity**

- Time complexity: $$O(n^2 \log n)$$
  - Finding chunks: O(n) per level
  - Sorting chunks: O(k log k) where k ≤ n
  - Recursion depth: O(n) in worst case
  - String operations (substring, join): O(n)
  - Overall: O(n² log n) worst case

- Space complexity: $$O(n^2)$$
  - Recursion stack depth: O(n)
  - Storing substrings at each level: O(n)
  - Total across all recursive calls: O(n²)

**Step-by-Step Execution**

_Explanation source: [original post](https://leetcode.com/problems/special-binary-string/solutions/7593016/)_

```java
import java.util.*;

public class Solution0761_SpecialBinaryString_Approach1 {
    public String makeLargestSpecial(String s) {
        int count = 0, i = 0;
        List<String> res = new ArrayList<>();
        
        for (int j = 0; j < s.length(); j++) {
            // Track balance: +1 for '1', -1 for '0'
            if (s.charAt(j) == '1') count++;
            else count--;
            
            // Found a balanced chunk when count returns to 0
            if (count == 0) {
                // Recursively maximize inner part, wrap with 1...0
                res.add('1' + makeLargestSpecial(s.substring(i + 1, j)) + '0');
                i = j + 1; // Move to next potential chunk
            }
        }
        
        // Sort chunks in descending order for largest arrangement
        Collections.sort(res, Collections.reverseOrder());
        return String.join("", res);
    }
}
```

### 💡 Approach 2: Beats 100% | Recursive Greedy Strategy for Largest Special String — [`Solution0761_SpecialBinaryString_Approach2.java`](./Solution0761_SpecialBinaryString_Approach2.java)

```java
import java.util.*;

public class Solution0761_SpecialBinaryString_Approach2 {
    public String makeLargestSpecial(String s) {
        int cnt =0;
        List<String> list = new LinkedList<>();
        int j=0;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='1')
                cnt++;
            else cnt--;
            if(cnt==0)
            {
                list.add('1'+makeLargestSpecial(s.substring(j+1,i))+'0');
                j= i+1;
            }
        }
        Collections.sort(list,Collections.reverseOrder());
        return String.join("",list);
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0761_SpecialBinaryString_Approach3.java`](./Solution0761_SpecialBinaryString_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We are given a **special binary string** — that means two things: the number of `0`s equals the number of `1`s, and in every prefix there are at least as many `1`s as `0`s. Our goal is to repeatedly swap **two consecutive non‑empty special substrings** (they must be adjacent and each must itself be a special string) to obtain the **lexicographically largest** possible result.

**Key Insight:**
At first glance it looks like we might need to try all possible swaps, but the structure is actually recursive. Any special string can be written as `1 <inner> 0`, where `<inner>` is itself a concatenation of special strings. By swapping those inner pieces in descending lexicographic order, we get the largest possible string. This is exactly what the code does — it recursively processes the inside, sorts the pieces, and puts them back together.

---

Think of it like a set of nesting dolls. The outermost doll is `1 ... 0`. Inside it, there may be several smaller dolls placed side by side. To make the whole arrangement as "big" as possible, we rearrange those inner dolls from largest to smallest (lexicographically). Then we repeat the same logic inside each doll that isn't just a simple `10`.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Whole string is `1` + `101100` + `0` (because it's special).
- Inside `101100` we split by balance: `"10"` and `"1100"`.
- Process `"10"` (base case) → `"10"`. Process `"1100"` → inside it is `"10"` → `"1100"`.
- Sort the two inner strings: `"1100"` > `"10"` → new inner = `"1100" + "10"` = `"110010"`.
- Put back into outer shell: `"1" + "110010" + "0"` = `"11100100"`.

**💠 **Example 2**

**Analysis:** Already minimal special string, no swaps possible.

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: BASE CASE</span>**

**What's happening here:**
- If the string has exactly two characters, it must be `"10"` (since it's special). There is nothing to rearrange, so we return it as is.
- This also acts as the stopping condition for recursion: when we reach a simple `"10"`, we stop going deeper.

---

**<span style="color:#1E90FF">STEP 2: SPLIT INTO CONSECUTIVE SPECIAL SUBSTRINGS</span>**

**What's happening here:**
- We walk through the string with a `balance` counter: `+1` for `'1'`, `-1` for `'0'`.
- Whenever `balance` returns to `0`, we have found a special substring starting at `index` and ending at `i`.
- This substring itself is of the form `1 <inner> 0` because it's special.
- We then **recursively** process its interior (`inner`) – that interior may itself consist of several special substrings, and the recursion will sort them.
- After recursion, we rebuild the whole piece as `"1" + processed + "0"` and add it to the list.
- We move `index` to `i+1` to look for the next piece.

**Why this works:**
By splitting on every `balance == 0`, we separate the top‑level special substrings that are next to each other. For example, in `"101100"`, we get `"10"` and `"1100"`. Then inside `"1100"`, the recursion will again split (if needed) and sort its interior.

---

**<span style="color:#1E90FF">STEP 3: SORT AND GLUE</span>**

**What's happening here:**
- After we have processed all top‑level pieces (each already internally maximized by recursion), we sort them in **descending order**.
- Why descending? Because we want the lexicographically largest overall string. Putting the biggest pieces earlier yields a larger result.
- Finally we concatenate them and return.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **in-memory db**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/special-binary-string/solutions/7593755/)_

```java
import java.util.*;

public class Solution0761_SpecialBinaryString_Approach3 {
    public String makeLargestSpecial(String s) {
        int n = s.length();
        if (n == 2) {
            return s;               // → "10" is the only special string of length 2
        }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0761_SpecialBinaryString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0761_special_binary_string/java/Solution0761_SpecialBinaryString_Approach1Test.java)
- [`Solution0761_SpecialBinaryString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0761_special_binary_string/java/Solution0761_SpecialBinaryString_Approach2Test.java)
- [`Solution0761_SpecialBinaryString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0761_special_binary_string/java/Solution0761_SpecialBinaryString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
