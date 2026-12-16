[← Back to Strings](../../README.md)

# 🧩 #1629 — Slowest Key (Python)

## 📖 Problem Statement

A newly designed keypad was tested, where a tester pressed a sequence of `n` keys, one at a time.

You are given a string `keysPressed` of length `n`, where `keysPressed[i]` was the `i^th` key pressed in the testing sequence, and a sorted list `releaseTimes`, where `releaseTimes[i]` was the time the `i^th` key was released. Both arrays are **0-indexed**. The `0^th` key was pressed at the time `0`, and every subsequent key was pressed at the **exact** time the previous key was released.

The tester wants to know the key of the keypress that had the **longest duration**. The `i^th`^ keypress had a **duration** of `releaseTimes[i] - releaseTimes[i - 1]`, and the `0^th` keypress had a duration of `releaseTimes[0]`.

Note that the same key could have been pressed multiple times during the test, and these multiple presses of the same key **may not** have had the same **duration**.

_Return the key of the keypress that had the**longest duration**. If there are multiple such keypresses, return the lexicographically largest key of the keypresses._

**Example 1:**
    
    
    **Input:** releaseTimes = [9,29,49,50], keysPressed = "cbcd"
    **Output:** "c"
    **Explanation:** The keypresses were as follows:
    Keypress for 'c' had a duration of 9 (pressed at time 0 and released at time 9).
    Keypress for 'b' had a duration of 29 - 9 = 20 (pressed at time 9 right after the release of the previous character and released at time 29).
    Keypress for 'c' had a duration of 49 - 29 = 20 (pressed at time 29 right after the release of the previous character and released at time 49).
    Keypress for 'd' had a duration of 50 - 49 = 1 (pressed at time 49 right after the release of the previous character and released at time 50).
    The longest of these was the keypress for 'b' and the second keypress for 'c', both with duration 20.
    'c' is lexicographically larger than 'b', so the answer is 'c'.
    

**Example 2:**
    
    
    **Input:** releaseTimes = [12,23,36,46,62], keysPressed = "spuda"
    **Output:** "a"
    **Explanation:** The keypresses were as follows:
    Keypress for 's' had a duration of 12.
    Keypress for 'p' had a duration of 23 - 12 = 11.
    Keypress for 'u' had a duration of 36 - 23 = 13.
    Keypress for 'd' had a duration of 46 - 36 = 10.
    Keypress for 'a' had a duration of 62 - 46 = 16.
    The longest of these was the keypress for 'a' with duration 16.

**Constraints:**

  * `releaseTimes.length == n`
  * `keysPressed.length == n`
  * `2 <= n <= 1000`
  * `1 <= releaseTimes[i] <= 10^9`
  * `releaseTimes[i] < releaseTimes[i+1]`
  * `keysPressed` contains only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1629_SlowestKey_test.py`](../../../../../../test/python/strings/lc_1629_slowest_key/Solution1629_SlowestKey_test.py)

### 🐍 Python 1: Beats 100% || simple || 0ms solution... — [`Solution1629_SlowestKey.py`](./Solution1629_SlowestKey.py)

#### 📝 Explanation

**Intuition**

The problem requires us to determine which key was pressed for the longest duration. If multiple keys have the same duration, we return the lexicographically largest one.

To solve this, we need to compute the duration for each key press and track the key with the maximum duration.

**Approach**

1. Initialize `prev_time = 0`, `max_time = 0`, and `slowest_key = ""`.
2. Iterate through `releaseTimes` and `keysPressed`:
   - Compute the `current_time` as the difference between the current release time and `prev_time`.
   - If `current_time` is greater than `max_time`, update `max_time` and set `slowest_key` to the current key.
   - If `current_time` is equal to `max_time`, update `slowest_key` only if the current key is lexicographically larger.
   - Update `prev_time` to the current release time.
3. Return `slowest_key`.

**Complexity**

- **Time complexity:**
  $$O(n)$$, where $$n$$ is the length of `keysPressed`. We iterate once through the list.

- **Space complexity:**
  $$O(1)$$, since we only use a few integer and string variables.

_Explanation source: [original post](https://leetcode.com/problems/slowest-key/solutions/6575174/)_

```python
class Solution1629_SlowestKey:
    def slowestKey(self, releaseTimes: List[int], keysPressed: str) -> str:
        prev_time = 0
        max_time = 0
        slowest_key = ""

        for i in range(len(keysPressed)):
            current_time = releaseTimes[i] - prev_time
            if current_time > max_time or (current_time == max_time and keysPressed[i] > slowest_key):
                slowest_key = keysPressed[i]
                max_time = current_time
            prev_time = releaseTimes[i]

        return slowest_key
```
