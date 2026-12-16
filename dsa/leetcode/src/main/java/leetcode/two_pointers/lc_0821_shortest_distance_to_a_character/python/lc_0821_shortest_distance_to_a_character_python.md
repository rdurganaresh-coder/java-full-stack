[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #821 — Shortest Distance to a Character (Python)

## 📖 Problem Statement

Given a string `s` and a character `c` that occurs in `s`, return _an array of integers_`answer` _where_`answer.length == s.length` _and_`answer[i]`_is the**distance** from index _`i` _to the**closest** occurrence of character _`c` _in_`s`.

The **distance** between two indices `i` and `j` is `abs(i - j)`, where `abs` is the absolute value function.

**Example 1:**
    
    
    **Input:** s = "loveleetcode", c = "e"
    **Output:** [3,2,1,0,1,0,0,1,2,2,1,0]
    **Explanation:** The character 'e' appears at indices 3, 5, 6, and 11 (0-indexed).
    The closest occurrence of 'e' for index 0 is at index 3, so the distance is abs(0 - 3) = 3.
    The closest occurrence of 'e' for index 1 is at index 3, so the distance is abs(1 - 3) = 2.
    For index 4, there is a tie between the 'e' at index 3 and the 'e' at index 5, but the distance is still the same: abs(4 - 3) == abs(4 - 5) = 1.
    The closest occurrence of 'e' for index 8 is at index 6, so the distance is abs(8 - 6) = 2.
    

**Example 2:**
    
    
    **Input:** s = "aaab", c = "b"
    **Output:** [3,2,1,0]
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s[i]` and `c` are lowercase English letters.
  * It is guaranteed that `c` occurs at least once in `s`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0821_ShortestDistanceToACharacter_test.py`](../../../../../../test/python/two_pointers/lc_0821_shortest_distance_to_a_character/Solution0821_ShortestDistanceToACharacter_test.py)

### 🐍 Python 1: BEATS 100% in O(n) Solution | Easy Logic — [`Solution0821_ShortestDistanceToACharacter.py`](./Solution0821_ShortestDistanceToACharacter.py)

#### 📝 Explanation

**🛠️ Approach**

Step 1: Collect positions of c in s.
Example: in "loveleetcode", the es are at positions [3, 5, 6, 11].
Step 2: Build result array.
For each index i in s:
If s[i] == c, distance is 0.
Otherwise, compute the distance to the closest c by checking:
The previous occurrence of c (if it exists).
The next occurrence of c (if it exists).
Append the smaller of the two distances.
Return the result list.

---

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/shortest-distance-to-a-character/solutions/7154501/)_

```python
class Solution0821_ShortestDistanceToACharacter:
    def shortestToChar(self, s: str, c: str) -> List[int]:
        store = []
        count = 0
        res = []
        for i in range(len(s)):
            if s[i] == c:
                store.append(i)

        for i in range(len(s)):
            if s[i] == c:
                count += 1
                res.append(0)
            elif count == 0:
                res.append(abs(i - store[0]))
            elif count > 0 and count < len(store):
                if abs(i - store[count - 1]) < abs(i - store[count]):
                    res.append(abs(i - store[count - 1]))
                else:
                    res.append(abs(i - store[count]))
            elif count == len(store):
                res.append(abs(i - store[count - 1]))

        return res
```
