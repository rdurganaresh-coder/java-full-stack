[← Back to Trees & Tries](../../README.md)

# 🧩 #1521 — Find a Value of a Mysterious Function Closest to Target (Python)

## 📖 Problem Statement

![](../java/images/lc_1521_find_a_value_of_a_mysterious_function_closest_to_target_img1.png)

Winston was given the above mysterious function `func`. He has an integer array `arr` and an integer `target` and he wants to find the values `l` and `r` that make the value `|func(arr, l, r) - target|` minimum possible.

Return _the minimum possible value_ of `|func(arr, l, r) - target|`.

Notice that `func` should be called with the values `l` and `r` where `0 <= l, r < arr.length`.

**Example 1:**
    
    
    **Input:** arr = [9,12,3,7,15], target = 5
    **Output:** 2
    **Explanation:** Calling func with all the pairs of [l,r] = [[0,0],[1,1],[2,2],[3,3],[4,4],[0,1],[1,2],[2,3],[3,4],[0,2],[1,3],[2,4],[0,3],[1,4],[0,4]], Winston got the following results [9,12,3,7,15,8,0,3,7,0,0,3,0,0,0]. The value closest to 5 is 7 and 3, thus the minimum difference is 2.
    

**Example 2:**
    
    
    **Input:** arr = [1000000,1000000,1000000], target = 1
    **Output:** 999999
    **Explanation:** Winston called the func with all possible values of [l,r] and he always got 1000000, thus the min difference is 999999.
    

**Example 3:**
    
    
    **Input:** arr = [1,2,4,8,16], target = 0
    **Output:** 0
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^6`
  * `0 <= target <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1_test.py`](../../../../../../test/python/trees/lc_1521_find_a_value_of_a_mysterious_function_closest_to_target/Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1_test.py) · [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2_test.py`](../../../../../../test/python/trees/lc_1521_find_a_value_of_a_mysterious_function_closest_to_target/Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2_test.py) · [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3_test.py`](../../../../../../test/python/trees/lc_1521_find_a_value_of_a_mysterious_function_closest_to_target/Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3_test.py)

### 🐍 Python 1: Intuitive Python Solution  — [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1.py`](./Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1.py)

#### 📝 Explanation

**Intuition & Approch-1 (TLE)**

<!-- Describe your first thoughts on how to solve this problem. -->
- AND is `monotonically decreasing`.
- Iterate over `l` and we want to find suitable `r`.
- Due to monotonic nature, we can use `binary search`.
- Using `prefix sum over bits` to compute the AND of the range, if `AND >= target`, we want to decrease the AND, to do so move the `left=mid+1`, vice versa for `AND < target`.

**Complexity**

- Time complexity: $$O(n*log(n)*log(max(arr))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n*log(max(arr)))$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Intuition & Approch-2 (AC)**

<!-- Describe your first thoughts on how to solve this problem. -->
- Instead of suing prefix sum, use `Sparse Table` for quick computation of `range AND`

**Complexity**

- Time complexity: $$O(n*log(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n*log(n))$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/solutions/8314957/)_

```python
class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1:
    def closestToTarget(self, arr: List[int], target: int) -> int:
        mx = int(math.log2(max(arr))) + 1
        n = len(arr)
        pref = [[0] for _ in range(mx)]
        for i in arr: 
            for j in range(mx):
                pref[j].append(pref[j][-1])
                if i & (1 << j):
                    pref[j][-1] += 1
        res = float('inf')
        def check(i, j):
            nonlocal res 
            val = 0 
            for b in range(mx):
                if pref[b][j+1] - pref[b][i] == j-i+1: 
                    val |= (1 << b)
            res = min(res, abs(target-val))
            return val 
        for l in range(n):
            L, R = l, n-1 
            while L <= R: 
                r = (L+R)//2 
                if check(l, r) >= target: 
                    L = r+1
                else: 
                    R = r-1 
        return res
```

### 🐍 Python 2: Find a Value of a Mysterious Function Closest to Target. — [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2.py`](./Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/solutions/8088939/)_

```python
class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2:
    def closestToTarget(self, arr: List[int], target: int) -> int:
        ans, seen = inf, set()
        for x in arr: 
            seen = {ss & x for ss in seen} | {x}
            ans = min(ans, min(abs(ss - target) for ss in seen))
        return ans
```

### 🐍 Python 3: [7] Lines Simple Solution — [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3.py`](./Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3.py)

```python
class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3:
    def closestToTarget(self, arr: List[int], target: int) -> int:
        res, s = math.inf, set()
        for v in arr:
            new_set = {v}
            for l in s: new_set.add(l & v)
            res = min(res, min(abs(target - l) for l in new_set))
            s = new_set
        return res
```
