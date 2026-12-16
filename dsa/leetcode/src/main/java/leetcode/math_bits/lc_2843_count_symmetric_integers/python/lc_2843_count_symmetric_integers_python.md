[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2843 — Count Symmetric Integers (Python)

## 📖 Problem Statement

You are given two positive integers `low` and `high`.

An integer `x` consisting of `2 * n` digits is **symmetric** if the sum of the first `n` digits of `x` is equal to the sum of the last `n` digits of `x`. Numbers with an odd number of digits are never symmetric.

Return _the**number of symmetric** integers in the range_ `[low, high]`.

**Example 1:**
    
    
    **Input:** low = 1, high = 100
    **Output:** 9
    **Explanation:** There are 9 symmetric integers between 1 and 100: 11, 22, 33, 44, 55, 66, 77, 88, and 99.
    

**Example 2:**
    
    
    **Input:** low = 1200, high = 1230
    **Output:** 4
    **Explanation:** There are 4 symmetric integers between 1200 and 1230: 1203, 1212, 1221, and 1230.
    

**Constraints:**

  * `1 <= low <= high <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2843_CountSymmetricIntegers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2843_count_symmetric_integers/Solution2843_CountSymmetricIntegers_Approach1_test.py) · [`Solution2843_CountSymmetricIntegers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2843_count_symmetric_integers/Solution2843_CountSymmetricIntegers_Approach2_test.py) · [`Solution2843_CountSymmetricIntegers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2843_count_symmetric_integers/Solution2843_CountSymmetricIntegers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2843_CountSymmetricIntegers_Approach1.py`](./Solution2843_CountSymmetricIntegers_Approach1.py)

```python
class Solution2843_CountSymmetricIntegers_Approach1:
    def countSymmetricIntegers(self, low: int, high: int) -> int:
        res = 0
        for a in range(low, high + 1):
            if a < 100 and a % 11 == 0:
                res += 1
            if 1000 <= a < 10000:
                left = a // 1000 + a % 1000 // 100
                right = a % 100 // 10 + a % 10
                if left == right:
                    res += 1
        return res
```

### 🐍 Python 2: 🔥🌀 NARUTO VIDEO & SHORTS 🔥🌀: STEP BY STEP SIMPLE EASIEST EXPLANATION🧠 — [`Solution2843_CountSymmetricIntegers_Approach2.py`](./Solution2843_CountSymmetricIntegers_Approach2.py)

#### 📝 Explanation

> VIDEO: Covered problem breakdown, symmetric number rules, example walkthroughs, code logic, dry run, and complexity. 👇🏻

**OR INSHORT 👇🏻 - within 30 sec ⚡ Dattebayo!**

**🍥 Naruto-Style Mission: Count Symmetric Integers (LeetCode 2843)**

**🎯 Mission Scroll 🪶**

👤 **Assigned to:** You, rookie genin of the Hidden Leaf
📜 **Mission Brief by Kakashi-sensei:**
You’re given two numbers:
👶 `low` → starting point
🧓 `high` → ending point

Your task is to **count how many numbers between them are "symmetric."**

**🤔 So... What is a **Symmetric Integer**?**

Imagine a number. For example: **1221**
It has **even digits (4 digits)**.

Now slice it **in the middle**:

👉 Add first part: 1 + 2 = **3**
👉 Add second part: 2 + 1 = **3**
💥 Both parts have **equal sum** → It’s a **symmetric integer** ✅

**❌ Numbers with **odd digits** are **automatically disqualified!**

Why? Because you **can’t divide them evenly into 2 halves.**

Example:
**123 → ❌ Can't split evenly → Not symmetric**
(e.g., `123` — nope, too asymmetrical, even Sasuke wouldn’t balance that chakra)

---

**👀 Let's Visualize with an Example (like a chakra grid)**

👇 Say you're given this mission:

Let’s summon a chakra chart! 🧮

| 🧾 Number | 💡 Split | ☯️ Left Sum | ☯️ Right Sum | ✅ Symmetric? |
|----------|----------|-------------|--------------|----------------|
| 1200     | 12 | 00   | 1+2 = 3     | 0+0 = 0       | ❌ No         |
| 1203     | 12 | 03   | 1+2 = 3     | 0+3 = 3       | ✅ Yes        |
| 1212     | 12 | 12   | 1+2 = 3     | 1+2 = 3       | ✅ Yes        |
| 1221     | 12 | 21   | 1+2 = 3     | 2+1 = 3       | ✅ Yes        |
| 1230     | 12 | 30   | 1+2 = 3     | 3+0 = 3       | ✅ Yes        |

