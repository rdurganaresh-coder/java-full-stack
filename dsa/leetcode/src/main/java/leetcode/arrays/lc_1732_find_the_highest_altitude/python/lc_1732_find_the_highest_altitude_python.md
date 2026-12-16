[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1732 — Find the Highest Altitude (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1732_FindTheHighestAltitude_Approach1_test.py`](../../../../../../test/python/arrays/lc_1732_find_the_highest_altitude/Solution1732_FindTheHighestAltitude_Approach1_test.py) · [`Solution1732_FindTheHighestAltitude_Approach2_test.py`](../../../../../../test/python/arrays/lc_1732_find_the_highest_altitude/Solution1732_FindTheHighestAltitude_Approach2_test.py) · [`Solution1732_FindTheHighestAltitude_Approach3_test.py`](../../../../../../test/python/arrays/lc_1732_find_the_highest_altitude/Solution1732_FindTheHighestAltitude_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1732_FindTheHighestAltitude_Approach1.py`](./Solution1732_FindTheHighestAltitude_Approach1.py)

```python
class Solution1732_FindTheHighestAltitude_Approach1:
    def largestAltitude(self, gain: List[int]) -> int:
        current_altitude = 0
        # Highest altitude currently is 0.
        highest_point = current_altitude

        for altitude_gain in gain:
            # Adding the gain in altitude to the current altitude.
            current_altitude += altitude_gain
            # Update the highest altitude.
            highest_point = max(highest_point, current_altitude)

        return highest_point
```

### 🐍 Python 2: 🚵 Find the Highest Altitude || Prefix Sum 🧠 — [`Solution1732_FindTheHighestAltitude_Approach2.py`](./Solution1732_FindTheHighestAltitude_Approach2.py)

#### 📝 Explanation

**Intuition**

- The biker starts at altitude `0`
- Each `gain[i]` changes the altitude from point `i` to `i+1`
- So the altitude at any point is just a running prefix sum
- We need the maximum value among all these prefix sums (including 0)

---

**Approach**

- Start with:
  - `sum = 0` (current altitude)
  - `ans = 0` (highest altitude so far)

- For each value in `gain`:
  - Update current altitude: `sum += gain[i]`
  - Update maximum altitude using a **branchless max technique**

**Global Max**

- Let `diff = sum - ans`

- We want to add:
  - `diff` if `diff > 0`
  - `0` otherwise

- The sign of `diff` is extracted using:
  - `(diff >> 31)` → `0` if `diff >= 0`, `-1` if `diff < 0`

- Inverting this gives a mask:
  - `~(diff >> 31)` → `-1` if `diff >= 0`, `0` if `diff < 0`

- This mask selectively allows `diff` to be applied only when it is positive

- The update keeps `ans` equal to the maximum of `ans` and `sum`

---

**Complexity**

- Time complexity:
  $$O(n)$$   Single pass through the array, constant work per element.

- Space complexity:
  $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-highest-altitude/solutions/8343476/)_

```python
class Solution1732_FindTheHighestAltitude_Approach2:
    def largestAltitude(self, gain: List[int]) -> int:
        ans = acc = 0

        for it in gain:
            acc += it
            d = acc - ans
            ans += d & ~(d >> 0x1F)

        return ans
```

### 🐍 Python 3: 3 Approaches (Simple, Medium, Optimal) + Time & Space Optimized Solutions — [`Solution1732_FindTheHighestAltitude_Approach3.py`](./Solution1732_FindTheHighestAltitude_Approach3.py)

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

```python
class Solution1732_FindTheHighestAltitude_Approach3:
    def largestAltitude(self, gain):
        n = len(gain)
        mx = 0

        for i in range(n + 1):
            alt = 0
            for j in range(i):
                alt += gain[j]
            mx = max(mx, alt)

        return mx
```
