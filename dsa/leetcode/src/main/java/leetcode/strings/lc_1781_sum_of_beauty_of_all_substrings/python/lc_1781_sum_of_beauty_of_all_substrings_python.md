[← Back to Strings](../../README.md)

# 🧩 #1781 — Sum of Beauty of All Substrings (Python)

## 📖 Problem Statement

The **beauty** of a string is the difference in frequencies between the most frequent and least frequent characters.

  * For example, the beauty of `"abaacc"` is `3 - 1 = 2`.



Given a string `s`, return _the sum of**beauty** of all of its substrings._

**Example 1:**
    
    
    **Input:** s = "aabcb"
    **Output:** 5
    **Explanation:** The substrings with non-zero beauty are ["aab","aabc","aabcb","abcb","bcb"], each with beauty equal to 1.

**Example 2:**
    
    
    **Input:** s = "aabcbaa"
    **Output:** 17
    

**Constraints:**

  * `1 <= s.length <=^ 500`
  * `s` consists of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1781_SumOfBeautyOfAllSubstrings_Approach1_test.py`](../../../../../../test/python/strings/lc_1781_sum_of_beauty_of_all_substrings/Solution1781_SumOfBeautyOfAllSubstrings_Approach1_test.py) · [`Solution1781_SumOfBeautyOfAllSubstrings_Approach2_test.py`](../../../../../../test/python/strings/lc_1781_sum_of_beauty_of_all_substrings/Solution1781_SumOfBeautyOfAllSubstrings_Approach2_test.py) · [`Solution1781_SumOfBeautyOfAllSubstrings_Approach3_test.py`](../../../../../../test/python/strings/lc_1781_sum_of_beauty_of_all_substrings/Solution1781_SumOfBeautyOfAllSubstrings_Approach3_test.py)

### 🐍 Python 1: 🟢[Beats 80% 🔥]🔴| Beginner-Friendly Explanation 🚀 | Python Only 🐍 — [`Solution1781_SumOfBeautyOfAllSubstrings_Approach1.py`](./Solution1781_SumOfBeautyOfAllSubstrings_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to calculate the **beauty of every substring** of a string. The ***beauty*** of a substring is defined as the difference between the highest and lowest frequency of characters in that substring.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Loop through every possible starting index `i` in the string.
2. Use a Counter to keep track of character frequencies as you extend the substring from index `i` to `j`.
3. For each extension of the substring, update the character count and calculate the beauty using:
    - `max(freq.values())`
    - `min(freq.values())`
4. Accumulate the difference into `total_beauty`.

**Complexity**

- Time complexity: $$O(n^{2})$$
Both the outer and inner loop runs n times.
The max() and min() are performed over at most 26 elements (a–z), so they're constant time.
- Space complexity: $$O(1)$$
The frequency counter holds at most 26 characters (lowercase English letters), so space is constant.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-of-all-substrings/solutions/6786999/)_

```python
from collections import Counter
class Solution1781_SumOfBeautyOfAllSubstrings_Approach1:
    def beautySum(self, s: str) -> int:
        total_beauty = 0
        for i in range(len(s)):
            freq = Counter()
            for j in range(i, len(s)):
                freq[s[j]] += 1
                total_beauty += max(freq.values()) - min(freq.values())
        return total_beauty
