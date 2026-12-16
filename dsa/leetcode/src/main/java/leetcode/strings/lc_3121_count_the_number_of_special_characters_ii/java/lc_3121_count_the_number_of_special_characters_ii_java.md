<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3121 — Count the Number of Special Characters II

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3121** | 🟡 Medium | Hash Table, String | [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1.java`](./Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1.java) · [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2.java`](./Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2.java) · [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3.java`](./Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-special-characters-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word`. A letter `c` is called **special** if it appears **both** in lowercase and uppercase in `word`, and **every** lowercase occurrence of `c` appears before the **first** uppercase occurrence of `c`.

Return the number of __**special** letters __ in __`word`.

**Example 1:**

**Input:** word = "aaAbcBC"

**Output:** 3

**Explanation:**

The special characters are `'a'`, `'b'`, and `'c'`.

**Example 2:**

**Input:** word = "abc"

**Output:** 0

**Explanation:**

There are no special characters in `word`.

**Example 3:**

**Input:** word = "AbBCab"

**Output:** 0

**Explanation:**

There are no special characters in `word`.

**Constraints:**

  * `1 <= word.length <= 2 * 10^5`
  * `word` consists of only lowercase and uppercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1.java`](./Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1.java)

```java
import java.util.*;

public class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1 {

    public int numberOfSpecialChars(String word) {
        int[] lastLow = new int[26];
        int[] firstUp = new int[26];
        Arrays.fill(lastLow, -1);
        Arrays.fill(firstUp, -1);
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (Character.isLowerCase(c)) {
                lastLow[c - 'a'] = i;
            } else {
                if (firstUp[c - 'A'] == -1) {
                    firstUp[c - 'A'] = i;
                }
            }
        }
        int ans = 0;
        for (int i = 0; i < 26; i++) {
            if (
                lastLow[i] != -1 && firstUp[i] != -1 && lastLow[i] < firstUp[i]
            ) {
                ans++;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: No HashMap | ASCII Trick + Bitmask | Beats 100% — [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2.java`](./Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2.java)

#### 📝 Explanation

---

**Intuition**

Similar to previous problem, a letter is special if:

- It appears in $lowercase$ and $uppercase$,
- But now, every lowercase occurrence comes before the first uppercase occurrence.

<div align=center>

</div>

---

The simplest approach is to iterate through the whole word for every letter from $a$ to $z$.
Then check whether its last lowercase index $<$ first uppercase index (if it exist).

But that requires scanning the string  repeatedly.
> Nevertheless, this approach is still runs in linear time.

---

**Validation**

Instead, we can process the string in a single pass and maintain each character's state using two boolean arrays (or bitset).

- If an $uppercase$ character appears first, future lowercase occurrences invalidate its lowercase state.

- Thus, the $lowercase$ state stays valid only if all lowercase occurrences appear before uppercase ones.

<div align=center>

</div>

---

**ASCII Tricks**

We can also leverage the $\textbf{ASCII}$ layout of uppercase and lowercase letters to make the implementation much more compact.

<div align=center>

</div>

<details>
	<summary><em>Playground Style</summary>

</details>

---
**Time complexity**: $$\mathcal{O}(n)$$
**Space complexity**: $$\mathcal{O}(1)$$

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-special-characters-ii/solutions/8295889/)_

```java
import java.util.*;

public class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2 {
public:
    int numberOfSpecialChars(string word) {
        bitset<27> A[2];

        for (auto& ch : word) {
            int i = ch & 31;
            int Case = (ch >> 5) & 1;

            A[Case].set(i, !(Case & A[0][i]));
        }

        return (A[0] & A[1]).count();
    }
};
```

### 💡 Approach 3: 🔥AOT BEATS 100% VIDEO | SEE IT IN ACTION🔥 — [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3.java`](./Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3.java)

#### 📝 Explanation

> Hope this visual explanation made the intuition easier to grasp ❤️
> Wishing you success in your coding journey🤞

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii) 🔗

[](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)

---

**⚔️ [Attack on Titan Analogy](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)**

> Skip if not interested‼️

[](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)

**[The Wall Entry Protocol](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii) 🏰**

<details>
<summary> 👈 Tap to open </summary>

<br>

Inside the walls, scouts use a strange communication system.

Lowercase letters:

represent:

Uppercase letters:

represent:

Commander Erwin gives one strict rule:

> “All scouts must enter BEFORE their captain arrives.”

Example:

valid.

But:

is illegal.

Because once the captain enters:

Now imagine the report:

Mikasa checks carefully:

So total valid groups:

But then Levi finds this:

Captain already entered.

Yet more scouts appeared later.

Levi:

> “Messy.”
>
> “Reject the entire squad.”

So once a letter breaks the order:

No second chances inside the walls.

</details>

---

**[What Are We Actually Doing?](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)**

We want letters where:

AND:

BUT:

---

**[Key Insight](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)**

If lowercase appears:

then:

So while scanning:

and:

---

**[Pattern](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)**

| Signal                      | Technique               |
| --------------------------- | ----------------------- |
| Order validation required   | Position Tracking       |
| Character state changes     | Stateful Processing     |
| Permanent invalid condition | Flag Marking            |
| Fixed alphabet size         | O(1) Space Optimization |

Pattern →

---

**[Visual Walkthrough](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)**

> [SEE IT IN ACTION‼️](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)

Scanning:

Final state:

Answer:

---

**[Why Invalid Tracking?](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)**

Suppose:

Once lowercase appears after uppercase:

So even if more uppercase letters appear later:

That’s why we permanently mark bad characters.

---

**[Code](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)**

---

**[Complexity](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)**

| Metric | Value    |
| ------ | -------- |
| Time   | **O(n)** |
| Space  | **O(1)** |

---

**[Recap](https://code-crusaders-leetcode.vercel.app/potd/3121-count-the-number-of-special-characters-ii)**

Core idea:

Important rule:

Optimization:

Pattern:

---

| ------------------------------------------------------------------------------------------------------------------------------ |                                                                                                      |        |

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-special-characters-ii/solutions/8295902/)_

```java
import java.util.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3 {
    public int numberOfSpecialChars(String word) {
        int[] lastLower = new int[26];
        int[] firstUpper = new int[26];

        Arrays.fill(lastLower, -1);
        Arrays.fill(firstUpper, -1);

        Set<Integer> invalid = new HashSet<>();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                int idx = ch - 'a';

                lastLower[idx] = i;

                if (firstUpper[idx] != -1) {
                    invalid.add(idx);
                }

            } else {
                int idx = ch - 'A';

                if (firstUpper[idx] == -1) {
                    firstUpper[idx] = i;
                }
            }
        }

        int specialCount = 0;

        for (int i = 0; i < 26; i++) {
            if (lastLower[i] != -1 &&
                firstUpper[i] != -1 &&
                !invalid.contains(i)) {

                specialCount++;
            }
        }

        return specialCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3121_count_the_number_of_special_characters_ii/java/Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1Test.java)
- [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3121_count_the_number_of_special_characters_ii/java/Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2Test.java)
- [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3121_count_the_number_of_special_characters_ii/java/Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
