[← Back to Dynamic Programming](../../README.md)

# 🧩 #466 — Count The Repetitions (Python)

## 📖 Problem Statement

We define `str = [s, n]` as the string `str` which consists of the string `s` concatenated `n` times.

  * For example, `str == ["abc", 3] =="abcabcabc"`.



We define that string `s1` can be obtained from string `s2` if we can remove some characters from `s2` such that it becomes `s1`.

  * For example, `s1 = "abc"` can be obtained from `s2 = "ab** _dbe_** c"` based on our definition by removing the bolded underlined characters.



You are given two strings `s1` and `s2` and two integers `n1` and `n2`. You have the two strings `str1 = [s1, n1]` and `str2 = [s2, n2]`.

Return _the maximum integer_`m` _such that_`str = [str2, m]`_can be obtained from_`str1`.

**Example 1:**
    
    
    **Input:** s1 = "acb", n1 = 4, s2 = "ab", n2 = 2
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** s1 = "acb", n1 = 1, s2 = "acb", n2 = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 100`
  * `s1` and `s2` consist of lowercase English letters.
  * `1 <= n1, n2 <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0466_CountTheRepetitions_test.py`](../../../../../../test/python/dp/lc_0466_count_the_repetitions/Solution0466_CountTheRepetitions_test.py)

### 🐍 Python 1: Count the Repetitions. — [`Solution0466_CountTheRepetitions.py`](./Solution0466_CountTheRepetitions.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-the-repetitions/solutions/7680695/)_

```python
class Solution0466_CountTheRepetitions:
    def getMaxRepetitions(self, s1: str, n1: int, s2: str, n2: int) -> int:
        # Early exit if s1 is too small to contain s2
        if n1 == 0:
            return 0

        s1_count, s2_count, index = 0, 0, 0
        recall = {}

        # Process s1 n1 times
        while s1_count < n1:
            s1_count += 1
            for char in s1:
                if char == s2[index]:
                    index += 1
                if index == len(s2):
                    s2_count += 1
                    index = 0

            # Detect and handle loops
            if index in recall:
                prev_s1_count, prev_s2_count = recall[index]
                loop_s1_count = s1_count - prev_s1_count
                loop_s2_count = s2_count - prev_s2_count

                # Calculate how many times the loop can repeat
                remaining_loops = (n1 - s1_count) // loop_s1_count
                s1_count += remaining_loops * loop_s1_count
                s2_count += remaining_loops * loop_s2_count

            recall[index] = (s1_count, s2_count)

        return s2_count // n2
```
