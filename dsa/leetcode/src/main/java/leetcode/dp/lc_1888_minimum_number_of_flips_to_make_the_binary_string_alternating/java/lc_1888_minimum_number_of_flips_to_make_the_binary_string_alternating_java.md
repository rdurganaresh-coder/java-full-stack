<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1888 — Minimum Number of Flips to Make the Binary String Alternating

### *Dynamic Programming · String, Dynamic Programming, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1888** | 🟡 Medium | String, Dynamic Programming, Sliding Window | [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1.java`](./Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1.java) · [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2.java`](./Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2.java) · [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3.java`](./Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s`. You are allowed to perform two types of operations on the string in any sequence:

  * **Type-1: Remove** the character at the start of the string `s` and **append** it to the end of the string.
  * **Type-2: Pick** any character in `s` and **flip** its value, i.e., if its value is `'0'` it becomes `'1'` and vice-versa.



Return _the**minimum** number of **type-2** operations you need to perform_ _such that_`s` _becomes**alternating**._

The string is called **alternating** if no two adjacent characters are equal.

  * For example, the strings `"010"` and `"1010"` are alternating, while the string `"0100"` is not.



**Example 1:**
    
    
    **Input:** s = "111000"
    **Output:** 2
    **Explanation** : Use the first operation two times to make s = "100011".
    Then, use the second operation on the third and sixth elements to make s = "10 _1_ 01 _0_ ".
    

**Example 2:**
    
    
    **Input:** s = "010"
    **Output:** 0
    **Explanation** : The string is already alternating.
    

**Example 3:**
    
    
    **Input:** s = "1110"
    **Output:** 1
    **Explanation** : Use the second operation on the second element to make s = "1 _0_ 10".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1.java`](./Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1.java)

```java
import java.util.*;

public class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1 {

    public int minFlips(String s) {
        int n = s.length();
        int[][] pre = new int[n][2];

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            // Compute the prefix array
            pre[i][0] = (i == 0 ? 0 : pre[i - 1][1]) + (ch == '1' ? 1 : 0);
            pre[i][1] = (i == 0 ? 0 : pre[i - 1][0]) + (ch == '0' ? 1 : 0);
        }

