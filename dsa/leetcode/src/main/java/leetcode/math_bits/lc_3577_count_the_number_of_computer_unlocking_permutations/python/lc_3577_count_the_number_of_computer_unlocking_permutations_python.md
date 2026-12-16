[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3577 — Count the Number of Computer Unlocking Permutations (Python)

## 📖 Problem Statement

You are given an array `complexity` of length `n`.

There are `n` **locked** computers in a room with labels from 0 to `n - 1`, each with its own **unique** password. The password of the computer `i` has a complexity `complexity[i]`.

The password for the computer labeled 0 is **already** decrypted and serves as the root. All other computers must be unlocked using it or another previously unlocked computer, following this information:

  * You can decrypt the password for the computer `i` using the password for computer `j`, where `j` is **any** integer less than `i` with a lower complexity. (i.e. `j < i` and `complexity[j] < complexity[i]`)
  * To decrypt the password for computer `i`, you must have already unlocked a computer `j` such that `j < i` and `complexity[j] < complexity[i]`.



Find the number of permutations of `[0, 1, 2, ..., (n - 1)]` that represent a valid order in which the computers can be unlocked, starting from computer 0 as the only initially unlocked one.

Since the answer may be large, return it **modulo** 10^9 + 7.

**Note** that the password for the computer **with label** 0 is decrypted, and _not_ the computer with the first position in the permutation.

**Example 1:**

**Input:** complexity = [1,2,3]

**Output:** 2

**Explanation:**

The valid permutations are:

  * [0, 1, 2] 
    * Unlock computer 0 first with root password.
    * Unlock computer 1 with password of computer 0 since `complexity[0] < complexity[1]`.
    * Unlock computer 2 with password of computer 1 since `complexity[1] < complexity[2]`.
  * [0, 2, 1] 
    * Unlock computer 0 first with root password.
    * Unlock computer 2 with password of computer 0 since `complexity[0] < complexity[2]`.
    * Unlock computer 1 with password of computer 0 since `complexity[0] < complexity[1]`.



**Example 2:**

**Input:** complexity = [3,3,3,4,4,4]

**Output:** 0

**Explanation:**

There are no possible permutations which can unlock all computers.

**Constraints:**

  * `2 <= complexity.length <= 10^5`
  * `1 <= complexity[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3577_count_the_number_of_computer_unlocking_permutations/Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1_test.py) · [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3577_count_the_number_of_computer_unlocking_permutations/Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2_test.py) · [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3577_count_the_number_of_computer_unlocking_permutations/Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1.py`](./Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1.py)

```python
class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1:
    def countPermutations(self, complexity: List[int]) -> int:
        n = len(complexity)
        for i in range(1, n):
            if complexity[i] <= complexity[0]:
                return 0

        ans, mod = 1, 10**9 + 7
        for i in range(2, n):
            ans = ans * i % mod
        return ans
```

### 🐍 Python 2: ✅ MOST OPTIMAL ✅ ⚡EXPLAINED⚡ — [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2.py`](./Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2.py)

```python
class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2(object):
    MOD = 10**9 + 7

    def countPermutations(self, complexity):
        n = len(complexity)
        first = complexity[0]

        for i in range(1, n):
            if complexity[i] <= first:
                return 0

        fact = 1
        for i in range(2, n):
            fact = (fact * i) % self.MOD

        return fact
```

### 🐍 Python 3: do what the hint says|beats 100% — [`Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3.py`](./Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The hint has said everything.
> Ensure that the element at index 0 has the unique minimum complexity
Fix index 0 as the first in the unlocking order.

if yes, there are $(n-1)!$ ways( which is the number of permuting $n-1$ distinct objects), otherwise 0. Not forget to do the modular reduction $\mod{10^9+7}$ during the computations.

**Permutation on {1, 2, ..., n-1}**

Let me explain more precisely. This  is pure permutation problem. Computer 0 must be on the 0th place of chain of unlocking sequence.
If there is any computer i with `complexity[i]<=complexity[0]=:x0`, no way to  place this computer i. So, the answer is 0.

Otherwise, for any computer j ($j>0$) it satisfies `complexity[j]>x0`.
the 1st place can be any computer $j_1$ with `complexity[j1]>x0`; there are $n-1$ computers to choose.
the 2nd place can be any computer $j_2\not=j_1$ with `complexity[j2]>x0`; there are $n-2$ computers to choose.
$\cdots$

There are $(n-1)(n-2)\cdots 1=n!$ ways to form the chain of unlocking sequence $0j_1j_2\cdots j_{n-1}$ where $j_1j_2\cdots j_{n-1}$ is any permuation on the set $\{1, 2\cdots ,(n-1)\}$
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `x0=complexity[0]` `n=|complexity|`
2. let `x1=min(complexity[1..(n-1)])`
3. if `x0>=x1` return 0
4. otherwise set `long long cnt=1`
5. proceed the computation `cnt*=i;
            if (cnt>=mod) cnt%=mod;` where `mod=1e9+7 for i=1..n-1`
6. return `cnt`
7. Add 1 Py3 1-liner.
8. Add a C code.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++, C 0ms**

**Python 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-computer-unlocking-permutations/solutions/7403543/)_

```python
class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3:
    def countPermutations(self, x: List[int]) -> int:
        return 0 if x[0]>=min(x[1:]) else factorial(len(x)-1)%(10**9+7)
```