```

### 🐍 Python 2: 🌟 Exploring Substring Beauty — A Clear & Intuitive Solution — [`Solution1781_SumOfBeautyOfAllSubstrings_Approach2.py`](./Solution1781_SumOfBeautyOfAllSubstrings_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

The beauty of a substring is defined as the difference between the **maximum** and
**minimum** frequency of characters present in that substring.

To get the total beauty:
- We must look at **every possible substring**.
- For each substring, we count character frequencies.
- Once frequencies are known, beauty is simply:

  beauty = max_frequency − min_frequency

By fixing a starting index and expanding the substring step by step, we can reuse
frequency data efficiently.

---

**🛠️ Approach**

1. Loop through each index `i` as the starting point of a substring.
2. Create a frequency dictionary `freq` for that starting index.
3. Extend the substring from `i` to the end using index `j`:
   - Update the frequency of `s[j]`.
   - Find the maximum and minimum frequency from `freq`.
   - Add their difference to the total beauty.
4. Repeat for all starting indices.
5. Return the final accumulated beauty.

---

**⏱️ Complexity**

- **Time Complexity:**
  **O(n²)** — Every substring is considered.

- **Space Complexity:**
  **O(1)** — Frequency map holds at most 26 lowercase letters.
---

**🧾 Code**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-of-all-substrings/solutions/7413859/)_

```python
class Solution1781_SumOfBeautyOfAllSubstrings_Approach2:
    def beautySum(self, s: str) -> int:
        n = len(s)
        total_beauty = 0
        for i in range(n):
            freq = {}
            for j in range(i,n):
                freq[s[j]] = freq.get(s[j], 0) + 1
                maxf = max(freq.values())
                minf = min(freq.values())
                total_beauty += maxf - minf
        return total_beauty
