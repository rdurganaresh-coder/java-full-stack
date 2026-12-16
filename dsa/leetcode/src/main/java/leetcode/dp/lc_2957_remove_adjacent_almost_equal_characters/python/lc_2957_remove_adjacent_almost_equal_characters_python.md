[← Back to Dynamic Programming](../../README.md)

# 🧩 #2957 — Remove Adjacent Almost-Equal Characters (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `word`.

In one operation, you can pick any index `i` of `word` and change `word[i]` to any lowercase English letter.

Return _the**minimum** number of operations needed to remove all adjacent **almost-equal** characters from_ `word`.

Two characters `a` and `b` are **almost-equal** if `a == b` or `a` and `b` are adjacent in the alphabet.

**Example 1:**
    
    
    **Input:** word = "aaaaa"
    **Output:** 2
    **Explanation:** We can change word into "a** _c_** a _**c**_ a" which does not have any adjacent almost-equal characters.
    It can be shown that the minimum number of operations needed to remove all adjacent almost-equal characters from word is 2.
    

**Example 2:**
    
    
    **Input:** word = "abddez"
    **Output:** 2
    **Explanation:** We can change word into "**_y_** bd _**o**_ ez" which does not have any adjacent almost-equal characters.
    It can be shown that the minimum number of operations needed to remove all adjacent almost-equal characters from word is 2.

**Example 3:**
    
    
    **Input:** word = "zyxyxyz"
    **Output:** 3
    **Explanation:** We can change word into "z _**a**_ x _**a**_ x** _a_** z" which does not have any adjacent almost-equal characters. 
    It can be shown that the minimum number of operations needed to remove all adjacent almost-equal characters from word is 3.
    

**Constraints:**

  * `1 <= word.length <= 100`
  * `word` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2957_RemoveAdjacentAlmostEqualCharacters_test.py`](../../../../../../test/python/dp/lc_2957_remove_adjacent_almost_equal_characters/Solution2957_RemoveAdjacentAlmostEqualCharacters_test.py)

### 🐍 Python 1: Easy python Solution || Beats 100% 🔥🔥🔥 — [`Solution2957_RemoveAdjacentAlmostEqualCharacters.py`](./Solution2957_RemoveAdjacentAlmostEqualCharacters.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks for the number of characters that need to be changed so that no two adjacent characters in the string are "almost equal" — meaning their ASCII difference is less than or equal to 1.

We don’t need to produce the final modified string, so we can ignore figuring out what to change the character to. Instead, we focus solely on counting the necessary changes.

🔄 Key Idea:
- As we iterate through the string, whenever we find two adjacent characters with an ASCII difference ≤ 1, we consider the current character as changed.
- Since we’ve conceptually “removed” the current character, we can skip the next comparison involving it — as it no longer affects the logic.
- We just keep a counter of how many such changes we make — and that gives us our final result.

This approach avoids unnecessary operations and focuses directly on the core requirement: counting the removals.

**Approach**

<!-- Describe your approach to solving the problem. -->

1. Initialize a counter no_of_ops = 0 to keep track of the number of characters that need to be changed.
2. Initialize an index i = 1 to start comparing from the second character.
3. Loop through the string while i < length of word:
   - Compare word[i] with word[i - 1].
   - If the absolute difference between their ASCII values is ≤ 1:
     - Increment no_of_ops (we consider word[i] as changed).
     - Skip the next character by incrementing i by an extra 1.
   - After each iteration, increment i by 1 to move to the next character.

4. After the loop finishes, return the value of no_of_ops as the final answer.

**Complexity**

- Time complexity: O(n)

  - We loop through the string once, advancing i by 1 or 2 steps depending on whether a removal is needed.
  - So in the worst case, we still visit each character at most once.

  ✅ Time complexity = O(n) where n is the length of the string.

- Space complexity: O(1)

  - We're only using a constant number of variables (i and no_of_ops).
  - No extra data structures are used.

_Explanation source: [original post](https://leetcode.com/problems/remove-adjacent-almost-equal-characters/solutions/6768559/)_

```python
class Solution2957_RemoveAdjacentAlmostEqualCharacters:
    def removeAlmostEqualCharacters(self, word: str) -> int:
        no_of_ops=0
        i=1

        while(i<len(word)):            
            if abs(ord(word[i])-ord(word[i-1]))<=1 :
                i+=1
                no_of_ops+=1   
            i+=1
        return no_of_ops
```
