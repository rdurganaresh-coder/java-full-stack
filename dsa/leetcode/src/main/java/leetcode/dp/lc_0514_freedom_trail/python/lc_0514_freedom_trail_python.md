[← Back to Dynamic Programming](../../README.md)

# 🧩 #514 — Freedom Trail (Python)

## 📖 Problem Statement

In the video game Fallout 4, the quest **"Road to Freedom"** requires players to reach a metal dial called the **"Freedom Trail Ring"** and use the dial to spell a specific keyword to open the door.

Given a string `ring` that represents the code engraved on the outer ring and another string `key` that represents the keyword that needs to be spelled, return _the minimum number of steps to spell all the characters in the keyword_.

Initially, the first character of the ring is aligned at the `"12:00"` direction. You should spell all the characters in `key` one by one by rotating `ring` clockwise or anticlockwise to make each character of the string key aligned at the `"12:00"` direction and then by pressing the center button.

At the stage of rotating the ring to spell the key character `key[i]`:

  1. You can rotate the ring clockwise or anticlockwise by one place, which counts as **one step**. The final purpose of the rotation is to align one of `ring`'s characters at the `"12:00"` direction, where this character must equal `key[i]`.
  2. If the character `key[i]` has been aligned at the `"12:00"` direction, press the center button to spell, which also counts as **one step**. After the pressing, you could begin to spell the next character in the key (next stage). Otherwise, you have finished all the spelling.



**Example 1:**

![](../java/images/lc_0514_freedom_trail_img1.jpg)
    
    
    **Input:** ring = "godding", key = "gd"
    **Output:** 4
    **Explanation:**
    For the first key character 'g', since it is already in place, we just need 1 step to spell this character. 
    For the second key character 'd', we need to rotate the ring "godding" anticlockwise by two steps to make it become "ddinggo".
    Also, we need 1 more step for spelling.
    So the final output is 4.
    

**Example 2:**
    
    
    **Input:** ring = "godding", key = "godding"
    **Output:** 13
    

**Constraints:**

  * `1 <= ring.length, key.length <= 100`
  * `ring` and `key` consist of only lower case English letters.
  * It is guaranteed that `key` could always be spelled by rotating `ring`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0514_FreedomTrail_Approach1_test.py`](../../../../../../test/python/dp/lc_0514_freedom_trail/Solution0514_FreedomTrail_Approach1_test.py) · [`Solution0514_FreedomTrail_Approach2_test.py`](../../../../../../test/python/dp/lc_0514_freedom_trail/Solution0514_FreedomTrail_Approach2_test.py) · [`Solution0514_FreedomTrail_Approach3_test.py`](../../../../../../test/python/dp/lc_0514_freedom_trail/Solution0514_FreedomTrail_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0514_FreedomTrail_Approach1.py`](./Solution0514_FreedomTrail_Approach1.py)

```python
class Solution0514_FreedomTrail_Approach1:
    def findRotateSteps(self, ring: str, key: str) -> int:
        ring_len = len(ring)
        key_len = len(key)

        # Find the minimum steps between two indexes of ring
        def count_steps(curr, next):
            steps_between = abs(curr - next)
            steps_around = ring_len - steps_between
            return min(steps_between, steps_around)

        # Find the minimum number of steps to spell the keyword
        def try_lock(ring_index, key_index, min_steps):
            # If we reach the end of the key, it has been spelled
            if key_index == len(key):
                return 0
            # For each occurrence of the character k[key_index] in ring
            # calculate the minimum steps from the ring_index of ring
            for i in range(len(ring)):
                if ring[i] == key[key_index]:
                    total_steps = count_steps(ring_index, i) + 1 + \
                                              try_lock(i, key_index + 1, inf)
                    min_steps = min(min_steps, total_steps)
            return min_steps

        return try_lock(0, 0, inf)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0514_FreedomTrail_Approach2.py`](./Solution0514_FreedomTrail_Approach2.py)

```python
class Solution0514_FreedomTrail_Approach2:
    def findRotateSteps(self, ring: str, key: str) -> int:
        ring_len = len(ring)
        key_len = len(key)
        best_steps = {}

        # Find the minimum steps between two indexes of ring
        def count_steps(curr, next):
            steps_between = abs(curr - next)
            steps_around = ring_len - steps_between
            return min(steps_between, steps_around)

        def try_lock(ring_index, key_index):
            # If we have already calculated this sub-problem, return result
            if (ring_index, key_index) in best_steps:
                return best_steps[(ring_index, key_index)]

            # If we reach the end of the keyword, it has been spelled
            if key_index == key_len:
                best_steps[(ring_index, key_index)] = 0
                return 0

            # For each occurrence of the character k[key_index] in ring
            # calculate the minimum steps from the ring_index of ring
            min_steps = inf
            for char_index in range(ring_len):
                if ring[char_index] == key[key_index]:
                    min_steps = min(min_steps, 
                                    count_steps(ring_index, char_index)
                                    + 1
                                    + try_lock(char_index, key_index + 1))

            best_steps[(ring_index, key_index)] = min_steps
            return min_steps

        return try_lock(0, 0)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0514_FreedomTrail_Approach3.py`](./Solution0514_FreedomTrail_Approach3.py)

```python
class Solution0514_FreedomTrail_Approach3:
    def findRotateSteps(self, ring: str, key: str) -> int:
        ring_len = len(ring)
        key_len = len(key)
        # Initialize values of best_steps to largest integer
        best_steps = [[inf] * (key_len + 1) for _ in range(ring_len)]

        # Find the minimum steps between two indexes of ring
        def count_steps(curr, next):
            steps_between = abs(curr - next)
            steps_around = ring_len - steps_between
            return min(steps_between, steps_around)

        # Initialize last column to 0 to represent the word has been spelled 
        for row in best_steps:
            row[key_len] = 0

        # For each occurrence of the character at key_index of key in ring
        # Stores minimum steps to the character from the ring_index of ring
        for key_index in range(key_len - 1, -1, -1):
            for ring_index in range(ring_len):
                for char_index in range(ring_len):
                    if ring[char_index] == key[key_index]:
                        best_steps[ring_index][key_index] = min(
                                best_steps[ring_index][key_index],
                                1 + count_steps(ring_index, char_index) 
                                + best_steps[char_index][key_index + 1])

        return best_steps[0][0]
```
