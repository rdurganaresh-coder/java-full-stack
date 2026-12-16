[← Back to Trees & Tries](../../README.md)

# 🧩 #1569 — Number of Ways to Reorder Array to Get Same BST (Python)

## 📖 Problem Statement

Given an array `nums` that represents a permutation of integers from `1` to `n`. We are going to construct a binary search tree (BST) by inserting the elements of `nums` in order into an initially empty BST. Find the number of different ways to reorder `nums` so that the constructed BST is identical to that formed from the original array `nums`.

  * For example, given `nums = [2,1,3]`, we will have 2 as the root, 1 as a left child, and 3 as a right child. The array `[2,3,1]` also yields the same BST but `[3,2,1]` yields a different BST.



Return _the number of ways to reorder_ `nums` _such that the BST formed is identical to the original BST formed from_ `nums`.

Since the answer may be very large, **return it modulo**`10^9 + 7`.

**Example 1:**

![](../java/images/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst_img1.png)
    
    
    **Input:** nums = [2,1,3]
    **Output:** 1
    **Explanation:** We can reorder nums to be [2,3,1] which will yield the same BST. There are no other ways to reorder nums which will yield the same BST.
    

**Example 2:**

![](../java/images/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst_img2.png)
    
    
    **Input:** nums = [3,4,5,1,2]
    **Output:** 5
    **Explanation:** The following 5 arrays will yield the same BST: 
    [3,1,2,4,5]
    [3,1,4,2,5]
    [3,1,4,5,2]
    [3,4,1,2,5]
    [3,4,1,5,2]
    

**Example 3:**

![](../java/images/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst_img3.png)
    
    
    **Input:** nums = [1,2,3]
    **Output:** 0
    **Explanation:** There are no other orderings of nums that will yield the same BST.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= nums.length`
  * All integers in `nums` are **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1_test.py`](../../../../../../test/python/trees/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst/Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1_test.py) · [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2_test.py`](../../../../../../test/python/trees/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst/Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2_test.py) · [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3_test.py`](../../../../../../test/python/trees/lc_1569_number_of_ways_to_reorder_array_to_get_same_bst/Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1.py`](./Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1.py)

```python
class Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1:
    def numOfWays(self, nums: List[int]) -> int:
        mod = 10 ** 9 + 7

        def dfs(nums):
            m = len(nums)
            if m < 3: 
                return 1
            left_nodes = [a for a in nums if a < nums[0]]
            right_nodes = [a for a in nums if a > nums[0]]
            return dfs(left_nodes) * dfs(right_nodes) * comb(m - 1, len(left_nodes)) % mod

        return (dfs(nums) - 1) % mod
```

### 🐍 Python 2: ✅ Shuffle Two Piles | Walls + Monotonic Stack | O(n) Explained | Beats 100% — [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2.py`](./Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2.py)

#### 📝 Explanation

**Intuition**

**Two piles of cards.** The first value becomes the root. Smaller values always turn left, larger ones turn right, and a left value is never compared with a right one. So a good order is the root first, then a good left order and a good right order shuffled together like two piles of cards, each pile keeping its own order. Choosing which of the $L + R$ spots after the root go to the left pile gives $\binom{L+R}{L}$ shuffles.

**Each subtree is a range between two walls.** At the top, the walls are  and . Going left from a root  narrows them to , and going right narrows them to . Inside a range, the root is the value that was inserted first:

The answer is , because the original order doesn't count. This version is $O(n^2)$, but it already holds the whole idea.

**The product collapses.** Write the binomial with factorials and divide both sides by $size!$:

$$\frac{ways(T)}{size(T)!} = \frac{ways(L)}{L!} \cdot \frac{ways(R)}{R!} \cdot \frac{1}{size(T)}$$

So $ways = \dfrac{n!}{\prod_v size(v)}$, where  is the size of 's range. In words: a random order works when every value comes first in its own subtree, and that's a $1$ in $size$ chance for each value.

Example:
- : root , size $5$
- : root , size $2$
- : root , size $1$
- : root , size $2$
- : root , size $1$

$\dfrac{5!}{5 \cdot 2 \cdot 1 \cdot 2 \cdot 1} = 6$, so the answer is $6 - 1 = 5$ ✅

**Approach: Walls + Monotonic Stack | O(n)**

