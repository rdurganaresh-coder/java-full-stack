[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3020 — Find the Maximum Number of Elements in Subset (Python)

## 📖 Problem Statement

You are given an array of **positive** integers `nums`.

You need to select a subset of `nums` which satisfies the following condition:

  * You can place the selected elements in a **0-indexed** array such that it follows the pattern: `[x, x^2, x^4, ..., x^k/2, x^k, x^k/2, ..., x^4, x^2, x]` (**Note** that `k` can be any **non-negative** power of `2`). For example, `[2, 4, 16, 4, 2]` and `[3, 9, 3]` follow the pattern while `[2, 4, 8, 4, 2]` does not.



Return _the**maximum** number of elements in a subset that satisfies these conditions._

**Example 1:**
    
    
    **Input:** nums = [5,4,1,2,2]
    **Output:** 3
    **Explanation:** We can select the subset {4,2,2}, which can be placed in the array as [2,4,2] which follows the pattern and 2^2 == 4. Hence the answer is 3.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,2,4]
    **Output:** 1
    **Explanation:** We can select the subset {1}, which can be placed in the array as [1] which follows the pattern. Hence the answer is 1. Note that we could have also selected the subsets {2}, {3}, or {4}, there may be multiple subsets which provide the same answer. 
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1_test.py`](../../../../../../test/python/arrays/lc_3020_find_the_maximum_number_of_elements_in_subset/Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1_test.py) · [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2_test.py`](../../../../../../test/python/arrays/lc_3020_find_the_maximum_number_of_elements_in_subset/Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2_test.py) · [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3_test.py`](../../../../../../test/python/arrays/lc_3020_find_the_maximum_number_of_elements_in_subset/Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1.py`](./Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1.py)

```python
class Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach1:
    def maximumLength(self, nums: List[int]) -> int:
        cnt = Counter(nums)

        one_cnt = cnt.get(1, 0)

        # ans is at least the number of occurrences of 1, rounded down to an odd number
        ans = one_cnt if one_cnt % 2 else one_cnt - 1

        cnt.pop(1, None)

        for num in cnt:
            res = 0
            x = num
            while x in cnt and cnt[x] > 1:
                res += 2
                x *= x
            ans = max(ans, res + (1 if x in cnt else -1))

        return ans
```

### 🐍 Python 2: Find Subsets using Frequency count | Memory Optimization | Simple Explanation — [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2.py`](./Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2.py)

#### 📝 Explanation

**Intuition**

A $valid~subset$ must be arranged as

$$
\begin{aligned}
[x, x^2,x^4,\ldots,x^k,x^{k/2},\ldots,x^4,x^2,x]
\end{aligned}
$$

Every value except the $center$ appears exactly twice:

- Thus, each non-center value must have at least $two$ occurrences.
- The $center$ only needs $one$ occurrence since it serves as the $peak$.

---
**Example**

$num=[2,5,2,25,16,4,256,2,390625,16,5,625,25,25,2,4,25,625]$
<div align=center>

</div>

---
The values  form $squaring~chains$ starting from some value $x$:
- We can keep extending the chain as long as the current value has at least $two~copies$.
- Once this is no longer possible, the current value can either serve as the $peak$ (if it exists) or the chain must end at the previous level.

<div align=center>

</div>

---

**Edge Case**

The only special case is $1$, since $1^n = 1$.

- A valid sequence consisting only of $1$'s must have $odd$ length.
- Thus, we simply take the $nearest~odd$ number (not exceeding its frequency).

<div align=center>

</div>

---

**Skip Logic**

To avoid processing the same chain multiple times, only process the $base~number$ (smallest possible starting value).

<div align=center>

</div>

If a value is a $perfect~square$ and its square root has at least two occurrences:

* Then, any $subset$ starting from that value can always be extended by starting from its $square~root$ instead.
* Thus, we can safely $skip$ forming the $inner~subset$ for that value.

<div align=center>

</div>

---

