[← Back to Binary Search](../../README.md)

# 🧩 #754 — Reach a Number (Python)

## 📖 Problem Statement

You are standing at position `0` on an infinite number line. There is a destination at position `target`.

You can make some number of moves `numMoves` so that:

  * On each move, you can either go left or right.
  * During the `i^th` move (starting from `i == 1` to `i == numMoves`), you take `i` steps in the chosen direction.



Given the integer `target`, return _the**minimum** number of moves required (i.e., the minimum _`numMoves` _) to reach the destination_.

**Example 1:**
    
    
    **Input:** target = 2
    **Output:** 3
    **Explanation:**
    On the 1^st move, we step from 0 to 1 (1 step).
    On the 2^nd move, we step from 1 to -1 (2 steps).
    On the 3^rd move, we step from -1 to 2 (3 steps).
    

**Example 2:**
    
    
    **Input:** target = 3
    **Output:** 2
    **Explanation:**
    On the 1^st move, we step from 0 to 1 (1 step).
    On the 2^nd move, we step from 1 to 3 (2 steps).
    

**Constraints:**

  * `-10^9 <= target <= 10^9`
  * `target != 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0754_ReachANumber_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0754_reach_a_number/Solution0754_ReachANumber_Approach1_test.py) · [`Solution0754_ReachANumber_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0754_reach_a_number/Solution0754_ReachANumber_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0754_ReachANumber_Approach1.py`](./Solution0754_ReachANumber_Approach1.py)

```python
class Solution0754_ReachANumber_Approach1(object):
    def reachNumber(self, target):
        target = abs(target)
        k = 0
        while target > 0:
            k += 1
            target -= k

        return k if target % 2 == 0 else k + 1 + k%2
```

### 🐍 Python 2: Mathematical Solution With Derivation - Beats 100% Python — [`Solution0754_ReachANumber_Approach2.py`](./Solution0754_ReachANumber_Approach2.py)

#### 📝 Explanation

**Intuition**

First assume that there is a sum of $n$ integers.
Then, acknowledge that when travelling backwards, it is equivalent to subtracting $2i$ from $n$, where $i$ is the value of the integer that was flipped.

Any number hence be written as the sum of $n$ integers subtracted by the sum of the set of all $i$ values. Let the set of all $i$ values be $I$

Hence:

$\sum_{r=1}^{n}r-2\sum{I}=x$

where $n\le2x-1$

Where $x$ is the target value.

**Deriving the upper bound of n**

The bound of $2x-1$ is derived from the fact that the maximum number of 'turns' required to reach a value is $2x-1$, as:
$1=1$
$1-2=-1$
$1-2+3=2$
$1-2+3-4=-2$
$1-2+3-4+5=3$
The pattern follows the difference of odd and even numbers which, when derived, yields $2x-1$ as the maximum number of turns taken to achieve $x$.

**Formatting and Solving The Equation**

$\sum_{r=1}^{n}r-2\sum{I}=x$

Let:

$\sum{I} =S$
$\sum_{r=1}^{n}r=\frac{n(n+1)}{2}$

Hence:

$\frac{n(n+1)}{2}-2S=x$

Solving for $S$ yields:

$\frac{n(n+1)-2x}{4}=S=\sum{I}$

As $\sum{I}$ is the sum of a set of integers, we know that a solution only exists when $\frac{n(n+1)-2x}{4}$ yields an integer. We also know that $\sum{I}>0$.

**Deriving the lower bound of n**

Since $\sum{I}>0$ is true, we know the first value of n must satisfy:

$\frac{n(n+1)-2x}{4}>0$

Hence:
$n_{min}=\left\lceil \frac{1+\sqrt{1+8x}}{2} \right\rceil$

Where $x$ is the target value.

**Finding the solution**

Hence, for the range:

$\left\lceil \frac{1+\sqrt{1+8x}}{2} \right\rceil\le n\le2x-1$

Return the first value that yields:

$\frac{n(n+1)-2x}{4}=S$

Where $S\in \mathrm{Z}^{+}$

**Complexity**

- Time complexity:
$O(n)$

_Explanation source: [original post](https://leetcode.com/problems/reach-a-number/solutions/6937008/)_

```python
class Solution0754_ReachANumber_Approach2:
    def reachNumber(self, target: int) -> int:
        target=abs(target)
        firstN = math.ceil((-1+((1+8*target)**0.5))/2)
        for n in range(firstN,2*target):
            S = (n*(n+1)-2*target)/4
            if int(S)==S:
                return n
```
