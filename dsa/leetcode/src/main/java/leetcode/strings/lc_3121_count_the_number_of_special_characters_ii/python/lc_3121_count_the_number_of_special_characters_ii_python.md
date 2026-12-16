[← Back to Strings](../../README.md)

# 🧩 #3121 — Count the Number of Special Characters II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1_test.py`](../../../../../../test/python/strings/lc_3121_count_the_number_of_special_characters_ii/Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1_test.py) · [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2_test.py`](../../../../../../test/python/strings/lc_3121_count_the_number_of_special_characters_ii/Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2_test.py) · [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3_test.py`](../../../../../../test/python/strings/lc_3121_count_the_number_of_special_characters_ii/Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1.py`](./Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1.py)

```python
class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1:
    def numberOfSpecialChars(self, word: str) -> int:
        last_low = [-1] * 26
        first_up = [-1] * 26
        for i, c in enumerate(word):
            if c.islower():
                last_low[ord(c) - ord('a')] = i
            else:
                idx = ord(c) - ord('A')
                if first_up[idx] == -1:
                    first_up[idx] = i
        ans = 0
        for i in range(26):
            if last_low[i] != -1 and first_up[i] != -1 and last_low[i] < first_up[i]:
                ans += 1
        return ans
```

### 🐍 Python 2: No HashMap | ASCII Trick + Bitmask | Beats 100% — [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2.py`](./Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2.py)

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

```python
class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2:
    def numberOfSpecialChars(self, word: str) -> int:
        A = [[False, False] for _ in range(27)]

        for ch in word:
            i = ord(ch) & 31
            c = ord(ch) >> 5 & 1
            A[i][c] = not (c and A[i][0])

        return sum(u and v for u, v in A)
```

### 🐍 Python 3: 🔥AOT BEATS 100% VIDEO | SEE IT IN ACTION🔥 — [`Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3.py`](./Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3.py)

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

```python
class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach3:
    def numberOfSpecialChars(self, word: str) -> int:
        last_lower = {}
        first_upper = {}
        invalid = set()

        for i, ch in enumerate(word):
            letter = ch.lower()

            if ch.islower():
                last_lower[letter] = i

                # lowercase appeared after uppercase
                if letter in first_upper:
                    invalid.add(letter)

            else:
                # store only first uppercase occurrence
                if letter not in first_upper:
                    first_upper[letter] = i

        special_count = 0

        for letter in last_lower:
            if letter in first_upper and letter not in invalid:
                special_count += 1

        return special_count
```