To avoid using $64$-$bit$ integer types like $long$:
- We can terminate the loop early when $x$ exceeds the $square~root$ of the maximum constraint ($\sqrt{10^9} \approx 31622$).

---

**Memory Optimization**

If the overhead of $unordered\_map$ is a concern, we can instead use to a $fixed-sized$ array:
- Since we only need exact counts for the smaller $base~numbers$ up to $\sqrt{10^9}$.
- Then, use a $bitset$ to simply check whether the larger $perfect~squares$ exist.

---

**Time Complexity:** $O(n + m)$ $\color{gray}(\text{amortized})$
**Space Complexity:** $O(n)$ or $O\left(\sqrt{n}\right)$

**PLEASE UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-number-of-elements-in-subset/solutions/8360414/)_

```python
class Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2:
    def maximumLength(self, nums: list[int]) -> int:
        freq = Counter(nums)
        res = (freq.pop(1, 0) - 1) | 1

        for f in freq:
            x = f
            sq = isqrt(x)
            if sq * sq == x and freq.get(sq, 0) > 1:
                continue

            n = 0
            while x < 31623 and freq.get(x, 0) > 1:
                n += 2
                x *= x

            res = max(res, n + ((x in freq) << 1) - 1)

        return res
```

### 🐍 Python 3: divide nums wrt 3, 13,177,31622 & Py3 fast code|beats 100% — [`Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3.py`](./Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
[This video explains the non-hashmap C++ solution in detail. It has the English subtitles & English sound track. Please turn on if necessary]
**📺 Video Explanation**

Before counting  `freq`, let $P=10^9$, consider the array `K[4]` with `K[0]=int(sqrt(P))` & `K[i+1]=int(sqrt(K[i]))`. One has

Since `nums` has always more than 0 element;
when `x>K[0]=M` in nums, only perfect square matters the max length! Let the container `bitset<M+1> seenSq` set the bit for the sqare root `y` for the perfect square $x=y^2$.

There are many early stops to consider in C++....

The Python solution uses Counter which extends dict. An efficient version using hash map is done for that.
**Approach**

<!-- Describe your approach to solving the problem. -->

1. declare some globals:

2. Define the function `void findK()` to precompute the array `K[4]`
3. Since some variables are global, define `void reset(vector<int>& nums)` to clear the variable before the usage for the next testcase.
4. Proceed `findK()`
5. let `xMax=0` &`n=|nums|`
6. Proceed the loop to count `freq` & set the bit for the square root of any perfect square `x>M` in `nums` for the bitset `seenSq` & find `xMax=max(x for x in nums if x<=M)`
7. If `xMax==0` which means there is no `x<=M` return 1 & don't forget to reset
8. otherwise set `ans=1`
9. If `f1=freq[1]>0`, rounded down `f1` to the odd; & set `ans=max(ans, f1-((f1 & 1)==0))`
10. For `x>1` the max length of chain $(x, x^2, x^{2^2}, ..., x^{2^{k-1}}, ...x^2, x)$ is 9; if `ans>=9` an early stop with `ans` & reset
11. Proceed the the following loop:

12. `return ans` not forget to reset.
13. The Python has much better hash map than C++; it's sugguested to use Counter to implement.
14. Add some early mechanism into the Python code & a beating 100% code is also implemented.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log\log \max(nums))$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
C++: $O(\sqrt{\max(nums)})$
Py3: $O(n)$
**Code|2ms  beats 100%**

**Python |46ms beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-number-of-elements-in-subset/solutions/8360422/)_

```python
class Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach3:
    def maximumLength(self, nums: List[int]) -> int:
        M=31622
        freq=Counter(nums)
        ans=1
        if (f1:=freq[1])>0:
            ans=f1-((f1&1)==0)
            freq.pop(1)
        if ans>=9: return ans

        for x,f in freq.items():
            if x>M: continue
            cnt=0
            y=x
            while y<=M and freq[y]>=2:
                cnt+=2
                y*=y
            cnt+=(freq[y]>=1)*2-1
            ans=max(ans, cnt)
            if ans==9: break
        return ans
```
