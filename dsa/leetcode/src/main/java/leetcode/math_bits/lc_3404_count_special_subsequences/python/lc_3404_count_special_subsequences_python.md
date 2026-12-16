[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3404 — Count Special Subsequences (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of positive integers.

A **special subsequence** is defined as a subsequence of length 4, represented by indices `(p, q, r, s)`, where `p < q < r < s`. This subsequence **must** satisfy the following conditions:

  * `nums[p] * nums[r] == nums[q] * nums[s]`
  * There must be _at least_ **one** element between each pair of indices. In other words, `q - p > 1`, `r - q > 1` and `s - r > 1`.



Return the _number_ of different **special** **subsequences** in `nums`.

**Example 1:**

**Input:** nums = [1,2,3,4,3,6,1]

**Output:** 1

**Explanation:**

There is one special subsequence in `nums`.

  * `(p, q, r, s) = (0, 2, 4, 6)`: 
    * This corresponds to elements `(1, 3, 3, 1)`.
    * `nums[p] * nums[r] = nums[0] * nums[4] = 1 * 3 = 3`
    * `nums[q] * nums[s] = nums[2] * nums[6] = 3 * 1 = 3`



**Example 2:**

**Input:** nums = [3,4,3,4,3,4,3,4]

**Output:** 3

**Explanation:**

There are three special subsequences in `nums`.

  * `(p, q, r, s) = (0, 2, 4, 6)`: 
    * This corresponds to elements `(3, 3, 3, 3)`.
    * `nums[p] * nums[r] = nums[0] * nums[4] = 3 * 3 = 9`
    * `nums[q] * nums[s] = nums[2] * nums[6] = 3 * 3 = 9`
  * `(p, q, r, s) = (1, 3, 5, 7)`: 
    * This corresponds to elements `(4, 4, 4, 4)`.
    * `nums[p] * nums[r] = nums[1] * nums[5] = 4 * 4 = 16`
    * `nums[q] * nums[s] = nums[3] * nums[7] = 4 * 4 = 16`
  * `(p, q, r, s) = (0, 2, 5, 7)`: 
    * This corresponds to elements `(3, 3, 4, 4)`.
    * `nums[p] * nums[r] = nums[0] * nums[5] = 3 * 4 = 12`
    * `nums[q] * nums[s] = nums[2] * nums[7] = 3 * 4 = 12`



**Constraints:**

  * `7 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3404_CountSpecialSubsequences_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3404_count_special_subsequences/Solution3404_CountSpecialSubsequences_Approach1_test.py) · [`Solution3404_CountSpecialSubsequences_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3404_count_special_subsequences/Solution3404_CountSpecialSubsequences_Approach2_test.py) · [`Solution3404_CountSpecialSubsequences_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3404_count_special_subsequences/Solution3404_CountSpecialSubsequences_Approach3_test.py)

### 🐍 Python 1: Most detailed explanation to this problem based on a sophmore at lac college I am dumb like chimp — [`Solution3404_CountSpecialSubsequences_Approach1.py`](./Solution3404_CountSpecialSubsequences_Approach1.py)

#### 📝 Explanation

Intuition
When you first see this problem, it’s important to recognize how to pair the elements effectively. After identifying the equation, this is where your high school algebra skills come into play. 🧮

Next, you think about the fastest and most efficient data structures to tackle the problem. A hashmap comes to mind for quick lookups, and then you consider binary search to handle the complexity. After all, an solution O(n^3) would involve around 10 ^ 9 operations—far too big. Combining these intuitions will lead you toward the right solution.

**Approach**

Generating Pairs:
I started by generating pairs. It felt intuitive to group
p, q as one set of pairs and r, s as another, based on their inequalities. This organization laid the groundwork for the next steps.

Using Hashmaps:
I used a hashmap to store "products," although technically, they’re more like "divisors" in this case. (As a note: I’m an international student, so my terminology might differ slightly.)

Efficient Searching:
    After organizing the pairs and storing them in the hashmap, the rest becomes relatively straightforward. I combined the hashmap with binary search to handle the lookups efficiently, keeping the overall complexity manageable.

**Complexity**

- Time complexity:
O(n^2 * log(n))

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/count-special-subsequences/solutions/6199611/)_

```python
import bisect
class Solution3404_CountSpecialSubsequences_Approach1:
    def numberOfSubsequences(self, nums: List[int]) -> int:
        n = len(nums)
        count = 0
        pq_map = defaultdict(list)
        rs_map = defaultdict(list)
        for p in range(n):
            for q in range(p + 2, n):  # q - p > 1
                product = round(nums[p] / nums[q], 7)
                pq_map[product].append((p, q))
        for r in range(n):
            for s in range(r + 2, n):  # s - r > 1
                product =round( nums[s] / nums[r], 7)
                rs_map[product].append(r)
        for product in pq_map:
            if product in rs_map:
                pq_pairs = pq_map[product]
                rs_map[product].sort()
                for p, q in pq_pairs:
                    # Binary search for the first valid r > q + 2
                    idx = bisect.bisect_right(rs_map[product], q + 1)
                    count += len(rs_map[product]) - idx  
        return count
```

### 🐍 Python 2: Python Use GCD — [`Solution3404_CountSpecialSubsequences_Approach2.py`](./Solution3404_CountSpecialSubsequences_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(n**2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n**2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-special-subsequences/solutions/6200166/)_

```python
gcds = [[math.gcd(i,j) for i in range(1001)] for j in range(1001)] #precalculate outside of the class
class Solution3404_CountSpecialSubsequences_Approach2:
    def numberOfSubsequences(self, nums: List[int]) -> int:
        # x1*x3=x2*x4 is equal to: x1/x2 = x4/x3
        n = len(nums)
        ans = 0
        cnt = Counter()
        for x3 in range(4, n):
            x2 = x3-2
            if x2 >= 0: #store ratio x1/x2
                for x1 in range(x2-1):
                    g = gcds[nums[x1]][nums[x2]]
                    cnt[(nums[x1]//g, nums[x2]//g)] += 1
            for x4 in range(x3+2, n): #check ratio x4/3
                g = gcds[nums[x3]][nums[x4]]
                ans += cnt[(nums[x4]//g, nums[x3]//g)]
        return ans
```

### 🐍 Python 3: [Python3] frequency table  — [`Solution3404_CountSpecialSubsequences_Approach3.py`](./Solution3404_CountSpecialSubsequences_Approach3.py)

#### 📝 Explanation

**Intuition**

`nums[p] * nums[r] == nums[q] * nums[s]` is equivalent to `nums[p]/nums[q] == nums[s]/nums[r]`. We iterate `nums` with `r` and separate `nums` into 2 halves.

The first half collects all `nums[p]/nums[q]` where `p+1 < q` and `q+1 < r` with a frequency table. The second half provides a target to retrieve the count in the first half where the summation provides the answer.

**Approach**

Loop through `nums` with index `r` to separate `nums` into two pieces. The first half provides the count of `nums[p]/nums[q]` while the second half provides a target to retrieve from the counter.

**Complexity**

- Time complexity: `O(N^2)`
- Space complexity: `O(N)`

_Explanation source: [original post](https://leetcode.com/problems/count-special-subsequences/solutions/6203365/)_

```python
class Solution3404_CountSpecialSubsequences_Approach3:
    def numberOfSubsequences(self, nums: List[int]) -> int:
        n = len(nums)
        freq = Counter()
        ans = 0 
        for i in range(n): 
            for j in range(i-3): 
                freq[nums[i-2]/nums[j]] += 1
            for j in range(i+2, n): 
                ans += freq[nums[i]/nums[j]]
        return ans
```
