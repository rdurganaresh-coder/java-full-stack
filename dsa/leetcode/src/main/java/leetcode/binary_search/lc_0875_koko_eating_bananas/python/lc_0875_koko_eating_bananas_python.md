[← Back to Binary Search](../../README.md)

# 🧩 #875 — Koko Eating Bananas (Python)

## 📖 Problem Statement

Koko loves to eat bananas. There are `n` piles of bananas, the `i^th` pile has `piles[i]` bananas. The guards have gone and will come back in `h` hours.

Koko can decide her bananas-per-hour eating speed of `k`. Each hour, she chooses some pile of bananas and eats `k` bananas from that pile. If the pile has less than `k` bananas, she eats all of them instead and will not eat any more bananas during this hour.

Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.

Return the **minimum** integer `k` such that she can eat all the bananas **within** `h` hours.

**Example 1:**

**Input:** piles = [3,6,7,11], h = 8

**Output:** 4

**Explanation:**

At a speed of 4 bananas per hour, Koko takes 1, 2, 2, and 3 hours to finish the respective piles, totaling 8 hours.

**Example 2:**

**Input:** piles = [30,11,23,4,20], h = 5

**Output:** 30

**Explanation:**

Koko must finish each pile in exactly 1 hour, so her minimum eating speed must be 30 bananas per hour.

**Example 3:**

**Input:** piles = [30,11,23,4,20], h = 6

**Output:** 23

**Explanation:**

At a speed of 23 bananas per hour, Koko takes 2 hours for the first pile and 1 hour for each remaining pile, totaling 6 hours.

