[← Back to Strings](../../README.md)

# 🧩 #2515 — Shortest Distance to Target String in a Circular Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** **circular** string array `words` and a string `target`. A **circular array** means that the array's end connects to the array's beginning.

  * Formally, the next element of `words[i]` is `words[(i + 1) % n]` and the previous element of `words[i]` is `words[(i - 1 + n) % n]`, where `n` is the length of `words`.



Starting from `startIndex`, you can move to either the next word or the previous word with `1` step at a time.

Return _the**shortest** distance needed to reach the string_ `target`. If the string `target` does not exist in `words`, return `-1`.

**Example 1:**
    
    
    **Input:** words = ["hello","i","am","leetcode","hello"], target = "hello", startIndex = 1
    **Output:** 1
    **Explanation:** We start from index 1 and can reach "hello" by
    - moving 3 units to the right to reach index 4.
    - moving 2 units to the left to reach index 4.
    - moving 4 units to the right to reach index 0.
    - moving 1 unit to the left to reach index 0.
    The shortest distance to reach "hello" is 1.
    

**Example 2:**
    
    
    **Input:** words = ["a","b","leetcode"], target = "leetcode", startIndex = 0
    **Output:** 1
    **Explanation:** We start from index 0 and can reach "leetcode" by
    - moving 2 units to the right to reach index 2.
    - moving 1 unit to the left to reach index 2.
    The shortest distance to reach "leetcode" is 1.

**Example 3:**
    
    
    **Input:** words = ["i","eat","leetcode"], target = "ate", startIndex = 0
    **Output:** -1
    **Explanation:** Since "ate" does not exist in words, we return -1.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `words[i]` and `target` consist of only lowercase English letters.
  * `0 <= startIndex < words.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1_test.py`](../../../../../../test/python/strings/lc_2515_shortest_distance_to_target_string_in_a_circular_array/Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1_test.py) · [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2_test.py`](../../../../../../test/python/strings/lc_2515_shortest_distance_to_target_string_in_a_circular_array/Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2_test.py) · [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3_test.py`](../../../../../../test/python/strings/lc_2515_shortest_distance_to_target_string_in_a_circular_array/Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1.py`](./Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1.py)

```python
class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1:
    def closestTarget(
        self, words: List[str], target: str, startIndex: int
    ) -> int:
        ans = n = len(words)
        for i, word in enumerate(words):
            if word == target:
                ans = min(ans, abs(i - startIndex), n - abs(i - startIndex))
        return ans if ans < n else -1
```

### 🐍 Python 2: Bidirectional search|beats 100% — [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2.py`](./Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Finding the shortest distance in a circular array using bidirectional search.
Implementations: C++, Python
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|words|`
2. Initialize `d=0`
3. Proceed the loop:

4. Python code is added using the similar argument but with less iterations, say change `n` into `n2=n//2+1`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\sum_{w \in words}|w|)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 0ms**

**Python|0ms**

_Explanation source: [original post](https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/solutions/7914854/)_

```python
class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2:
    def closestTarget(self, words: List[str], target: str, startIndex: int) -> int:
        n=len(words)
        n2=n//2+1
        for d in range(n2):
            l=startIndex-d if startIndex>=d else n+startIndex-d
            r=startIndex+d-n if startIndex+d>=n else startIndex+d
            if words[l]==target or words[r]==target: return d
        return -1
```

### 🐍 Python 3: Python 3   ||   two loops, one pass   ||   T/S: 99% / 99% — [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3.py`](./Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/submissions/1978898598/](https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/submissions/1978898598/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(words)`.

_Explanation source: [original post](https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/solutions/2950712/)_

```python
class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3:
    def closetTarget(self, words: List[str], 
                           target: str, startIndex: int) -> int:
        n = len(words)

        for left in range(n):
            if words[(startIndex + left) %n] == target: break
        else: return -1    

        for right in range(n):
            if words[(startIndex - right)%n] == target: break

        return  min(left, right)
```