The recursion makes one call per value . In that call  is the first-inserted value of its range, and the walls are the nearest values on each side that were inserted **before** . One pass finds the walls of every value:
1. Save each value's insertion time in . The walls  and  get , older than everything.
2. Scan  with a stack of values whose insertion times increase.
3. While  is older than the top ,  is 's right wall and the value just below  is its left wall. Multiply  into the product and pop . The wall  pops whatever is left.
4. Return $n! / \prod size - 1$. Python divides exact big integers. C++ and Java multiply $n!$ by the modular inverse of the product.

**Complexity:** $O(n)$ time and $O(n)$ space, since every value is pushed and popped once.

**Pure O(n) python | 7ms -> 5ms**

[@Stefan Pochmann](/u/StefanPochmann) noted in the comments that the Python version above isn't really $O(n)$. Python integers never overflow, so  and  grow huge ($1000!$ alone has $>1000$ digits). Every multiplication then costs time proportional to their length, which makes the whole thing roughly quadratic.

The fix is what the C++ and Java versions already do: keep every number modulo $p = 10^9 + 7$, so each operation is $O(1)$.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/solutions/8577411/)_

```python
class Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2:
    def numOfWays(self, nums: List[int]) -> int:
        n = len(nums)
        born = [-1] * (n + 2)  # insertion time of each value; the walls 0 and n + 1 come before everything
        for t, x in enumerate(nums):
            born[x] = t

        sizes, stack = 1, [0]  # product of subtree sizes; values with increasing insertion times
        for v in range(1, n + 2):
            while born[stack[-1]] > born[v]:  # v is the right wall of the value on top
                stack.pop()
                sizes *= v - stack[-1] - 1  # and the value below it is the left wall
            stack.append(v)

        return (factorial(n) // sizes - 1) % (10**9 + 7)
```

### 🐍 Python 3: using Pascal's triangle/comb|Py3 27ms C++ 26ms — [`Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3.py`](./Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago! Python code has the better performance than the old C++ in this post.

The first element in array must be the root. Then divide the array into left subtree and right subtree!

Use recursion, if the subproblems for left subtree and right subtree are solved, with the returning number l and r, Use the following formula:
$$
TotalNumber=l\times r\times C^{N-1}_{Len(left\_subtree)}-1
$$
to solve the problem! Remember modulo 10**9+7

Please turn on the English subtitles if neccessary!

This approach has quadratic TC; it's  slower than the approach via the monotonic stack. For the efficiency, a variant for this approach is made where the factorials & their modular inverses are precomputed.

**Why multiplication? The fundamental principle of counting/rule of product or multiplication principle says**

>  if there are a ways of doing something and b ways of doing another thing, then there are a · b ways of performing both actions.

**Why the binomial number $C^{N-1}_{Len(left\_subtree)}$?**

A: Let N = len(nums). The position for the root is always at index 0. While you can change the positions of elements in the left and right subtrees, you need to maintain the orderings within each subtree. Therefore, there are N-1 available places to position either the left or right subtree. The count of possible arrangements is exactly given by   $C^{N-1}_{Len(left\_subtree)}$!
**Approach**

<!-- Describe your approach to solving the problem. -->
The computation for the binomial number $C^n_k$ from n choose k is using [Pascal's triangle](https://leetcode.com/problems/pascals-triangle/solutions/3201092/best-c-solution-via-pascal-s-identity-c-i-j-c-i-i-j-beats-100/)!

This test case makes using direct method computing  $C^{N-1}_{Len(left\_subtree)}$ impossible in C++, even using unsigned long long! But in python there is a function comb.

**old C++ Solution w SC O(N)**

**C++ variant| 26ms**

**Python solution Runtime 27ms**

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/solutions/8577105/)_

```python
class Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach3:   
    def numOfWays(self, nums: List[int]) -> int:
        Mod=10**9+7
        import math
        def Subproblem(nums: List[int]):
            n=len(nums)
            if n<=2: return 1
            root=nums[0]
            left=[]
            right=[]
            for y in nums[1:]:
                if y<root: left.append(y)
                else: right.append(y)
            return Subproblem(right)*Subproblem(left)%Mod*math.comb(len(nums)-1, len(left))%Mod
        return int((Subproblem(nums)-1)%Mod)
```
