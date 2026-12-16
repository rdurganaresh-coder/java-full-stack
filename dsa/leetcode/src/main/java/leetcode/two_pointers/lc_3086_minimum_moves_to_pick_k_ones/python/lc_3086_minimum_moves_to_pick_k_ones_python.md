[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3086 — Minimum Moves to Pick K Ones (Python)

## 📖 Problem Statement

You are given a binary array `nums` of length `n`, a **positive** integer `k` and a **non-negative** integer `maxChanges`.

Alice plays a game, where the goal is for Alice to pick up `k` ones from `nums` using the **minimum** number of **moves**. When the game starts, Alice picks up any index `aliceIndex` in the range `[0, n - 1]` and stands there. If `nums[aliceIndex] == 1` , Alice picks up the one and `nums[aliceIndex]` becomes `0`(this **does not** count as a move). After this, Alice can make **any** number of **moves** (**including** **zero**) where in each move Alice must perform **exactly** one of the following actions:

  * Select any index `j != aliceIndex` such that `nums[j] == 0` and set `nums[j] = 1`. This action can be performed **at** **most** `maxChanges` times.
  * Select any two adjacent indices `x` and `y` (`|x - y| == 1`) such that `nums[x] == 1`, `nums[y] == 0`, then swap their values (set `nums[y] = 1` and `nums[x] = 0`). If `y == aliceIndex`, Alice picks up the one after this move and `nums[y]` becomes `0`.



Return _the**minimum** number of moves required by Alice to pick **exactly**_`k` _ones_.

**Example 1:**

**Input:** nums = [1,1,0,0,0,1,1,0,0,1], k = 3, maxChanges = 1

**Output:** 3

**Explanation:** Alice can pick up `3` ones in `3` moves, if Alice performs the following actions in each move when standing at `aliceIndex == 1`:

  * At the start of the game Alice picks up the one and `nums[1]` becomes `0`. `nums` becomes `[1,**_0_** ,0,0,0,1,1,0,0,1]`.
  * Select `j == 2` and perform an action of the first type. `nums` becomes `[1,**_0_** ,1,0,0,1,1,0,0,1]`
  * Select `x == 2` and `y == 1`, and perform an action of the second type. `nums` becomes `[1,**_1_** ,0,0,0,1,1,0,0,1]`. As `y == aliceIndex`, Alice picks up the one and `nums` becomes `[1,**_0_** ,0,0,0,1,1,0,0,1]`.
  * Select `x == 0` and `y == 1`, and perform an action of the second type. `nums` becomes `[0,**_1_** ,0,0,0,1,1,0,0,1]`. As `y == aliceIndex`, Alice picks up the one and `nums` becomes `[0,**_0_** ,0,0,0,1,1,0,0,1]`.



Note that it may be possible for Alice to pick up `3` ones using some other sequence of `3` moves.

**Example 2:**

**Input:** nums = [0,0,0,0], k = 2, maxChanges = 3

**Output:** 4

**Explanation:** Alice can pick up `2` ones in `4` moves, if Alice performs the following actions in each move when standing at `aliceIndex == 0`:

  * Select `j == 1` and perform an action of the first type. `nums` becomes `[**_0_** ,1,0,0]`.
  * Select `x == 1` and `y == 0`, and perform an action of the second type. `nums` becomes `[**_1_** ,0,0,0]`. As `y == aliceIndex`, Alice picks up the one and `nums` becomes `[**_0_** ,0,0,0]`.
  * Select `j == 1` again and perform an action of the first type. `nums` becomes `[**_0_** ,1,0,0]`.
  * Select `x == 1` and `y == 0` again, and perform an action of the second type. `nums` becomes `[**_1_** ,0,0,0]`. As `y == aliceIndex`, Alice picks up the one and `nums` becomes `[**_0_** ,0,0,0]`.



**Constraints:**

  * `2 <= n <= 10^5`
  * `0 <= nums[i] <= 1`
  * `1 <= k <= 10^5`
  * `0 <= maxChanges <= 10^5`
  * `maxChanges + sum(nums) >= k`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3086_MinimumMovesToPickKOnes_test.py`](../../../../../../test/python/two_pointers/lc_3086_minimum_moves_to_pick_k_ones/Solution3086_MinimumMovesToPickKOnes_test.py)

### 🐍 Python 1: 🚀 [Java/C++/Python] Unified O(N) Sliding Window Median | No Messy Casework 🎯 — [`Solution3086_MinimumMovesToPickKOnes.py`](./Solution3086_MinimumMovesToPickKOnes.py)

#### 📝 Explanation

**💡 Intuition**

1. Creating a `1` using `maxChanges` always costs **2 moves** (1 to set an adjacent `0` to `1`, and 1 to swap it into `aliceIndex`).
2. Existing `1`s at distance $\le 1$ from `aliceIndex` cost $0$ or $1$ move, whereas existing `1`s at distance $\ge 2$ cost $\ge 2$ moves.
3. Thus, the number of existing `1`s we collect, `size`, only ever needs to be tested in the range:
   $$\text{size} \in [\max(0, k - \text{maxChanges}), \min(m, k, \max(0, k - \text{maxChanges}) + 3)]$$
This unifies all edge cases (`size = 0, 1, 2, 3` and general `k - maxChanges`) into a single clean sliding-window median loop!

**🛠️ Approach**

1. Record indices of all `1`s into `pos` and build its prefix sum array `pref`.
2. Loop `size` from `max(0, k - maxChanges)` to `min(m, k, minSize + 3)`.
3. For each `size`, slide a window `[l, r]` of length `size` over `pos`, place `aliceIndex` at the median `pos[(l + r) / 2]`, and compute the distance sum in $\mathcal{O}(1)$ using `pref`.

**📊 Complexity Analysis**

- ⏱️ **Time Complexity**: $\mathcal{O}(N)$ — At most 4 linear scans ($\approx 5\text{ms}$ in Java, 100%).
- 💾 **Space Complexity**: $\mathcal{O}(N)$ — Prefix sum array.

**💻 Code (C++)**

**💻 Code (Python)**

**💻 Code (Java)**

**🌟 Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-pick-k-ones/solutions/8544066/)_

```python
class Solution3086_MinimumMovesToPickKOnes:
    def minimumMoves(self, nums: List[int], k: int, maxChanges: int) -> int:
        pos = [i for i, v in enumerate(nums) if v == 1]
        m = len(pos)
        pref = [0] * (m + 1)
        for i in range(m):
            pref[i + 1] = pref[i] + pos[i]

        min_size = max(0, k - maxChanges)
        max_size = min(m, k, min_size + 3)
        ans = float('inf')

        for size in range(min_size, max_size + 1):
            if size == 0:
                ans = min(ans, 2 * k)
                continue
            base_cost = 2 * (k - size)
            for l in range(m - size + 1):
                r = l + size - 1
                mid = (l + r) >> 1
                left_sum = (mid - l) * pos[mid] - (pref[mid] - pref[l])
                right_sum = (pref[r + 1] - pref[mid + 1]) - (r - mid) * pos[mid]
                ans = min(ans, base_cost + left_sum + right_sum)

        return ans
```