**Constraints:**

  * `1 <= piles.length <= 10^4`
  * `piles.length <= h <= 10^9`
  * `1 <= piles[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0875_KokoEatingBananas_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0875_koko_eating_bananas/Solution0875_KokoEatingBananas_Approach1_test.py) · [`Solution0875_KokoEatingBananas_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0875_koko_eating_bananas/Solution0875_KokoEatingBananas_Approach2_test.py) · [`Solution0875_KokoEatingBananas_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0875_koko_eating_bananas/Solution0875_KokoEatingBananas_Approach3_test.py)

### 🐍 Python 1: simple solution — [`Solution0875_KokoEatingBananas_Approach1.py`](./Solution0875_KokoEatingBananas_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
You have piles of bananas, and Koko wants to eat all of them within h hours. You need to figure out the minimum eating speed (bananas per hour) so that she can finish on time.

**Approach**

<!-- Describe your approach to solving the problem. -->
We know the minimum speed can’t be less than 1 (she has to eat at least 1 banana per hour).

The maximum speed can be as big as the largest pile (if she eats that fast, she finishes that pile in 1 hour).

We use binary search between these two speeds to find the smallest speed that lets her finish on time.

How do we check if a speed works?
For each pile, calculate how many hours it takes to finish at that speed.

Add these hours up for all piles.

If total hours is less than or equal to h, the speed works.

Otherwise, she’s too slow.
Example:-
[3, 6, 7, 11] and h = 8
Minimum speed = 1 banana/hour (can’t be zero)

Maximum speed = 11 bananas/hour (largest pile)

Step 2: Binary search starts
Try middle speed: (1 + 11) / 2 = 6

Step 3: Check if speed 6 works
Hours for pile 3: 3 / 6 = 0.5 → round up to 1 hour

Hours for pile 6: 6 / 6 = 1 hour

Hours for pile 7: 7 / 6 ≈ 1.16 → round up to 2 hours

Hours for pile 11: 11 / 6 ≈ 1.83 → round up to 2 hours

Total hours = 1 + 1 + 2 + 2 = 6 hours (less than 8)

Step 4: Try to find slower speed
New search range: 1 to 5

Middle speed: (1 + 5) / 2 = 3

Step 5: Check speed 3
Hours for 3: 3 / 3 = 1 hour

Hours for 6: 6 / 3 = 2 hours

Hours for 7: 7 / 3 ≈ 2.33 → 3 hours

Hours for 11: 11 / 3 ≈ 3.67 → 4 hours

Total = 1 + 2 + 3 + 4 = 10 hours (too slow)

Step 6: Try faster speed
New range: 4 to 5

Middle: (4 + 5) / 2 = 4

Step 7: Check speed 4
Hours for 3: 1

Hours for 6: 2

Hours for 7: 2

Hours for 11: 3

Total = 8 hours (just right)

Step 8: Try slower than 4?
New range: 4 to 3 → stops because left > right

 answer: 4

We keep guessing speeds and check hours needed. If guess works, try slower speed. If it doesn’t, try faster. Finally, we find the slowest speed that finishes on time. In this example, it’s 4 bananas/hour.

**Complexity**

- Time complexity: O(N×logM)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/koko-eating-bananas/solutions/7047251/)_

```python
class Solution0875_KokoEatingBananas_Approach1:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        def canFinish(k: int) -> bool:
            hours = 0
            for pile in piles:
                hours += pile // k
                if pile % k != 0:
                    hours += 1
                if hours > h:
                    return False
            return True

        left, right = 1, max(piles)
        ans = right
        while left <= right:
            mid = left + (right - left) // 2
            if canFinish(mid):
                ans = mid
                right = mid - 1
            else:
                left = mid + 1
        return ans
```

### 🐍 Python 2: [Binary Search🔥] | Easiest Explanation and Code🚀 | Java, Python, C++, JavaScript — [`Solution0875_KokoEatingBananas_Approach2.py`](./Solution0875_KokoEatingBananas_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

To find the **minimum eating speed** `k` such that Koko can eat all the bananas in `h` hours, we use **binary search** on possible values of `k`.
If she can finish all piles in `h` hours with speed `k`, try a smaller `k`. If not, increase `k`.

---

**🛠️ Approach**

1. **Binary Search** between `1` and `max(piles)`.
2. For a mid value `k`, calculate **total hours needed** using `ceil(pile/k)` for each pile.
3. If total hours ≤ `h`, update answer and search left.
4. Else, search right.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n \log m)$$ where `n` is number of piles, and `m` is the max value in piles
- **Space Complexity:** $$O(1)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/koko-eating-bananas/solutions/6839104/)_

```python
class Solution0875_KokoEatingBananas_Approach2:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        l, r = 1, max(piles)
        ans = r

        while l <= r:
            mid = (l + r) // 2
            hours = sum((p + mid - 1) // mid for p in piles)

            if hours <= h:
                ans = mid
                r = mid - 1
            else:
                l = mid + 1

        return ans
```

### 🐍 Python 3: Best Solution for Binary Search 🚀 in C++, Python and Java || 100% working — [`Solution0875_KokoEatingBananas_Approach3.py`](./Solution0875_KokoEatingBananas_Approach3.py)

#### 📝 Explanation

**📚 Intuition**

To minimize Koko's eating speed 🍌, we need to find the smallest possible speed that allows her to finish all banana piles within \( h \) hours. A slow speed takes too long, and a fast speed might be unnecessary. This is a **Binary Search** problem where we search for the optimal speed between 1 and the largest pile size.

---

**🔎 Approach**

1. **Binary Search** between 1 and the largest pile size.
2. For each speed, calculate how many hours Koko would take to eat all piles.
3. If Koko takes more than \( h \) hours, increase the speed.
4. If Koko finishes in \( h \) hours or less, try a slower speed.
5. Return the smallest speed that works! ⚡

---

**⏳ Complexity**

- **Time Complexity:** \( O(N \log M) \)
  \( N \) = number of piles, \( M \) = largest pile size
- **Space Complexity:** \( O(1) \)

---

**💻 Code**

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/koko-eating-bananas/solutions/6265880/)_

```python
class Solution0875_KokoEatingBananas_Approach3:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        l, r = 1, max(piles)

        while l <= r:
            mid = (l + r) // 2
            total_hours = sum((pile + mid - 1) // mid for pile in piles)

            if total_hours > h:
                l = mid + 1
            else:
                r = mid - 1

        return l
```