        int ans = Math.min(pre[n - 1][0], pre[n - 1][1]);
        // If the length is odd, consider the move operation
        if (n % 2 == 1) {
            int[][] suf = new int[n][2];
            for (int i = n - 1; i >= 0; i--) {
                char ch = s.charAt(i);
                // Suffix Array Construction
                suf[i][0] =
                    (i == n - 1 ? 0 : suf[i + 1][1]) + (ch == '1' ? 1 : 0);
                suf[i][1] =
                    (i == n - 1 ? 0 : suf[i + 1][0]) + (ch == '0' ? 1 : 0);
            }

            // Traverse all split points
            for (int i = 0; i < n - 1; i++) {
                ans = Math.min(ans, pre[i][0] + suf[i + 1][0]);
                ans = Math.min(ans, pre[i][1] + suf[i + 1][1]);
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: 🔥 AOT BEATS 100% - SEE IT IN ACTION 🔥 — [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2.java`](./Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2.java)

#### 📝 Explanation

> [Tap the image to SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1888-min-flips-binary-alternating) 👇

[](https://code-crusaders-leetcode.vercel.app/potd/1888-min-flips-binary-alternating)

- [potd/1888-min-flips-binary-alternating](https://code-crusaders-leetcode.vercel.app/potd/1888-min-flips-binary-alternating) 👆🔗

---
---

**🗡️ [Extra: Attack on Titan Analogy — For People Who Like It](https://www.youtube.com/watch?v=rhzajzilVUo&t=19s)**

>Skip if not interested!

**Eren’s Basement Reveal  🗝️**

<details>
<summary> 👈 Tap to open </summary>

<br>

After reaching **Grisha Yeager's Basement** in **Attack on Titan** Season 3, **Eren Yeager**, **Mikasa Ackerman**, and **Levi Ackerman** discover Grisha’s books.

Inside, they learn something shocking.

Eren:
“The world isn’t what we thought. Everything outside the walls… follows a different system.”

Levi studies the information.

Levi:
“There are only two sides to this conflict.”

Mikasa:
“Eldians… and Marley.”

Levi explains:

“Every nation must align with one side or the other.”

Eren realizes the structure.

“If a nation doesn’t match one side… it must belong to the other.”

Levi nods.

“Exactly. Only **two possible patterns exist**.”

So instead of analyzing every possible world scenario, they just check:

* how close reality is to **Pattern A**
* how close it is to **Pattern B**

Levi concludes:

“We choose the path requiring the least change.”

Same logic as the algorithm:

</details>

---
---

**[What Are We Actually Doing?](https://youtu.be/rhzajzilVUo&t=64)**

Given binary string **`s`**.

| Operation | Meaning | Cost |
|---|---|---|
| Rotate | move first char → end | 0 |
| Flip | `0 ↔ 1` | 1 |

Goal → **minimum flips to make `s` alternating**

Possible targets:

---

**[Example]((https://www.youtube.com/watch?v=rhzajzilVUo&t=170s))**

Rotation + flips:

Answer → **2**

---

**[Key Insight](https://www.youtube.com/watch?v=rhzajzilVUo&t=94s)**

Rotation is **free**.

So the real task:

| Idea |
|---|
| Check **every rotation** |
| Pick the one needing **minimum flips** |

---

**Pattern**

| Signal in Problem | Technique |
|---|---|
| rotation / cyclic shift | `s + s` |
| choose best rotation | sliding window |
| alternating pattern | compare patterns |
| minimum flips | mismatch counting |

**Pattern Used → Sliding Window on `s + s`**

---

**[Core Idea](https://www.youtube.com/watch?v=rhzajzilVUo&t=195s)**

**Step 1 — Double the string**

Example

All rotations of `s` appear as **window size `n`** inside `t`.

| Windows |
|---|
|111000|
|110001|
|100011|
|000111|

<br>

**Step 2 — Two possible targets**

| Pattern | String |
|---|---|
| A | `010101...` |
| B | `101010...` |

Track mismatches:

<br>

**Step 3 — Optimization**

So track **one counter only**

<br>

**Step 4 — Update answer**

For each window:

Pick the cheaper pattern.

<br>

[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1888-min-flips-binary-alternating)👆🔗

---

**Why This Works**

| Fact | Reason |
|---|---|
| n rotations | rotation cost = 0 |
| `s + s` | contains every rotation |
| 2 patterns | only alternating possibilities |

Sliding window simply **checks them all efficiently**.

---

**[Code](https://www.youtube.com/watch?v=rhzajzilVUo&t=330s)**

---

**[Complexity](https://www.youtube.com/watch?v=rhzajzilVUo&t=412s)**

| Metric | Value |
|---|---|
| Time | **O(n)** |
| Space | **O(n)** |

---

**Recap**

If problem contains:

Think:

---

| 👍  |
|---|

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/solutions/7631254/)_

```java
import java.util.*;

public class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2 {
    public int minFlips(String s) {
        int n = s.length();
        String t = s + s;

        int ans = n;
        int mis0 = 0;

        for(int i = 0; i < 2*n; i++){

            char expected = (i % 2 == 0) ? '0' : '1';

            if(t.charAt(i) != expected) mis0++;

            if(i >= n){
                int left = i - n;
                char expLeft = (left % 2 == 0) ? '0' : '1';
                if(t.charAt(left) != expLeft) mis0--;
            }

            if(i >= n - 1){
                int mis1 = n - mis0;
                ans = Math.min(ans, Math.min(mis0, mis1));
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: No Prefix Sums, No Arrays, Just Sliding Window with Const Space, 0 ms and Double 100% — [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3.java`](./Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3.java)

#### 📝 Explanation

**Intuition**

We are given a binary string and a possibility to apply unlimited number of operations of two types: move a front character to the end (i.e. rotate string left by 1) and flip a character at any position. We need to calculate the minimal possible number of flippings to achieve an alternating pattern. Rotations are not included in the count. The string could be up to $10^5$ characters long.

Given the constraints, $O(n^2)$ solutions scanning all possible rotations are obviously not applicable. We need a fixed number of passes, not depending on the string length, and using as little additional storage as possible.

**Approach**

**Original String Only**

There could be only two alternating patterns: `101010...` and `010101...`. Consider $K(s, p)$ the number characters out of line with the pattern $p$. Then $K(s, "010101...") + K(s, "101010...") = n$.

Since two patterns differ in every single character, every character of the original string would be in line with one of the patterns and out of line with the other, therefore the sum of the two out-of-line numbers would always be $n$.

So if we count $k = K(s, "010101...")$, then `min(k, n-k)` is potentially the answer. In some cases it might become smaller after applying rotations.

**Rotations**

Let $s_i$ be the original string rotated by $i$ characters left.

If the string $s$ is of an even length, then its rotation by any number of characters won't change the balance of $k$ and $n-k$.
For even $i$
$K(s_i, "010101...") = K(s, "010101...")$
$K(s_i, "101010...") = K(s, "101010...")$
For odd $i$
$K(s_i, "010101...") = K(s, "101010...")$
$K(s_i, "101010...") = K(s, "010101...")$
(because an odd rotation changes oddity of all character positions, leaving their relative oddity to each other intact)

Therefore if $n$ is even, we don't need to consider rotations. We already have the final answer $min(k, n - k)$.

What if $n$ is odd?

In this case its rotation by 1 changes the position oddity of all elements except the moved element. E.g.:
`0 1101` -> `1101 0`
The moved element was at position 0, and now its at position 4, while all the other elements' positions have been decreased by 1, changing their position oddity. This would almost definitely change $K(s_i, p)$. Therefore we need to recalculate the count. Since our patterns are fully symmetric, for simplicity we consider the moved character to change its position oddity, and positions of the remaining characters intact.

We run a sliding window of length `n` on a virtually doubled string. In the example above that would be `01101 01101`.
|`i`|Window|Out-of-Line Delta|
|-|-|-|
|0|`[01101] 01101`|0 (the original string)|
|1|`0[1101 0]1101`|+1 (0 at pos 0 -> pos 5)|
|2|`01[101 01]101`|+1 (1 at pos 1 -> pos 6)|
|3|`011[01 011]01`|-1 (1 at pos 2 -> pos 7)|
|4|`0110[1 0110]1`|-1 (0 at pos 3 -> pos 8)|

At each iteration we have the sliding window's running count updated depending the character moved and its position. Likewise the first iteration, we only calculate the result $k_i$ for one of the patterns, and $n-k_i$ would be the result for the other.
If the character was in line with the pattern, then it becomes out of line, so the number of flips increases: $k_i = k_{i-1} + 1$.
If the character was out of line, then in becomes in line, so the number of flips decreases: $k_i = k_{i-1} - 1$.
At each iteration we update the minimum: $r \larr min(r, k_i, n - k_i)$.

**Complexity**

- Time complexity: $O(n)$.
We have one or two passes over the input string depending its length's oddity.

- Space complexity: $O(1)$.
Only a few scalar variables are used.

**Measurements**

The execution stats in C++ hit double 100% with 0 ms time:

Submissions:
* [C++ 0 ms 13.04 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1937933169)
* [C 0 ms 10.22 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1938956550)
* [Java 7 ms 46.86 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1938902762)
* [Scala 100 ms 69.42 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1939018053)
* [Python 43 ms 19.71 Mb](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/submissions/1938945355)

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/solutions/7625460/)_

```java
import java.util.*;

public class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3 {
    public static int minFlips(String s) {
        final int n = s.length();
        int p = 0, k = 0;
        for (int i = 0; i < n; i++) {
            final char c = s.charAt(i);
            k += p ^ c & 1;
            p ^= 1;
        }
        int r = Math.min(k, n - k);
        if ((n & 1) != 0) {
            p = 0;
            for (int i = 0; i + 1 < n; i++) {
                final char c = s.charAt(i);
                k += (p ^ c & 1 ^ 1) - (p ^ c & 1);
                p ^= 1;
                r = Math.min(r, Math.min(k, n - k));
            }
        }
        return r;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1888_minimum_number_of_flips_to_make_the_binary_string_alternating/java/Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach1Test.java)
- [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1888_minimum_number_of_flips_to_make_the_binary_string_alternating/java/Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2Test.java)
- [`Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1888_minimum_number_of_flips_to_make_the_binary_string_alternating/java/Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
