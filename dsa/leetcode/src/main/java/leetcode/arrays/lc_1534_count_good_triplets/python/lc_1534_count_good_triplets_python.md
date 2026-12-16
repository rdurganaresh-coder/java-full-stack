[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1534 — Count Good Triplets (Python)

## 📖 Problem Statement

Given an array of integers `arr`, and three integers `a`, `b` and `c`. You need to find the number of good triplets.

A triplet `(arr[i], arr[j], arr[k])` is **good** if the following conditions are true:

  * `0 <= i < j < k < arr.length`
  * `|arr[i] - arr[j]| <= a`
  * `|arr[j] - arr[k]| <= b`
  * `|arr[i] - arr[k]| <= c`



Where `|x|` denotes the absolute value of `x`.

Return _the number of good triplets_.

**Example 1:**
    
    

    **Input:** arr = [3,0,1,1,9,7], a = 7, b = 2, c = 3

    **Output:** 4

    **Explanation:** There are 4 good triplets: [(3,0,1), (3,0,1), (3,1,1), (0,1,1)].

    

**Example 2:**
    
    

    **Input:** arr = [1,1,2,2,3], a = 0, b = 0, c = 1

    **Output:** 0

    **Explanation:** No triplet satisfies all conditions.

    

**Constraints:**

  * `3 <= arr.length <= 100`
  * `0 <= arr[i] <= 1000`
  * `0 <= a, b, c <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1534_CountGoodTriplets_Approach1_test.py`](../../../../../../test/python/arrays/lc_1534_count_good_triplets/Solution1534_CountGoodTriplets_Approach1_test.py) · [`Solution1534_CountGoodTriplets_Approach2_test.py`](../../../../../../test/python/arrays/lc_1534_count_good_triplets/Solution1534_CountGoodTriplets_Approach2_test.py) · [`Solution1534_CountGoodTriplets_Approach3_test.py`](../../../../../../test/python/arrays/lc_1534_count_good_triplets/Solution1534_CountGoodTriplets_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1534_CountGoodTriplets_Approach1.py`](./Solution1534_CountGoodTriplets_Approach1.py)

```python
class Solution1534_CountGoodTriplets_Approach1:
    def countGoodTriplets(self, arr: List[int], a: int, b: int, c: int) -> int:
        n = len(arr)
        cnt = 0
        for i in range(n):
            for j in range(i + 1, n):
                for k in range(j + 1, n):
                    if (
                        abs(arr[i] - arr[j]) <= a
                        and abs(arr[j] - arr[k]) <= b
                        and abs(arr[i] - arr[k]) <= c
                    ):
                        cnt += 1
        return cnt
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1534_CountGoodTriplets_Approach2.py`](./Solution1534_CountGoodTriplets_Approach2.py)

```python
class Solution1534_CountGoodTriplets_Approach2:
    def countGoodTriplets(self, arr: List[int], a: int, b: int, c: int) -> int:
        ans = 0
        n = len(arr)
        total = [0] * 1001
        for j in range(n):
            for k in range(j + 1, n):
                if abs(arr[j] - arr[k]) <= b:
                    lj, rj = arr[j] - a, arr[j] + a
                    lk, rk = arr[k] - c, arr[k] + c
                    l = max(0, lj, lk)
                    r = min(1000, rj, rk)
                    if l <= r:
                        ans += total[r] if l == 0 else total[r] - total[l - 1]
            for k in range(arr[j], 1001):
                total[k] += 1

        return ans
```

### 🐍 Python 3: 🔥🌀 NARUTO VIDEO ROCK LEE 🔥🌀 - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠 — [`Solution1534_CountGoodTriplets_Approach3.py`](./Solution1534_CountGoodTriplets_Approach3.py)

#### 📝 Explanation

>💬 I've taken your feedback and tried to shape the content accordingly! 👊

**🥋 **Count Good Triplets — Rock Lee Style!**

**🎬 **Another Day in the Shinobi World**

🎤
Welcome back, shinobi! 💥 Today’s mission might look intense, but trust me—it’s nothing a little **hard work and clean logic** can’t conquer 💪

This is **LeetCode 1534: Count Good Triplets**.
And your sensei for this problem? The unstoppable taijutsu king—**Rock Lee**! 🍃

> 🎙️ Rock Lee: *“Hard work beats talent when talent doesn’t work hard!”* 💥💪

---

**📜 **The Mission Brief (Problem Overview)**

You are given:
- An integer array `arr`
- Three integers: `a`, `b`, and `c`

Your task is to count how many **triplets (i, j, k)** satisfy all of the following:

1. `0 <= i < j < k < arr.length`
2. `|arr[i] - arr[j]| <= a`
3. `|arr[j] - arr[k]| <= b`
4. `|arr[i] - arr[k]| <= c`

🥷 Sounds tricky? Let’s break it down with logic and discipline.

---

**🔍 **What’s the Real Goal? (Simplified Task)**

🎤
We need to find **all triplets** that:
- Appear in the correct order (i < j < k)
- Have values with limited difference (as per `a`, `b`, `c`)

> 🥋 Rock Lee: *"Like forming a balanced squad—compatibility and sequence both matter!"* 👊

---

**🔢 **How We Approach This (Using Loops)**

> 🥋 Rock Lee: *"If I can't solve it directly, I will train harder and go one by one!"* 💨

Here’s the plan:

1. Loop through each index `i`
2. For every `i`, try each `j > i`
3. For each `j`, try every `k > j`
4. Check if:
   - `|arr[i] - arr[j]| <= a`
   - `|arr[j] - arr[k]| <= b`
   - `|arr[i] - arr[k]| <= c`
5. If all conditions pass ➡️ **count it**

That’s the **brute-force but correct** strategy 💪

---

**🧠 **Understanding i, j, k Selection – With Structure**

🎤
The way we pick `i`, `j`, `k` is crucial to follow `i < j < k`.

This guarantees:
- ✔️ Triplet order is valid (`i < j < k`)
- ❌ No repeat or reverse triplets
- ✅ Every possible valid combination is checked

> 🥋 Rock Lee: *"No skipping steps. No looking back. We go forward with discipline!"* 🥾

---

**🧾 **Example Walkthrough**

Let’s say:

We’ll run through all possible (i, j, k) and see which satisfy the 3 conditions.

---

**🔁 **Dry Run Table – Triplet Validation**

| i | j | k | Triplet     | Check                                      | Result       |
|---|---|---|-------------|---------------------------------------------|--------------|
| 0 | 1 | 2 | (3, 0, 1)   | ✅ All conditions pass                      | ✅ Good       |
| 0 | 1 | 3 | (3, 0, 1)   | ✅ Same as above                            | ✅ Good       |
| 0 | 2 | 3 | (3, 1, 1)   | ✅ All pass                                 | ✅ Good       |
| 1 | 2 | 3 | (0, 1, 1)   | ✅ All pass                                 | ✅ Good       |
| … | … | … | …           | Some fail, but above 4 pass                |              |

🎯 **Total = 4 good triplets**

> 🥋 Rock Lee: *"Every valid triplet is like one more push-up—building strength one rep at a time!"* 💪

---

**💻 Code**

---

**⏱️ **Time & Space Complexity**

🕒 **Time Complexity**: `O(n^3)` – We’re using 3 nested loops to go through every possible triplet.
💾 **Space Complexity**: `O(1)` – Only using one counter for the result.

> 🥋 Rock Lee: *"Triple nested loop? Bring it on. I’m built for this kind of grind!"* 🔥

---

**✅ **Wrap-Up**

🎤
We just solved this mission **Lee-style**:

- No tricks, just solid understanding.
- Used ordered nested loops to build valid triplets.
- Carefully checked all conditions.
- Validated with dry runs and code across 4 languages.

> 🥋 Rock Lee: *"A hero isn’t born in one day. Every good triplet you find is another victory for effort!"* 🏅

So keep coding, shinobi.
And remember: **Hard work always wins.** 💪🔥

**PLEASE UPVOTE 🌀👍🏻🍜**

**[Learning and sharing as I go. If you're into that and trying to stay consistent too — come along 🍜, playlist’s up 🔗](https://www.youtube.com/playlist?list=PL4DTkjaxCA5vSLnrA8N2K_d06m3v3P4Kw)**

_Explanation source: [original post](https://leetcode.com/problems/count-good-triplets/solutions/6648390/)_

```python
class Solution1534_CountGoodTriplets_Approach3:
    def countGoodTriplets(self, arr: List[int], a: int, b: int, c: int) -> int:
        good_triplets = 0
        length = len(arr)

        for i in range(length):  # i is the first index
            for j in range(i + 1, length):  # j must be after i
                if abs(arr[i] - arr[j]) <= a:  # first condition check
                    for k in range(j + 1, length):  # k must be after j
                        # Check all three conditions
                        if abs(arr[j] - arr[k]) <= b and abs(arr[i] - arr[k]) <= c:
                            good_triplets += 1
                            # 🥋 Rock Lee: "Another success from persistence!" 🥳

        return good_triplets
```
