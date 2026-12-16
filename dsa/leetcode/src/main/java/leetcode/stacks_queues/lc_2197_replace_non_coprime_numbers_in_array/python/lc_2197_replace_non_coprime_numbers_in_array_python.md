[← Back to Stacks & Queues](../../README.md)

# 🧩 #2197 — Replace Non-Coprime Numbers in Array (Python)

## 📖 Problem Statement

You are given an array of integers `nums`. Perform the following steps:

  1. Find **any** two **adjacent** numbers in `nums` that are **non-coprime**.
  2. If no such numbers are found, **stop** the process.
  3. Otherwise, delete the two numbers and **replace** them with their **LCM (Least Common Multiple)**.
  4. **Repeat** this process as long as you keep finding two adjacent non-coprime numbers.



Return _the**final** modified array._ It can be shown that replacing adjacent non-coprime numbers in **any** arbitrary order will lead to the same result.

The test cases are generated such that the values in the final array are **less than or equal** to `10^8`.

Two values `x` and `y` are **non-coprime** if `GCD(x, y) > 1` where `GCD(x, y)` is the **Greatest Common Divisor** of `x` and `y`.

**Example 1:**
    
    
    **Input:** nums = [6,4,3,2,7,6,2]
    **Output:** [12,7,6]
    **Explanation:** 
    - (6, 4) are non-coprime with LCM(6, 4) = 12. Now, nums = [**_12_** ,3,2,7,6,2].
    - (12, 3) are non-coprime with LCM(12, 3) = 12. Now, nums = [**_12_** ,2,7,6,2].
    - (12, 2) are non-coprime with LCM(12, 2) = 12. Now, nums = [**_12_** ,7,6,2].
    - (6, 2) are non-coprime with LCM(6, 2) = 6. Now, nums = [12,7,_**6**_].
    There are no more adjacent non-coprime numbers in nums.
    Thus, the final modified array is [12,7,6].
    Note that there are other ways to obtain the same resultant array.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,1,1,3,3,3]
    **Output:** [2,1,1,3]
    **Explanation:** 
    - (3, 3) are non-coprime with LCM(3, 3) = 3. Now, nums = [2,2,1,1,_**3**_ ,3].
    - (3, 3) are non-coprime with LCM(3, 3) = 3. Now, nums = [2,2,1,1,_**3**_].
    - (2, 2) are non-coprime with LCM(2, 2) = 2. Now, nums = [_**2**_ ,1,1,3].
    There are no more adjacent non-coprime numbers in nums.
    Thus, the final modified array is [2,1,1,3].
    Note that there are other ways to obtain the same resultant array.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * The test cases are generated such that the values in the final array are **less than or equal** to `10^8`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2197_replace_non_coprime_numbers_in_array/Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1_test.py) · [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2197_replace_non_coprime_numbers_in_array/Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2_test.py) · [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2197_replace_non_coprime_numbers_in_array/Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1.py`](./Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1.py)

```python
class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach1:
    def replaceNonCoprimes(self, nums: List[int]) -> List[int]:
        ans = list()
        for num in nums:
            while ans:
                g = math.gcd(ans[-1], num)
                if g > 1:
                    num = ans[-1] // g * num
                    ans.pop()
                else:
                    break
            ans.append(num)

        return ans
```

### 🐍 Python 2: 💥 Beats 94% | ✅ Simple Explanation | 👶 Beginner-Friendly | ⚡ Efficient — [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2.py`](./Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2.py)

#### 📝 Explanation

**Intuition**

We’re given a list of numbers and asked to repeatedly replace adjacent **non-coprime** numbers (numbers that share a common factor greater than 1) with their **LCM** (Least Common Multiple).
This means we keep combining numbers until all adjacent numbers are **coprime** (GCD = 1).

To do this efficiently, we need a way to look at the previous number and decide whether to combine it with the current one — a **stack** is perfect for this kind of problem.

**Approach**

* We go through the list one number at a time.
* We use a **stack** to keep track of the final sequence of numbers.
* For each number:

  * While the top number on the stack and the current number are **not coprime** (i.e. their GCD is greater than 1):

    * Pop the top number off the stack.
    * Combine it with the current number by finding their **LCM**.
    * Now check again with the new number and the new top of the stack.
* After all possible merges, we push the final number onto the stack.
* In the end, the stack will contain numbers where all adjacent values are **coprime**.

**Complexity**

* **Time Complexity**:

  * $O(n \log M)$

    * Where $n$ is the number of elements in the list and $M$ is the largest number.
    * We might do multiple merges, but each merge is efficient due to using GCD.

* **Space Complexity**:

  * $O(n)$ for the stack in the worst case (when no numbers are merged).

**If you like it please Upvote.. Thank You**

_Explanation source: [original post](https://leetcode.com/problems/replace-non-coprime-numbers-in-array/solutions/7194480/)_

```python
from math import gcd

class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach2:
    def replaceNonCoprimes(self, nums: List[int]) -> List[int]:
        stack = []

        for num in nums:
            while stack:
                g = gcd(stack[-1], num)
                if g == 1:
                    break
                num = (stack.pop() * num) // g
            stack.append(num)

        return stack
```

### 🐍 Python 3: lcm+ stack-> reuse  nums|Beats 100% — [`Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3.py`](./Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It's to know that $xy=\gcd(x,y)\text{lcm}(x, y)$
[Please turn on the English subtitles if necessary]
Use the suitable container to implement stack holding the numbers.
3 implementations: 1 uses vector, other uses C-array, or just reuse `nums`
C implementation needs an implemenation for GCD, just use binary Euclidean algorithm to build it in the recursive way.(In fact, variants of Euclidean algorithm are important for number theory/cryptography)
**Reusing `nums` is a good idea thanks to the suggestion by @Kostiantyn Lazukin**.
Add a Python code.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Define the function `lcm` by using $xy=\gcd(x,y)\text{lcm}(x, y)$; `gcd` is the builtin math function
2. Let `st` be the stack holding the numbers; it can be done in several different ways.
3. Use a nested loop to proceed like the following pseudo code

4. The answer is the vector for `st`
5. 2 different implementations for `st` is made; 1 uses C-array+ 1variable for top, other uses vector
6. C implemenation is however different from C++. It reuses `nums` thanks to the suggestion by @Kostiantyn Lazukin. Since there is no builtin GCD in C, let's build it by using a variant version for the Euclidean algorithm as follows

7. Reuse `nums`, so there is no need for mallocation; just use pointer `int* ans=nums`.
8. Since Python has gcd, lcm in math, the Python solution is super easy.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)\to O(1)$
**Code lcm+stack|elasped time 14ms~17ms**

**C implementations|13ms beats 100%**

**C++ defines gcd & reuses nums 9ms|Py3 reuses nums**

_Explanation source: [original post](https://leetcode.com/problems/replace-non-coprime-numbers-in-array/solutions/7194484/)_

```python
class Solution2197_ReplaceNonCoprimeNumbersInArray_Approach3:
    def replaceNonCoprimes(self, nums: List[int]) -> List[int]:
        top=-1
        for x in nums:
            cur=x
            while top!=-1:
                g=gcd(nums[top], cur)
                if g==1: break
                cur=nums[top]//g*cur
                top-=1
            top+=1
            nums[top]=cur
        return nums[:top+1]
```
