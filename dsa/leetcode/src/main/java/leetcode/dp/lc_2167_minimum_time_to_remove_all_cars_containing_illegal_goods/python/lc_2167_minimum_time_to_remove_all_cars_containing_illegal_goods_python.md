[← Back to Dynamic Programming](../../README.md)

# 🧩 #2167 — Minimum Time to Remove All Cars Containing Illegal Goods (Python)

## 📖 Problem Statement

You are given a **0-indexed** binary string `s` which represents a sequence of train cars. `s[i] = '0'` denotes that the `i^th` car does **not** contain illegal goods and `s[i] = '1'` denotes that the `i^th` car does contain illegal goods.

As the train conductor, you would like to get rid of all the cars containing illegal goods. You can do any of the following three operations **any** number of times:

  1. Remove a train car from the **left** end (i.e., remove `s[0]`) which takes 1 unit of time.
  2. Remove a train car from the **right** end (i.e., remove `s[s.length - 1]`) which takes 1 unit of time.
  3. Remove a train car from **anywhere** in the sequence which takes 2 units of time.



Return _the**minimum** time to remove all the cars containing illegal goods_.

Note that an empty sequence of cars is considered to have no cars containing illegal goods.

**Example 1:**
    
    
    **Input:** s = "**_11_** 00** _1_** 0** _1_** "
    **Output:** 5
    **Explanation:** 
    One way to remove all the cars containing illegal goods from the sequence is to
    - remove a car from the left end 2 times. Time taken is 2 * 1 = 2.
    - remove a car from the right end. Time taken is 1.
    - remove the car containing illegal goods found in the middle. Time taken is 2.
    This obtains a total time of 2 + 1 + 2 = 5. 
    
    An alternative way is to
    - remove a car from the left end 2 times. Time taken is 2 * 1 = 2.
    - remove a car from the right end 3 times. Time taken is 3 * 1 = 3.
    This also obtains a total time of 2 + 3 = 5.
    
    5 is the minimum time taken to remove all the cars containing illegal goods. 
    There are no other ways to remove them with less time.
    

**Example 2:**
    
    
    **Input:** s = "00** _1_** 0"
    **Output:** 2
    **Explanation:**
    One way to remove all the cars containing illegal goods from the sequence is to
    - remove a car from the left end 3 times. Time taken is 3 * 1 = 3.
    This obtains a total time of 3.
    
    Another way to remove all the cars containing illegal goods from the sequence is to
    - remove the car containing illegal goods found in the middle. Time taken is 2.
    This obtains a total time of 2.
    
    Another way to remove all the cars containing illegal goods from the sequence is to 
    - remove a car from the right end 2 times. Time taken is 2 * 1 = 2. 
    This obtains a total time of 2.
    
    2 is the minimum time taken to remove all the cars containing illegal goods. 
    There are no other ways to remove them with less time.

**Constraints:**

  * `1 <= s.length <= 2 * 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach1_test.py`](../../../../../../test/python/dp/lc_2167_minimum_time_to_remove_all_cars_containing_illegal_goods/Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach1_test.py) · [`Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2_test.py`](../../../../../../test/python/dp/lc_2167_minimum_time_to_remove_all_cars_containing_illegal_goods/Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2_test.py) · [`Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach3_test.py`](../../../../../../test/python/dp/lc_2167_minimum_time_to_remove_all_cars_containing_illegal_goods/Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach3_test.py)

### 🐍 Python 1: Easy sliding window approach O(N) — [`Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach1.py`](./Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-remove-all-cars-containing-illegal-goods/solutions/7310096/)_

```python
class Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach1:
    def minimumTime(self, s: str) -> int:
        count = 0
        x = 0
        for i in s:
            if i=="1":
                count += 1
            else:
                count -= 1
            if count<x:
                x = count
            if count>0:
                count = 0
        return len(s)+x
```

### 🐍 Python 2: Python 2 solutions: DP using loops ( Accepted ),  Recursive Memoization ( Memory Exceeded ) — [`Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2.py`](./Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-remove-all-cars-containing-illegal-goods/solutions/7021449/)_

```python
class Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach2:
    def minimumTime(self, s: str) -> int:
        n = len(s)
        @lru_cache(None)
        def f(i,state=0):
            if i==n:return 0
            if state==0:
                return min (
                    f(i,state+1),
                    1 + f(i+1,state)
                )
            elif state==1:
                return min(
                    f(i,state+1),
                    (2 if s[i]=='1' else 0) + f(i+1,state))
            else:
                return n - i
        #return f(0)



        curr = {0:0, 1:0, 2:0}
        nex = curr.copy()

        for i in range(n-1,-1,-1):
            for state in (2,1,0):
                if state==0:
                    curr[state] = min(curr[state+1], 1+nex[state])
                elif state==1:
                    curr[state] = min(curr[state+1], (2 if s[i]=='1' else 0)+nex[state])
                else:
                    curr[state] = n - i
            nex = curr.copy()

        return nex[0]
```

### 🐍 Python 3: 2167. Minimum Time to Remove All Cars Containing Illegal Goods ( Easy C++ , Java , Python Solution ) — [`Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach3.py`](./Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This is very interesting tbh. Okay so this solution uses two variables to check.
**Approach**

<!-- Describe your approach to solving the problem. -->
We have the left variable for tracking the the minimum cost to remove the car til the ith index and we use right variable to calculate the minimum cost of reaching the ith index from the end of the string.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-remove-all-cars-containing-illegal-goods/solutions/6830263/)_

```python
class Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach3:
    def minimumTime(self, s: str) -> int:
        left = 0
        n = len(s)
        right = len(s)
        for i in range(n):
            left = min(left+ int(s[i])*2 , i+1)
            right = min(right , left + n-1 - i)
        return right
```
