[← Back to Backtracking](../../README.md)

# 🧩 #401 — Binary Watch (Python)

## 📖 Problem Statement

A binary watch has 4 LEDs on the top to represent the hours (0-11), and 6 LEDs on the bottom to represent the minutes (0-59). Each LED represents a zero or one, with the least significant bit on the right.

  * For example, the below binary watch reads `"4:51"`.



![](../java/images/lc_0401_binary_watch_img1.jpg)

Given an integer `turnedOn` which represents the number of LEDs that are currently on (ignoring the PM), return _all possible times the watch could represent_. You may return the answer in **any order**.

The hour must not contain a leading zero.

  * For example, `"01:00"` is not valid. It should be `"1:00"`.



The minute must consist of two digits and may contain a leading zero.

  * For example, `"10:2"` is not valid. It should be `"10:02"`.



**Example 1:**
    
    
    **Input:** turnedOn = 1
    **Output:** ["0:01","0:02","0:04","0:08","0:16","0:32","1:00","2:00","4:00","8:00"]
    

**Example 2:**
    
    
    **Input:** turnedOn = 9
    **Output:** []
    

**Constraints:**

  * `0 <= turnedOn <= 10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0401_BinaryWatch_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0401_binary_watch/Solution0401_BinaryWatch_Approach1_test.py) · [`Solution0401_BinaryWatch_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0401_binary_watch/Solution0401_BinaryWatch_Approach2_test.py) · [`Solution0401_BinaryWatch_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0401_binary_watch/Solution0401_BinaryWatch_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0401_BinaryWatch_Approach1.py`](./Solution0401_BinaryWatch_Approach1.py)

```python
class Solution0401_BinaryWatch_Approach1:
    def readBinaryWatch(self, turnedOn: int) -> List[str]:
        ans = list()
        for h in range(12):
            for m in range(60):
                if bin(h).count("1") + bin(m).count("1") == turnedOn:
                    ans.append(f"{h}:{m:02d}")
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0401_BinaryWatch_Approach2.py`](./Solution0401_BinaryWatch_Approach2.py)

```python
class Solution0401_BinaryWatch_Approach2:
    def readBinaryWatch(self, turnedOn: int) -> List[str]:
        ans = list()
        for i in range(1024):
            h, m = (
                i >> 6,
                i & 0x3F,
            )  # Extract the high 4 bits and low 6 bits using bitwise operations
            if h < 12 and m < 60 and bin(i).count("1") == turnedOn:
                ans.append(f"{h}:{m:02d}")
        return ans
```

### 🐍 Python 3: 🌟 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0401_BinaryWatch_Approach3.py`](./Solution0401_BinaryWatch_Approach3.py)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

Here’s exactly how I solved it:

1. I loop hour from `0 to 11`.
2. I loop minute from `0 to 59`.
3. For each (hour, minute):

   * Count number of set bits in hour.
   * Count number of set bits in minute.
4. If total bits == `turnedOn`, I add this time.
5. Format rules:

   * Hour must NOT have leading zero.
   * Minute must always be 2 digits (use leading zero if needed).

That’s it. Clean and simple.

---

_Explanation source: [original post](https://leetcode.com/problems/binary-watch/solutions/7585352/)_

```python
class Solution0401_BinaryWatch_Approach3:
    def readBinaryWatch(self, turnedOn: int) -> List[str]:
        result = []

        for hour in range(12):

            for minute in range(60):

                if (bin(hour).count('1') + bin(minute).count('1')) == turnedOn:

                    time = f"{hour}:{minute:02d}"
                    result.append(time)

        return result
```
