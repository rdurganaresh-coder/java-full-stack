[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1163 — Last Substring in Lexicographical Order (Python)

## 📖 Problem Statement

Given a string `s`, return _the last substring of_ `s` _in lexicographical order_.

**Example 1:**
    
    
    **Input:** s = "abab"
    **Output:** "bab"
    **Explanation:** The substrings are ["a", "ab", "aba", "abab", "b", "ba", "bab"]. The lexicographically maximum substring is "bab".
    

**Example 2:**
    
    
    **Input:** s = "leetcode"
    **Output:** "tcode"
    

**Constraints:**

  * `1 <= s.length <= 4 * 10^5`
  * `s` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1163_LastSubstringInLexicographicalOrder_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1163_last_substring_in_lexicographical_order/Solution1163_LastSubstringInLexicographicalOrder_Approach1_test.py) · [`Solution1163_LastSubstringInLexicographicalOrder_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1163_last_substring_in_lexicographical_order/Solution1163_LastSubstringInLexicographicalOrder_Approach2_test.py)

### 🐍 Python 1: Guaranteed Understanding || Most Easy Way to know how Algo Came Up || illustration + Video — [`Solution1163_LastSubstringInLexicographicalOrder_Approach1.py`](./Solution1163_LastSubstringInLexicographicalOrder_Approach1.py)

#### 📝 Explanation

**Video Explanation**

**Lecture Notes**

> Explanation is a little bit long, So tight Your seat belt and let's Go !!!

**Code Explanation**

Step 1: Setup Two Pointers

`int i = 0, j = 1, k = 0;`
i is the start index of our best candidate (the best substring found so far).

j is a rival index — another position we’re comparing to i to see if it gives a better result.

k is the offset to compare characters from both substrings starting at i and j.

Step 2: Keep Comparing While Both Substrings Are Valid

`while (j + k < s.size())`
We compare characters at i + k and j + k. We stop if j + k goes out of bounds.

Step 3: Characters Match — Go Deeper

If characters match at offset k, just keep comparing next characters.

We increment k and move deeper into both substrings.

Step 4: i Substring is Better

If `s[i + k] > s[j + k]`, it means the substring starting at `i` is better.

So we skip this rival `j`and move it forward to start a new comparison.

Reset `k to 0` to start fresh comparison with the new `j`

Step 5: j Substring is Better

Now `s[j + k] > s[i + k]`, so the rival j is giving a better substring.

We want to move i forward — possibly skipping to rival’s position or slightly earlier.

This helps in avoiding overlaps or re-checking same pairs.

Again, we reset k = 0 and continue.

Step 6: Return the Best Substring

`return s.substr(i);`
Once the loop ends, we know the best starting index for the substring is `i`. So return s.substr(i).

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/last-substring-in-lexicographical-order/solutions/6817396/)_

```python
class Solution1163_LastSubstringInLexicographicalOrder_Approach1:
    def lastSubstring(self, s: str) -> str:
        i, j, k = 0, 1, 0

        while j + k < len(s):
            if s[i + k] == s[j + k]:
                k += 1
            elif s[i + k] > s[j + k]:
                j = j + k + 1
                k = 0
            else:
                if i + k + 1 > j:
                    i = j + k - 1
                else:
                    i = j
                j = i + 1
                k = 0

        return s[i:]
```

### 🐍 Python 2: Explained for 5 years olds. O(n) time and O(1) space — [`Solution1163_LastSubstringInLexicographicalOrder_Approach2.py`](./Solution1163_LastSubstringInLexicographicalOrder_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Cast of Characters:
👦 Person A (i) – Just wants the best answer. If someone else has a better word, they let them take over.

👧 Person B (j) – Always trying to beat Person A. They want to prove they have the better word.

🧑‍⚖️ Tie Breaker (k) – Only steps in when A and B are tied so far, and we need to look deeper to break the tie.

**The Race**

At the beginning, Person A picks the first letter.

Person B picks the next one, hoping to beat Person A.

If the letters are the same, the Tie Breaker (k) steps in and makes them go deeper into the string, comparing letter by letter.

**What Happens**

If Person B wins either through tiebreak or immediately, then Person A updates themselves to the next possible best spot — not to Person B's position directly, but based on how far the tie-breaker (k) went
Person A jumps forward to: i = max(i + k + 1, j)

This means A gives up on the part of the string they’ve already compared, because that section can’t possibly start the best substring anymore.
They say: “Okay, let me try from the next possible place that hasn’t already lost.”
Person B see's this and says "not on my watch" and  moves ahead to i + 1

If Person A wins either through tiebreak or immediately → Person B say "Never!" and moves ahead to try again.
Person B moves to :j = j + k + 1

They keep racing, with the umpire stepping in when they’re tied, until the end of the string.

**End Game**

At the end of the race, Person A (i) holds the starting position of the best (last alphabetically) substring cos it's behind and B gave up the last best slot in hopes for something better.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

Credit:
 https://leetcode.com/problems/last-substring-in-lexicographical-order/solutions/363662/short-python-code-o-n-time-and-o-1-space-with-proof-and-visualization

_Explanation source: [original post](https://leetcode.com/problems/last-substring-in-lexicographical-order/solutions/6811011/)_

```python
class Solution1163_LastSubstringInLexicographicalOrder_Approach2:
    def lastSubstring(self, s: str) -> str:
        i, j, k = 0, 1, 0

        while j + k < len(s):
            if s[i+k] == s[j+k]:
                k += 1
                continue
            elif s[i+k] > s[j+k]:
                j = j + k + 1
            else:
                i = max(i + k + 1, j)
                j = i + 1
            k = 0
        return s[i:]
```
