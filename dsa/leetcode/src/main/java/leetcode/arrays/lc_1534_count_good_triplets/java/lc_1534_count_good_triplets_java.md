<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1534 — Count Good Triplets

### *Arrays, Hashing & Greedy · Array, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1534** | 🟢 Easy | Array, Enumeration | [`Solution1534_CountGoodTriplets_Approach1.java`](./Solution1534_CountGoodTriplets_Approach1.java) · [`Solution1534_CountGoodTriplets_Approach2.java`](./Solution1534_CountGoodTriplets_Approach2.java) · [`Solution1534_CountGoodTriplets_Approach3.java`](./Solution1534_CountGoodTriplets_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-good-triplets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1534_CountGoodTriplets_Approach1.java`](./Solution1534_CountGoodTriplets_Approach1.java)

```java
import java.util.*;

public class Solution1534_CountGoodTriplets_Approach1 {

    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        int n = arr.length, cnt = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                for (int k = j + 1; k < n; ++k) {
                    if (
                        Math.abs(arr[i] - arr[j]) <= a &&
                        Math.abs(arr[j] - arr[k]) <= b &&
                        Math.abs(arr[i] - arr[k]) <= c
                    ) {
                        ++cnt;
                    }
                }
            }
        }
        return cnt;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1534_CountGoodTriplets_Approach2.java`](./Solution1534_CountGoodTriplets_Approach2.java)

```java
import java.util.*;

public class Solution1534_CountGoodTriplets_Approach2 {

    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        int ans = 0, n = arr.length;
        int[] sum = new int[1001];
        for (int j = 0; j < n; ++j) {
            for (int k = j + 1; k < n; ++k) {
                if (Math.abs(arr[j] - arr[k]) <= b) {
                    int lj = arr[j] - a, rj = arr[j] + a;
                    int lk = arr[k] - c, rk = arr[k] + c;
                    int l = Math.max(0, Math.max(lj, lk)), r = Math.min(
                        1000,
                        Math.min(rj, rk)
                    );
                    if (l <= r) {
                        if (l == 0) {
                            ans += sum[r];
                        } else {
                            ans += sum[r] - sum[l - 1];
                        }
                    }
                }
            }
            for (int k = arr[j]; k <= 1000; ++k) {
                ++sum[k];
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: 🔥🌀 NARUTO VIDEO ROCK LEE 🔥🌀 - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠 — [`Solution1534_CountGoodTriplets_Approach3.java`](./Solution1534_CountGoodTriplets_Approach3.java)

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

```java
import java.util.*;

public class Solution1534_CountGoodTriplets_Approach3 {
    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        int goodTriplets = 0;
        int length = arr.length;

        for (int i = 0; i < length; i++) {
            for (int j = i + 1; j < length; j++) {
                if (Math.abs(arr[i] - arr[j]) <= a) {
                    for (int k = j + 1; k < length; k++) {
                        if (Math.abs(arr[j] - arr[k]) <= b &&
                            Math.abs(arr[i] - arr[k]) <= c) {
                            goodTriplets++;
                            // 🥋 Rock Lee: "Training pays off—one combo at a time!" 💥
                        }
                    }
                }
            }
        }

        return goodTriplets;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1534_CountGoodTriplets_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1534_count_good_triplets/java/Solution1534_CountGoodTriplets_Approach1Test.java)
- [`Solution1534_CountGoodTriplets_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1534_count_good_triplets/java/Solution1534_CountGoodTriplets_Approach2Test.java)
- [`Solution1534_CountGoodTriplets_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1534_count_good_triplets/java/Solution1534_CountGoodTriplets_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
