<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #481 — Magical String

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#481** | 🟡 Medium | Two Pointers, String | [`Solution0481_MagicalString_Approach1.java`](./Solution0481_MagicalString_Approach1.java) · [`Solution0481_MagicalString_Approach2.java`](./Solution0481_MagicalString_Approach2.java) | [Open Problem](https://leetcode.com/problems/magical-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A magical string `s` consists of only `'1'` and `'2'` and obeys the following rule:

  * Concatenating the sequence of lengths of its consecutive groups of identical characters `'1'` and `'2'` generates the string `s` itself.



The first few elements of `s` is `s = "1221121221221121122……"`. If we group the consecutive `1`'s and `2`'s in `s`, it will be `"1 22 11 2 1 22 1 22 11 2 11 22 ......"` and counting the occurrences of `1`'s or `2`'s in each group yields the sequence `"1 2 2 1 1 2 1 2 2 1 2 2 ......"`.

You can see that concatenating the occurrence sequence gives us `s` itself.

Given an integer `n`, return the number of `1`'s in the first `n` number in the magical string `s`.

**Example 1:**
    
    
    **Input:** n = 6
    **Output:** 3
    **Explanation:** The first 6 elements of magical string s is "122112" and it contains three 1's, so return 3.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0481_MagicalString_Approach1.java`](./Solution0481_MagicalString_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have a magical string that describes itself. It's made up of only '1's and '2's, and if you break it into groups of consecutive identical digits and count their lengths, then write those lengths back-to-back, you get the original string again. Given a number `n`, we need to count how many '1's are in the first `n` characters of this infinite magical string.

**Key Insight:** Instead of trying to figure out some mathematical formula, we can actually generate the string ourselves using a clever trick. The string builds itself - it's like a snake eating its own tail, but in a constructive way.

---

The solution is straightforward — you just need to simulate building the string step by step. You start with the known beginning "122", and then you use the string itself to determine what comes next. Each character in the string tells you how many times to repeat the next symbol.
> The magic string generates itself: the digit at position `p` tells you "add `s[p]` copies of the opposite symbol to what you just added". Start with "122", and keep going until you have enough characters.

The clever part is using two pointers: one to read "how many to add" and another to track what symbol to add next. It's like following a recipe where each step tells you how to do the next step.
> You maintain a pointer `p` that moves through the string, reading numbers. Each number tells you how many copies of the opposite symbol (to the last one you added) to append. Then you move `p` forward and repeat..

**Basis**

Given the beginning of a magic string: `"122"`. This is an axiom, remember it.

---

**Step 1. Remember two pointers:**
- String `s = "122"`.
- `last_char = '2'` (the last character added).
- `p = 2` (the index in string `s`).

---

**Step 2. What is `p`?**
`p` is the digit number in string `s` that tells **how many times to repeat the next character**.

---

**Step 3. Process:**

1. `s[p] = s[2] = '2'`.
This means: **repeat the next character twice**.
What's the next character? The opposite of `last_char`.
`last_char = '2'` → the opposite of `'1''.
Add `"11"`.
Now `s = "12211"`.
`last_char = '1'` (the last one added).
Increase `p` by 1 → `p = 3`.

---

2. `s[p] = s[3] = '1'`.

So: **repeat the next character once**.

`last_char = '1'` → the opposite of `'2'`.
Add `"2"`.
`s = "122112"`.
`last_char = '2'`.
`p = 4`.

---

3. `s[p] = s[4] = '1'`.

Repeat the next character once.
`last_char = '2'` → the opposite of `'1''.
Add `"1"`.
`s = "1221121"`.
`last_char = '1'`.
`p = 5`.

---

4. `s[p] = s[5] = '2'`.
Repeat 2 times.

`last_char = '1'` → the opposite of `'2'`.
Add `"22"`.
`s = "122112122"`.
`last_char = '2'`.
`p = 6`.

---

**And so on.**

---

**Rule in short**

- `s[p]` is the digit 1 or 2, it specifies how many times to repeat the next character. - The next character is the opposite of the last one in the string.
- Add a group of this character of length `s[p]`.
- `p++`.

---

**Why is the string `"122112"` for n=6?**

Because after step 2, we already have `"122112"`.

Length 6. No more strings.

---

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Start with: `"122"`
- Step 1: Look at position 2 (value '2'), last added was '2', so add "11" → `"12211"`
- Step 2: Look at position 3 (value '1'), last added was '1', so add "2" → `"122112"`
- First 6 characters: `"122112"`
- Count of '1's: positions 0, 3, 4 are '1' → **3**
- **Answer:** 3

**💠 **Example 2**

**Analysis:**
- First character: `"1"`
- Count of '1's: **1**
- **Answer:** 1

**💠 **Example 3**

**Analysis:**
- Building step by step:
  Start `"122"` → add "11" → `"12211"` → add "2" → `"122112"` → add "1" → `"1221121"` → add "22" → `"122112122"` → add "1" → `"1221121221"`