```

### 🐍 Python 3: Beats 99.82%| With Ai generated variable name and comments| Easy to understand Approach with example — [`Solution1781_SumOfBeautyOfAllSubstrings_Approach3.py`](./Solution1781_SumOfBeautyOfAllSubstrings_Approach3.py)

#### 📝 Explanation

**Intuition**

🔍 Problem Idea (High-Level):
We are given a string s, and we need to compute the beauty sum of all its substrings.

The beauty of a substring is defined as:

beauty = (max frequency of any character in substring) - (min frequency of any character in substring)

But only for substrings of length at least 3.

🧠 Core Intuition:
We want to:

Look at all substrings of length ≥ 3

For each substring, calculate:

Frequency of all characters

max_freq = frequency of the most common character

min_freq = frequency of the least common character (but > 0)

Add (max_freq - min_freq) to the total beauty.

🧩 Step-by-Step Explanation:
✅ if len(s) < 3: return 0
Substrings shorter than 3 are not allowed. So, early return.

🎯 Outer loop: for start in range(n - 2)
We go through all starting positions of substrings of length ≥ 3.

Why n - 2? Because the minimum length needed is 3, so last starting index is n - 3.

♻️ Inner loop: for end in range(start, n)
This loop grows the substring from the current start to end, one char at a time.

📊 Frequency Tracking:
freq_map: Keeps track of how many times each character has appeared so far in this substring.

max_freq: The highest value in freq_map

current_min_freq and min_freq_map: Try to track the lowest frequency greater than 0 among all characters.

💡 What's with min_freq_map?
This part is more complex than necessary. It's trying to dynamically maintain the current min frequency and the characters that have it. It works, but is tricky.

An alternative would be to simply scan freq_map.values() and take min(v for v in freq_map.values() if v > 0) — which is simpler but slightly slower.

🔥 Beauty Calculation:
if max_freq - current_min_freq > 0:
    total_beauty += max_freq - current_min_freq
So only substrings where there’s some variation in frequencies contribute to beauty.

⚠️ Note:
This solution is optimized to avoid recomputing frequency from scratch for every substring by reusing and updating the frequency map on the fly.

🧪 Example Walkthrough:
For s = "aabcb":

substring "aab" has:

freq: {'a': 2, 'b': 1} → max = 2, min = 1 → beauty = 1

substring "abc" → freq all 1 → beauty = 0

substring "bcb" → freq: {'b': 2, 'c': 1} → beauty = 1

Sum all these values → get total beauty.

🧹 Final Thought:
The code works well, but:

The min_freq_map logic is a bit clever, but could be simplified for readability.

The time complexity is roughly O(n²) since it checks all substrings and updates freq.

**Approach**

🧩 Step-by-Step Detailed Approach
✅ Step 1: Initialize a variable to store the total beauty
total_beauty = 0
This will hold the final result after processing all substrings.

🔁 Step 2: Loop over all possible starting positions of substrings
for start in range(len(s)):
We will generate substrings that begin at each index start.

🔁 Step 3: Use a nested loop to extend the substring
    freq_map = {}  # Reset frequency map for each new starting index
    for end in range(start, len(s)):
We are now forming a substring s[start:end+1]

end extends the substring one character at a time

We maintain freq_map across extensions to avoid recomputing from scratch

🔣 Step 4: Update the frequency map
        char = s[end]
        freq_map[char] = freq_map.get(char, 0) + 1
We're counting the frequency of each character in the current substring.

📏 Step 5: Check substring length
        if end - start + 1 >= 3:
Only substrings of length ≥ 3 are considered.

🔍 Step 6: Calculate beauty
            frequencies = freq_map.values()
            max_freq = max(frequencies)
            min_freq = min(freq for freq in frequencies if freq > 0)
            beauty = max_freq - min_freq
            total_beauty += beauty
max_freq: max frequency among characters

min_freq: non-zero min frequency among characters

Add the beauty value to total_beauty

🧮 Step 7: After all substrings are processed
return total_beauty

🧠 Example Walkthrough: s = "aabcb"
Let’s process some substrings:

"aab" → freq: {'a':2, 'b':1} → max=2, min=1 → beauty = 1

"aabc" → {'a':2, 'b':1, 'c':1} → max=2, min=1 → beauty = 1

"aabcb" → {'a':2, 'b':2, 'c':1} → max=2, min=1 → beauty = 1

"abc" → freq all 1 → beauty = 0

Sum all beauty values.

The Approach , Intuition, Insightful Variable names and coomments are added by chatgpt.

my orignal code is

class Solution:
__def beautySum(self, s: str) -> int:
____if len(s)<3:
________return 0
____k=0
____p=len(s)
____for e in range(0,p-2):
________h={}
________m=0
________l={}
________z=1
________for i in range(e,p):
____________if s[i] in h:
________________h[s[i]]+=1
________________if s[i] in l:
____________________l.pop(s[i])
________________if len(l)==0:
____________________z=h[s[i]]
____________________for e in h:
________________________if h[e]==h[s[i]]:
____________________________l.update({e:h[s[i]]})

____________else:
________________h[s[i]]=1
________________if z==1:
____________________l.update({s[i]:h[s[i]]})
________________else:
____________________z=1
____________________l={s[i]:1}
____________if h[s[i]]>m:
________________m=h[s[i]]
____________if m-z>0:
________________k+=m-z
____return k

**Complexity**

- Time complexity:
O(n^2)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-of-all-substrings/solutions/6654482/)_

```python
class Solution1781_SumOfBeautyOfAllSubstrings_Approach3:
    def beautySum(self, s: str) -> int:
        if len(s) < 3:
            return 0  # A substring of length < 3 has no "beauty" as per the problem definition

        total_beauty = 0
        n = len(s)

        # Loop through all possible substrings starting at index 'start'
        for start in range(n - 2):
            freq_map = {}            # Character frequency map
            max_freq = 0             # Track max frequency in current substring
            min_freq_map = {}        # Track characters with current min frequency
            current_min_freq = 1     # Start with 1 as initial frequency

            for end in range(start, n):
                char = s[end]

                # Update frequency map
                if char in freq_map:
                    freq_map[char] += 1

                    # If this character was among those with min frequency, remove it
                    if char in min_freq_map:
                        min_freq_map.pop(char)

                    # If no characters remain with previous min frequency,
                    # recalculate min frequency and update map
                    if len(min_freq_map) == 0:
                        current_min_freq = freq_map[char]
                        for c in freq_map:
                            if freq_map[c] == current_min_freq:
                                min_freq_map[c] = current_min_freq
                else:
                    # First occurrence of character
                    freq_map[char] = 1

                    # If min frequency is 1, just add to map
                    if current_min_freq == 1:
                        min_freq_map[char] = 1
                    else:
                        # Reset min frequency to 1
                        current_min_freq = 1
                        min_freq_map = {char: 1}

                # Update max frequency seen so far
                if freq_map[char] > max_freq:
                    max_freq = freq_map[char]

                # Only add to beauty if there’s more than one distinct frequency
                if max_freq - current_min_freq > 0:
                    total_beauty += max_freq - current_min_freq

        return total_beauty
```
