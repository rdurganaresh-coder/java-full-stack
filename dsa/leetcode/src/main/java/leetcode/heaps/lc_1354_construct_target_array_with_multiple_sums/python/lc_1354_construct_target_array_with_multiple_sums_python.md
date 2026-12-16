[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1354 — Construct Target Array With Multiple Sums (Python)

## 📖 Problem Statement

You are given an array `target` of n integers. From a starting array `arr` consisting of `n` 1's, you may perform the following procedure :

  * let `x` be the sum of all elements currently in your array.
  * choose index `i`, such that `0 <= i < n` and set the value of `arr` at index `i` to `x`.
  * You may repeat this procedure as many times as needed.



Return `true` _if it is possible to construct the_ `target` _array from_ `arr` _, otherwise, return_ `false`.

**Example 1:**
    
    
    **Input:** target = [9,3,5]
    **Output:** true
    **Explanation:** Start with arr = [1, 1, 1] 
    [1, 1, 1], sum = 3 choose index 1
    [1, 3, 1], sum = 5 choose index 2
    [1, 3, 5], sum = 9 choose index 0
    [9, 3, 5] Done
    

**Example 2:**
    
    
    **Input:** target = [1,1,1,2]
    **Output:** false
    **Explanation:** Impossible to create target array from [1,1,1,1].
    

**Example 3:**
    
    
    **Input:** target = [8,5]
    **Output:** true
    

**Constraints:**

  * `n == target.length`
  * `1 <= n <= 5 * 10^4`
  * `1 <= target[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1354_ConstructTargetArrayWithMultipleSums_Approach1_test.py`](../../../../../../test/python/heaps/lc_1354_construct_target_array_with_multiple_sums/Solution1354_ConstructTargetArrayWithMultipleSums_Approach1_test.py) · [`Solution1354_ConstructTargetArrayWithMultipleSums_Approach2_test.py`](../../../../../../test/python/heaps/lc_1354_construct_target_array_with_multiple_sums/Solution1354_ConstructTargetArrayWithMultipleSums_Approach2_test.py) · [`Solution1354_ConstructTargetArrayWithMultipleSums_Approach3_test.py`](../../../../../../test/python/heaps/lc_1354_construct_target_array_with_multiple_sums/Solution1354_ConstructTargetArrayWithMultipleSums_Approach3_test.py)

### 🐍 Python 1: Construct Target Array (Backtracking) — [`Solution1354_ConstructTargetArrayWithMultipleSums_Approach1.py`](./Solution1354_ConstructTargetArrayWithMultipleSums_Approach1.py)

#### 📝 Explanation

**Intuition**

Instead of trying to build the target from an array of 1s, it is much easier to work backward from the target. The largest number in any valid array must have been the "sum" created in the previous step. By repeatedly replacing the current maximum with its previous value, we check if we can reach the base state of all 1s.

**Approach**

1. Identify the Max: Find the largest element (maximum) and its index.
2. Calculate the Remainder: Find the sum of all other elements (rest = total_sum - maximum).
3. Reverse the Sum: * Normally, the previous value would be maximum - rest.
    - Optimization: Use maximum % rest to handle cases where one number is much larger than the others, effectively skipping multiple subtraction steps.
5. Edge Cases:
    - If rest == 1, we can always reach 1 (e.g., [1, 10]).
    - If rest >= maximum or rest < 1, the state is impossible.
    - If the new value (diff) is 0 or doesn't change, return False.
9. Update & Repeat: Update the array and the total sum, then repeat until all elements are 1.

**Complexity**

- Time complexity: $O(N \times \log(M) \times \log(M))$

- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/construct-target-array-with-multiple-sums/solutions/7675344/)_

```python
class Solution1354_ConstructTargetArrayWithMultipleSums_Approach1:
    def isPossible(self, target: List[int]) -> bool:
        s = sum(target)
        while True:
            maximum = max(target)
            if (maximum == 1):
                return True
            ind = target.index(maximum)
            rest = s - maximum             
            if (rest == 1):
                return True
            if (rest < 1 or rest >= maximum):                
                return False
            diff = maximum % rest 
            if (diff == 0 or diff == maximum):
                return False
            target[ind] = diff
            s = sum(target)
```

### 🐍 Python 2: states compress using modulo; greedy; reverse thinking — [`Solution1354_ConstructTargetArrayWithMultipleSums_Approach2.py`](./Solution1354_ConstructTargetArrayWithMultipleSums_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Forward construction is hard because each operation increases the total sum.
- Reverse thinking is natural: always undo the last operation.
- The last operation must have updated the current maximum element.

**Analyze**

**Greedy**

Let $X$ be the current maximum element.
Let $R = sum(target) - X$ be the sum of all other elements.
In the previous state, this position value is $P$, and we know $X = P + R$

