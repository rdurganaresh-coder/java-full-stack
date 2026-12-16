<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1732 — Find the Highest Altitude

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1732** | 🟢 Easy | Array, Prefix Sum | [`Solution1732_FindTheHighestAltitude_Approach1.java`](./Solution1732_FindTheHighestAltitude_Approach1.java) · [`Solution1732_FindTheHighestAltitude_Approach2.java`](./Solution1732_FindTheHighestAltitude_Approach2.java) · [`Solution1732_FindTheHighestAltitude_Approach3.java`](./Solution1732_FindTheHighestAltitude_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-highest-altitude/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a biker going on a road trip. The road trip consists of `n + 1` points at various altitudes. The biker starts his trip on point `0` with altitude equal `0`.

You are given an integer array `gain` of length `n` where `gain[i]` is the **net gain in altitude** between points `i`​​​​​​ and `i + 1` for all (`0 <= i < n)`. Return _the**highest altitude** of a point._

**Example 1:**
    
    
    **Input:** gain = [-5,1,5,0,-7]
    **Output:** 1
    **Explanation:** The altitudes are [0,-5,-4,1,1,-6]. The highest is 1.
    

**Example 2:**
    
    
    **Input:** gain = [-4,-3,-2,-1,4,3,2]
    **Output:** 0
    **Explanation:** The altitudes are [0,-4,-7,-9,-10,-6,-3,-1]. The highest is 0.
    

**Constraints:**

  * `n == gain.length`
  * `1 <= n <= 100`
  * `-100 <= gain[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1732_FindTheHighestAltitude_Approach1.java`](./Solution1732_FindTheHighestAltitude_Approach1.java)

```java
import java.util.*;

public class Solution1732_FindTheHighestAltitude_Approach1 {
  public int largestAltitude(int[] gain) {
    int currentAltitude = 0;
    // Highest altitude currently is 0.
    int highestPoint = currentAltitude;

    for (int altitudeGain : gain) {
      // Adding the gain in altitude to the current altitude.
      currentAltitude += altitudeGain;
      // Update the highest altitude.
      highestPoint = Math.max(highestPoint, currentAltitude);
    }

    return highestPoint;
  }
}
```

### 💡 Approach 2: 3 Approaches (Simple, Medium, Optimal) + Time & Space Optimized Solutions — [`Solution1732_FindTheHighestAltitude_Approach2.java`](./Solution1732_FindTheHighestAltitude_Approach2.java)

#### 📝 Explanation

**✔ Method 1️⃣: Brute Force**

---
**Idea**

We calculate the altitude for every point from scratch.
For each index `i`, we recompute the sum of all previous gains `0 → i-1`.
Then we track the maximum altitude.

This is very direct but inefficient because we repeat the same work again and again.

---

**Approach**

**Step 1: Understand starting point**

* We start at altitude = `0`
* There are `n + 1` points total

---

**Step 2: Compute altitude for each point**

For every index `i` (from `0` to `n`):

* Set `alt = 0`
* Go back from `0 → i-1`
* Add all values of `gain[j]`
* This gives altitude at point `i`

---

**Step 3: Track maximum altitude**

* After calculating altitude for point `i`
* Compare it with current maximum
* Update maximum if needed

---

**Step 4: Repeat for all points**

* Do this for all `i = 0 → n`
* Final answer is the highest altitude seen

---

**Why it works**

Every point is independently calculated using the definition:

> altitude[i] = sum of gain[0 → i-1]

So correctness is guaranteed, but efficiency is not.

---
---

**Solution**

---

**Complexity Analysis**

**⏱ Time Complexity: **O(n²)**

* For each `i`, we loop from `0 → i`
* Total work becomes:
  `1 + 2 + 3 + ... + n = O(n²)`

---

**💾 Space Complexity: **O(1)**

* No extra data structure used
* Only variables like `alt`, `mx`

---

---

**Key Insight**

We recompute the same prefix sums again and again, which makes it slow.

---

**🟡 Method 2️⃣: Prefix Sum Array**

---

**Idea**

Instead of recalculating the altitude from scratch every time, we build it step by step using previous results.

We store the altitude at each point in an array, so every new value is just an extension of the previous one.

This removes repeated work and makes the solution efficient and predictable.

---

**Approach**

**Step 1: Understand the transformation**

Instead of recomputing sums for every index, we convert the problem into building a running altitude array.

Each position depends only on the previous one:

* `alt[0] = 0`
* `alt[i] = alt[i-1] + gain[i-1]`

---

**Step 2: Build prefix altitude array**

For every index `i` from `1 → n`:

* Take previous altitude `alt[i-1]`
* Add current gain `gain[i-1]`
* Store result in `alt[i]`

So each value is built only once.

---

**Step 3: Track maximum altitude**

* While or after building the array
* Compare each altitude value
* Keep updating the maximum value

---

**Step 4: Final result**

* After completing the array
* The highest value in `alt` is the answer

---

**Why it works**

Instead of recomputing sums again and again, we reuse already computed results.

> altitude[i] = altitude[i-1] + gain[i-1]

So every step is built in constant time.

---

**Solution**

---

**Complexity Analysis**

**⏱ Time Complexity: **O(n)**

* Each gain is processed exactly once
* No repeated computation

---

**💾 Space Complexity: **O(n)**

* We store all intermediate altitude values in an array

---

**Key Insight**

We avoid recomputation by storing intermediate results, turning repeated work into a single pass build process.

---

**✔Method 3️⃣: Optimal Running Sum**

---

**Idea**

We don’t need to store any extra array or recompute anything.

At any point, we only care about:

* the current altitude
* the maximum altitude seen so far

So instead of building history, we maintain a running value and update it as we move forward.

This makes the solution both memory efficient and fast.

---

**Approach**

**Step 1: Initialize variables**

* Start with `alt = 0`
* Set `mx = 0` to track the highest altitude

---

**Step 2: Traverse the array once**

For each value in `gain`:

* Add it to `alt`
* This gives current altitude at that step

---

**Step 3: Track maximum**

* After each update of `alt`
* Compare it with `mx`
* Update `mx` if current altitude is higher

---

**Step 4: Finish traversal**

* After one pass through the array
* `mx` contains the highest altitude reached

---

**Why it works**

Instead of storing all intermediate results, we keep only what matters:

> current state + best answer so far

So the solution becomes a pure single-pass accumulation.

---

**Solution**

---

**Complexity Analysis**

**⏱ Time Complexity: **O(n)**

* We traverse the array exactly once

---

**💾 Space Complexity: **O(1)**

* No extra data structure used
* Only two variables maintained

---

**Key Insight**

We don’t need history or storage — just continuously update the current state and keep track of the best result.

**⬆️ Upvote if it helps ⬆️**

---

**💬 Final Note**

- If you have any suggestions, feedback, or better optimization ideas, feel free to share them — it always helps improve the solution and thinking process.

- If you have any questions or need further clarification, feel free to drop a comment!

**👉 [Follow](https://leetcode.com/u/BijoySingh7/) me for more clean and structured problem-solving approaches.**

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-highest-altitude/solutions/8343821/)_

```java
import java.util.*;

public class Solution1732_FindTheHighestAltitude_Approach2 {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int mx = 0;

        for (int i = 0; i <= n; i++) {
            int alt = 0;
            for (int j = 0; j < i; j++) {
                alt += gain[j];
            }
            mx = Math.max(mx, alt);
        }

        return mx;
    }
}
```

### 💡 Approach 3: find height of all points |beats 100% |  video solution availalbe — [`Solution1732_FindTheHighestAltitude_Approach3.java`](./Solution1732_FindTheHighestAltitude_Approach3.java)

#### 📝 Explanation

**Intuition**

Steps:
1. we are given height of point 0 and gain[0] which is net gain between point 0 and point 1. so
- height of point 1 = height of point 0 + gain[0]
2. so this way using previous point height and gain we will compute the next point height.
- height of point i+1 = height of point i + gain[i]
-

3. find all points height and store the max height
4. at the end return the max height

_Explanation source: [original post](https://leetcode.com/problems/find-the-highest-altitude/solutions/8343609/)_

```java
import java.util.*;

public class Solution1732_FindTheHighestAltitude_Approach3 {
    public int largestAltitude(int[] gain) {
        int maxHeight = 0;
        int currHeight = 0;

        for (int g : gain) {
            currHeight += g;
            maxHeight = Math.max(maxHeight, currHeight);
        }

        return maxHeight;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1732_FindTheHighestAltitude_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1732_find_the_highest_altitude/java/Solution1732_FindTheHighestAltitude_Approach1Test.java)
- [`Solution1732_FindTheHighestAltitude_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1732_find_the_highest_altitude/java/Solution1732_FindTheHighestAltitude_Approach2Test.java)
- [`Solution1732_FindTheHighestAltitude_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1732_find_the_highest_altitude/java/Solution1732_FindTheHighestAltitude_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
