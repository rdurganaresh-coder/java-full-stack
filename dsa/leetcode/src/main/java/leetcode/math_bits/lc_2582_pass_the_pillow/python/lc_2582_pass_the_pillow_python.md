[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2582 — Pass the Pillow (Python)

## 📖 Problem Statement

There are `n` people standing in a line labeled from `1` to `n`. The first person in the line is holding a pillow initially. Every second, the person holding the pillow passes it to the next person standing in the line. Once the pillow reaches the end of the line, the direction changes, and people continue passing the pillow in the opposite direction.

  * For example, once the pillow reaches the `n^th` person they pass it to the `n - 1^th` person, then to the `n - 2^th` person and so on.



Given the two positive integers `n` and `time`, return _the index of the person holding the pillow after_`time` _seconds_.

**Example 1:**
    
    
    **Input:** n = 4, time = 5
    **Output:** 2
    **Explanation:** People pass the pillow in the following way: 1 -> 2 -> 3 -> 4 -> 3 -> 2.
    After five seconds, the 2^nd person is holding the pillow.
    

**Example 2:**
    
    
    **Input:** n = 3, time = 2
    **Output:** 3
    **Explanation:** People pass the pillow in the following way: 1 -> 2 -> 3.
    After two seconds, the 3^r^d person is holding the pillow.
    

**Constraints:**

  * `2 <= n <= 1000`
  * `1 <= time <= 1000`



**Note:** This question is the same as [ 3178: Find the Child Who Has the Ball After K Seconds.](https://leetcode.com/problems/find-the-child-who-has-the-ball-after-k-seconds/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution2582_PassThePillow_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2582_pass_the_pillow/Solution2582_PassThePillow_Approach1_test.py) · [`Solution2582_PassThePillow_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2582_pass_the_pillow/Solution2582_PassThePillow_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2582_PassThePillow_Approach1.py`](./Solution2582_PassThePillow_Approach1.py)

```python
class Solution2582_PassThePillow_Approach1:
    def passThePillow(self, n: int, time: int) -> int:
        current_pillow_position = 1
        current_time = 0
        direction = 1
        while current_time < time:
            if 0 < current_pillow_position + direction <= n:
                current_pillow_position += direction
                current_time += 1
            else:
                # Reverse the direction if the next position is out of bounds
                direction *= -1
        return current_pillow_position
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2582_PassThePillow_Approach2.py`](./Solution2582_PassThePillow_Approach2.py)

```python
class Solution2582_PassThePillow_Approach2:
    def passThePillow(self, n, time):
        # Calculate the number of complete rounds of pillow passing
        full_rounds = time // (n - 1)

        # Calculate the remaining time after complete rounds
        extra_time = time % (n - 1)

        # Determine the position of the person holding the pillow
        # If full_rounds is even, the pillow is moving forward.
        # If full_rounds is odd, the pillow is moving backward.
        if full_rounds % 2 == 0:
            return extra_time + 1  # Position when moving forward
        else:
            return n - extra_time  # Position when moving backward
```