- First 10 characters: `"1221121221"`
- Count of '1's: positions 0, 3, 4, 6, 9 are '1' → **5**
- **Answer:** 5

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: HANDLE BASE CASES</span>**

- **`if (n == 0) return 0;`** → If we're asked for 0 characters, obviously there are 0 '1's.
- **`if (n <= 3) return 1;`** → For the first 3 characters "122", there's exactly one '1' (at position 0). This handles small `n` values efficiently without building the string.

**Why this matters:** These are edge cases. The magical string starts with "122", so for `n = 1, 2, 3`, we know the answer immediately without any computation.

---

**<span style="color:#1E90FF">STEP 2: INITIALIZE THE STRING AND POINTERS</span>**

- **`StringBuilder s = new StringBuilder("122");`** → We use `StringBuilder` because we'll be appending characters frequently. It's more efficient than regular `String` concatenation. Start with the known beginning "122".
- **`int p = 2;`** → This is our "read pointer". It points to the position in the string that tells us how many times to repeat the next symbol. We start at index 2 (the third character '2').
- **`char last_char = '2';`** → Track the last character we added. We start with '2' because the last character of "122" is '2'.

**What's happening:** We're setting up our construction process. The string `s` is what we're building, `p` tells us where to look for instructions, and `last_char` tells us what symbol we last used so we know what the opposite symbol should be.

---

**<span style="color:#1E90FF">STEP 3: BUILD THE STRING UNTIL WE HAVE ENOUGH CHARACTERS</span>**

- **`while (s.length() < n)`** → Keep building until we have at least `n` characters. We need enough to count the first `n`.
- **`int repeat = s.charAt(p) - '0';`** → Get the digit at position `p` and convert it from character to integer. If `s.charAt(p)` is '1', then `repeat = 1`; if it's '2', then `repeat = 2`.
- **`char next_char = (last_char == '1') ? '2' : '1';`** → Determine the next symbol to add. It's always the opposite of what we just added. If last was '1', next is '2', and vice versa.
- **`for (int i = 0; i < repeat; i++)`** → Add the `next_char` exactly `repeat` times. This creates a group of consecutive identical characters.
- **`last_char = next_char;`** → Update our tracker since we just added a bunch of `next_char`.
- **`p++;`** → Move our read pointer to the next position for the next instruction.

**The magic in action:** This is the self-referential part. The string `s` contains instructions for building more of itself. Each digit tells us "add X copies of the opposite symbol", and then we use the next digit for the next instruction.

---

**<span style="color:#1E90FF">STEP 4: COUNT THE '1's IN THE FIRST n CHARACTERS</span>**

- **`int count = 0;`** → Initialize our counter for '1's.
- **`for (int i = 0; i < n; i++)`** → Look at each of the first `n` characters.
- **`if (s.charAt(i) == '1') count++;`** → If the character is '1', increment our counter.
- **`return count;`** → Return the total count.

**Why we do this:** After building the string to at least length `n`, we simply scan the first `n` positions and count how many are '1'. This gives us our answer.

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

_Explanation source: [original post](https://leetcode.com/problems/magical-string/solutions/7539112/)_

```java
import java.util.*;

public class Solution0481_MagicalString_Approach1 {
    public int magicalString(int n) {
        if (n == 0) return 0;
        if (n <= 3) return 1;

        StringBuilder s = new StringBuilder("122");
        int p = 2;
        char last_char = '2';

        while (s.length() < n) {
            int repeat = s.charAt(p) - '0';
            char next_char = (last_char == '1') ? '2' : '1';

            for (int i = 0; i < repeat; i++) {
                s.append(next_char);
            }

            last_char = next_char;
            p++;
        }

        int count = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') count++;
        }

        return count;
    }
}
```

### 💡 Approach 2: Simple solution in java using String Functions!!!!!! — [`Solution0481_MagicalString_Approach2.java`](./Solution0481_MagicalString_Approach2.java)

#### 📝 Explanation

**Approach**

1. just start with "122" and put w pointer as 2 and r pointer as 1.
2. append each time using repeat function unless sb size > n.
3. each time toggle r to 1 and 2.
4. count total number of 1 and return ans.

**Complexity**

- Time complexity:
O(n);

- Space complexity:
O(n);

_Explanation source: [original post](https://leetcode.com/problems/magical-string/solutions/7121147/)_

```java
import java.util.*;

public class Solution0481_MagicalString_Approach2 {
    public int magicalString(int n) {
        StringBuilder sb= new StringBuilder("122");
        int w=2;
        char r='1';
        while(sb.length()<n){
            String repeat1= String.valueOf(r).repeat(sb.charAt(w)-'0');
            sb.append(repeat1);
            w++;
            if(r=='1') r='2';
            else r='1';
        }
        int cnt=0;
        for(int i=0;i<n;++i){
            if(sb.charAt(i)=='1') cnt++;
        }
        return cnt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0481_MagicalString_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0481_magical_string/java/Solution0481_MagicalString_Approach1Test.java)
- [`Solution0481_MagicalString_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0481_magical_string/java/Solution0481_MagicalString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
