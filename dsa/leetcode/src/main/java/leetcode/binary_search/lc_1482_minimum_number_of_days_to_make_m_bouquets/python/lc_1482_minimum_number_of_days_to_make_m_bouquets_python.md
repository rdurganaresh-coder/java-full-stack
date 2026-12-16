[← Back to Binary Search](../../README.md)

# 🧩 #1482 — Minimum Number of Days to Make m Bouquets (Python)

## 📖 Problem Statement

You are given an integer array `bloomDay`, an integer `m` and an integer `k`.

You want to make `m` bouquets. To make a bouquet, you need to use `k` **adjacent flowers** from the garden.

The garden consists of `n` flowers, the `i^th` flower will bloom in the `bloomDay[i]` and then can be used in **exactly one** bouquet.

Return the **minimum** number of days you need to wait to be able to make m bouquets from the garden. If it is impossible to make m bouquets return -1.

**Example 1:**
    
    
    **Input:** bloomDay = [1,10,3,10,2], m = 3, k = 1
    **Output:** 3
    **Explanation:** Let us see what happened in the first three days. x means flower bloomed and _ means flower did not bloom in the garden.
    We need 3 bouquets each should contain 1 flower.
    After day 1: [x, _, _, _, _]   // we can only make one bouquet.
    After day 2: [x, _, _, _, x]   // we can only make two bouquets.
    After day 3: [x, _, x, _, x]   // we can make 3 bouquets. The answer is 3.
    

**Example 2:**
    
    
    **Input:** bloomDay = [1,10,3,10,2], m = 3, k = 2
    **Output:** -1
    **Explanation:** We need 3 bouquets each has 2 flowers, that means we need 6 flowers. We only have 5 flowers so it is impossible to get the needed bouquets and we return -1.
    

**Example 3:**
    
    
    **Input:** bloomDay = [7,7,7,7,12,7,7], m = 2, k = 3
    **Output:** 12
    **Explanation:** We need 2 bouquets each should have 3 flowers.
    Here is the garden after the 7 and 12 days:
    After day 7: [x, x, x, x, _, x, x]
    We can make one bouquet of the first three flowers that bloomed. We cannot make another bouquet from the last three flowers that bloomed because they are not adjacent.
    After day 12: [x, x, x, x, x, x, x]
    It is obvious that we can make two bouquets in different ways.
    

**Constraints:**

  * `bloomDay.length == n`
  * `1 <= n <= 10^5`
  * `1 <= bloomDay[i] <= 10^9`
  * `1 <= m <= 10^6`
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1482_minimum_number_of_days_to_make_m_bouquets/Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach1_test.py) · [`Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1482_minimum_number_of_days_to_make_m_bouquets/Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach1.py`](./Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach1.py)

```python
class Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach1:
    def get_num_of_bouquets(self, bloomDay, mid, k):
        num_of_bouquets = 0
        count = 0

        for day in bloomDay:
            # If the flower is bloomed, add to the set. Else reset the count.
            if day <= mid:
                count += 1
            else:
                count = 0

            if count == k:
                num_of_bouquets += 1
                count = 0

        return num_of_bouquets

    def minDays(self, bloomDay, m, k):
        if m * k > len(bloomDay):
            return -1

        start = 0
        end = max(bloomDay)
        minDays = -1

        while start <= end:
            mid = (start + end) // 2

            if self.get_num_of_bouquets(bloomDay, mid, k) >= m:
                minDays = mid
                end = mid - 1
            else:
                start = mid + 1

        return minDays
```

### 🐍 Python 2:  [Beats 93.31%🔥] | Binary Search🚀| Java, Python, C++, JavaScript — [`Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2.py`](./Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

We need to make `m` bouquets using `k` adjacent flowers. Each flower blooms on a specific day, and we want to find the **minimum day** on which it's possible to collect enough bouquets.
This is a classic **Binary Search on Answer** problem:
- Lower bound = earliest bloom day
- Upper bound = latest bloom day
- Check if it's **valid** to make the bouquets within a certain day using greedy check.

---

**🛠️ Approach**

1. Find the minimum and maximum bloom days.
2. Perform binary search between that range.
3. Use a helper `isValid()` function to check if we can form `m` bouquets by day `mid` using `k` adjacent bloomed flowers.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n \log(max\_day - min\_day))$$
- **Space Complexity:** $$O(1)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/solutions/6846277/)_

```python
class Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2:
    def minDays(self, bloomDay: List[int], m: int, k: int) -> int:
        if m * k > len(bloomDay): return -1

        def isValid(mid):
            flowers = bouquets = 0
            for day in bloomDay:
                if day <= mid:
                    flowers += 1
                    if flowers == k:
                        bouquets += 1
                        flowers = 0
                        if bouquets >= m:
                            return True
                else:
                    flowers = 0
            return False

        l, r = min(bloomDay), max(bloomDay)
        while l <= r:
            mid = (l + r) // 2
            if isValid(mid):
                r = mid - 1
            else:
                l = mid + 1
        return l
```