If multiple consecutive updates happened at the same index, $(P_{k},..., P^{'''}, P^{''}, P^{'}, P)$ then:

$X = P + R$
$X = (P^{'} + R) + R$
$X = ((P^{''} + R) + R) + R$
$...$
$X = P_{k} + k * R$

where $P_{k}$ is the value that cannot apply reversible operation anymore

Due to the range of input data `1 <= target[i] <= 1e9`, we need to reverse as much as possible in one step, we should undo all those `k` updates at once.

You can also think of this as a states compression that I'll explain in the following.

**Math Reverse (Modulo States Compression)**

From $X = P_{k} + k*R$, we get that all valid predecessors $P$ can be considered as states in a very large set (if the input `target[i]` is large). So if we reverse it one step by one step the worst time complexity for reversing can be $O(m)$ where $m = \max(target)$.
But we can optimize this to $O(1)$ by using the modulo for states' set compression

The essence of $ mod $ is: performing the strongest state compression within "equivalence classes".

For example, $a \mod b$ (where $a$ and $b$ are integers and $b > 0$ ) means: compressing all integers differing by $b$ into a single representative element.

For an arbitrary $a$ that can be chosen ​​from the discrete infinite set of integers **modulo opretion compresses the infinite state space into a finite, canonical state space**, which here is integer in range $[0, b-1]$.

Back to the question, for each $P$ must be a valid array value, so we enforce: $1 ≤ P ≤ R$
We want to get that non-reversible $P = P_{k}$ which can be done by `p = x % r`.

**Edge Cases**

- `r == 0`: impossible (unless single element [1])
- `p == 0`: possible, because the compressed state is $[0, r-1]$ not $[1, r]$, so we need to round up `p = r if p == 0 else p`
- `p == x`: no progress, `x` is already non-reversible, impossible

**Approach**

Use a max-heap
Repeatedly:
- Pop maximum `X`
- Compute `R = sum - X`
- Reverse via `P = X % R`
- Push `P` back
- Stop when max-heap peek is 1

**Complexity**

- Time complexity: $O(n log n)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(n)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/construct-target-array-with-multiple-sums/solutions/7488174/)_

```python
class Solution1354_ConstructTargetArrayWithMultipleSums_Approach2:
    def isPossible(self, target: List[int]) -> bool:
        s = sum(target)
        pq = [(-v, v) for v in target if v > 1]  # (priority, val)
        heapq.heapify(pq)  # O(n) if bottom up heapify otherwise O(nlogn)
        while pq:
            _, x = heapq.heappop(pq)
            if x == 1:
                return True
            r = s - x 
            # compress state into [1, r]
            # x % r in [0, r-1] where r > 0
            if r <= 0:
                return False
            p = x % r
            p = r if p == 0 else p
            if p == x:  # current x is > 1 and its not reversable by the s-x
                return False
            s += p - x
            heapq.heappush(pq, (-p, p))
        return True
```

### 🐍 Python 3: 🐍 Python | Working Backwards with Modulo | Max-Heap 🔙 — [`Solution1354_ConstructTargetArrayWithMultipleSums_Approach3.py`](./Solution1354_ConstructTargetArrayWithMultipleSums_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

The problem asks if we can construct the `target` array starting from an array of `1`s by repeatedly replacing a number with the "sum of all numbers".

Trying to go **forward** (from `[1, 1...]` to `target`) is difficult because at every step, any index could have been updated. The branching factor is huge.

However, going **backward** is deterministic.
* In any valid state, the **largest element** must be the one that was most recently updated.
* Why? Because in the forward step `x = sum(all_elements)`, `x` is the sum of positive integers, so `x` must be strictly larger than any other individual element (assuming array length > 1).
* Therefore, we can reverse the process: `previous_val = current_max - sum(others)`.

We repeat this reduction until all elements become `1`.

**💡 Approach**

1.  **Edge Case:** If `len(target) == 1`, return `True` only if the value is `1`.
2.  **Max-Heap:** We need constant access to the largest element. Use a **Max-Heap** (simulated with negative numbers).
3.  **Track Sum:** Maintain `total_sum` of all current elements.
4.  **Reverse Loop:**
    * Pop the largest element `max_val`.
    * Calculate the sum of the *other* elements: `rest_sum = total_sum - max_val`.
    * **Optimization 1 (Done):** If `rest_sum == 1`, we can definitely reduce `max_val` down to 1 (step-by-step). Return `True`.
    * **Optimization 2 (Invalid):** If `rest_sum == 0` (only possible if other elements are 0, which is invalid) or `max_val <= rest_sum` (impossible for `max_val` to be the sum of `rest_sum + prev`), return `False`.
    * **Optimization 3 (Modulo):** Instead of subtracting `rest_sum` repeatedly (which causes TLE for inputs like `[1, 1000000000]`), use modulo: `prev_val = max_val % rest_sum`.
    * **Check Zero:** If `prev_val == 0`, it implies the previous number was 0 (invalid since we start at 1). Return `False`.
    * **Update:** Update `total_sum` and push `prev_val` back into the heap.

**📊 Complexity**

- Time complexity:
$$O(N + \log(\max(target)) \cdot \log N)$$
The number of reduction steps is logarithmic relative to the values (similar to the Euclidean algorithm for GCD), and each heap operation takes $O(\log N)$.

- Space complexity:
$$O(N)$$
We store all `N` elements in the heap.

_Explanation source: [original post](https://leetcode.com/problems/construct-target-array-with-multiple-sums/solutions/7435220/)_

```python
import heapq
class Solution1354_ConstructTargetArrayWithMultipleSums_Approach3:
    def isPossible(self, target: List[int]) -> bool:
        if len(target) == 1 :
            return target[0] == 1

        total_sum = sum(target)
        max_heap = [-x for x in target]
        heapq.heapify(max_heap)

        while -max_heap[0] > 1 :
            max_val = -heapq.heappop(max_heap)
            rest_sum = total_sum - max_val

            if rest_sum == 1 :
                return True
            if rest_sum == 0 or max_val <= rest_sum :
                return False

            prev_val = max_val%rest_sum 

            if prev_val == 0 :
                return False

            total_sum = rest_sum + prev_val
            heapq.heappush(max_heap,-prev_val)
        return True
```
