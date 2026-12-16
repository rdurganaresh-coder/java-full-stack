[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1561 — Maximum Number of Coins You Can Get (Python)

## 📖 Problem Statement

There are `3n` piles of coins of varying size, you and your friends will take piles of coins as follows:

  * In each step, you will choose **any**`3` piles of coins (not necessarily consecutive).
  * Of your choice, Alice will pick the pile with the maximum number of coins.
  * You will pick the next pile with the maximum number of coins.
  * Your friend Bob will pick the last pile.
  * Repeat until there are no more piles of coins.



Given an array of integers `piles` where `piles[i]` is the number of coins in the `i^th` pile.

Return the maximum number of coins that you can have.

**Example 1:**
    
    
    **Input:** piles = [2,4,1,2,7,8]
    **Output:** 9
    **Explanation:** Choose the triplet (2, 7, 8), Alice Pick the pile with 8 coins, you the pile with **7** coins and Bob the last one.
    Choose the triplet (1, 2, 4), Alice Pick the pile with 4 coins, you the pile with **2** coins and Bob the last one.
    The maximum number of coins which you can have are: 7 + 2 = 9.
    On the other hand if we choose this arrangement (1, **2** , 8), (2, **4** , 7) you only get 2 + 4 = 6 coins which is not optimal.
    

**Example 2:**
    
    
    **Input:** piles = [2,4,5]
    **Output:** 4
    

**Example 3:**
    
    
    **Input:** piles = [9,8,7,6,5,1,2,3,4]
    **Output:** 18
    

**Constraints:**

  * `3 <= piles.length <= 10^5`
  * `piles.length % 3 == 0`
  * `1 <= piles[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1561_maximum_number_of_coins_you_can_get/Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1_test.py) · [`Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1561_maximum_number_of_coins_you_can_get/Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2_test.py) · [`Solution1561_MaximumNumberOfCoinsYouCanGet_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1561_maximum_number_of_coins_you_can_get/Solution1561_MaximumNumberOfCoinsYouCanGet_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1.py`](./Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1.py)

```python
class Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1:
    def maxCoins(self, piles: List[int]) -> int:
        piles.sort()
        queue = deque(piles)
        ans = 0
        while queue:
            queue.pop() # alice
            ans += queue.pop() # us
            queue.popleft() # bob

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2.py`](./Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2.py)

```python
class Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2:
    def maxCoins(self, piles: List[int]) -> int:
        piles.sort()
        ans = 0

        for i in range(len(piles) // 3, len(piles), 2):
            ans += piles[i]

        return ans
```

### 🐍 Python 3: Clean ✅ | Simple ✨ | Beats 80% | Easy to Understand 💡 | Efficient ⚡| 2 Pointers Like Approach — [`Solution1561_MaximumNumberOfCoinsYouCanGet_Approach3.py`](./Solution1561_MaximumNumberOfCoinsYouCanGet_Approach3.py)

#### 📝 Explanation

**Intuition**

Looking at this problem, I need to maximize my coins when picking triplets. The optimal strategy is to pair myself with the person getting the maximum coins while giving the minimum to the third person. If I sort the piles, I can take the second-largest from the remaining piles each time, give the largest to the other person, and the smallest to the third person.

**Approach**

I'm using sorting with greedy selection:
1. Sort the piles in ascending order
2. Initialize pointers: l at start (0), r at end (len(piles))
3. Loop n/3 times (where n is total piles):
   - Take the pile at position r-2 (second from the end)
   - Add this value to my count
   - Increment l (skip the smallest pile)
   - Decrement r by 2 (remove both the largest and my chosen pile)
4. Return the accumulated count

By sorting and taking every second-largest from the end, I maximize my total while following the rules.

**Complexity**

- Time complexity: $$O(n \log n)$$
  where n is the number of piles. Sorting dominates the complexity, while the loop is O(n/3) = O(n).

- Space complexity: $$O(1)$$
  Sorting is done in-place (Python's sort), and we only use a few variables for counting and indexing.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-coins-you-can-get/solutions/7460714/)_

```python
class Solution1561_MaximumNumberOfCoinsYouCanGet_Approach3:
    def maxCoins(self, piles):
        l = 0
        r = len(piles)
        count = 0
        piles.sort()
        for i in range(len(piles)//3):
            count += piles[r-2]
            l += 1
            r -= 2
        return count
```