🔚 Mission output: **4 symmetric numbers**

---

**🧠 Shinobi Thoughts That Might Pop Up**

🎒 *Q: “What’s the easiest way to check symmetry?”*
> Use **String Jutsu** → Convert number to string, split in half, sum digits.

🎒 *Q: “Can we just brute-force?”*
> Yes! Even Shikamaru would approve. The range is small (max 10,000), so no chakra burnout.

---

**⚔️ Shikamaru’s Strategy**

🧩 Step-by-step:

1. Loop from `low` to `high`
2. Skip number if it has **odd digits**
   (“Troublesome… not symmetric.”)
3. Split the string in half
4. Sum left & right parts
5. If both are equal ➡️ Count it!

---

**🧪 Let’s Summon Code🍥🔥**

---

**🔍 Chakra-Level Dry Run: `num = 1221`**

1. `str = "1221"`
2. `half = 2`
3. Left = `1 + 2 = 3`
4. Right = `2 + 1 = 3`
5. ✅ Equal chakra balance → count++

---

**📈 Time & Space Complexity (Explained Like Naruto Talks to Konohamaru)**

| Thing | What It Means | Value |
|-------|----------------|--------|
| ⏱️ Time | Looping through each number and checking its chakra balance | `O(n * d)` where n = range size, d = digit count (max 5) |
| 🧠 Space | Just storing counters and string | `O(1)` extra space |

> 🍜 "It’s simple, Konohamaru! We’re just checking each number's symmetry like checking if shadow clones are balanced!" – Naruto

---

**📝 Summary (Sakura’s Report to Kakashi)**

✅ Count numbers between `low` and `high`
✅ Check if they have even digits
✅ Split and compare digit sums
✅ Return how many have balanced chakra

---

**[Learning and sharing as I go. If you're into that and trying to stay consistent too — come along 🍜, playlist’s up 🔗](https://www.youtube.com/playlist?list=PL4DTkjaxCA5vSLnrA8N2K_d06m3v3P4Kw)**

**⚡ [30-sec quick grasp -> You're already here! (SHORTS)](https://youtube.com/shorts/UL9Kq7FENgc?si=Z2CURVeObLsedfli)**

**PLEASE UPVOTE 🌀👍🏻**

_Explanation source: [original post](https://leetcode.com/problems/count-symmetric-integers/solutions/6637920/)_

```python
class Solution2843_CountSymmetricIntegers_Approach2:
    def countSymmetricIntegers(self, low: int, high: int) -> int:
        count = 0  # 🍜 Mission count

        for num in range(low, high + 1):
            s = str(num)  # 🔍 Naruto's string transformation no jutsu
            n = len(s)

            if n % 2 != 0:
                continue  # ☠️ Odd-digit numbers are not balanced, skip

            half = n // 2
            left = sum(int(s[i]) for i in range(half))  # ⬅️ Left chakra
            right = sum(int(s[i]) for i in range(half, n))  # ➡️ Right chakra

            if left == right:
                count += 1  # ✅ Symmetry detected, add to mission count

        return count
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2843_CountSymmetricIntegers_Approach3.py`](./Solution2843_CountSymmetricIntegers_Approach3.py)

#### 📝 Explanation

---
---

---

**Intuition**

The problem asks us to count "symmetric integers" within a given range. A symmetric integer has an even number of digits and the sum of the first half of its digits is equal to the sum of the second half.
So, the idea is to:
- Iterate through the given range.
- Skip numbers with an odd number of digits.
- For the rest, split the number into two halves and compare the digit sums.

---

**Approach**

1. Iterate from `low` to `high`.
2. For each number, count its digits.
3. Skip if it has an odd number of digits.
4. Extract the digits from both halves and compute their sums.
5. If the sums are equal, increase the counter.

---

**Complexity**

- **Time complexity:**
  $$O(n \cdot d)$$, where \( n \) is the size of the range and \( d \) is the number of digits (since we process each digit of each number).

- **Space complexity:**
  $$O(1)$$, since we only use constant extra space regardless of input size.

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-symmetric-integers/solutions/6638441/)_

```python
class Solution2843_CountSymmetricIntegers_Approach3:
    def countSymmetricIntegers(self, low: int, high: int) -> int:
        count = 0
        for num in range(low, high + 1):
            s = str(num)
            if len(s) % 2 == 0:
                mid = len(s) // 2
                if sum(map(int, s[:mid])) == sum(map(int, s[mid:])):
                    count += 1
        return count
```
