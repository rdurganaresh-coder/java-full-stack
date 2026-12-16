[← Back to Binary Search](../../README.md)

# 🧩 #483 — Smallest Good Base (Python)

## 📖 Problem Statement

Given an integer `n` represented as a string, return _the smallest**good base** of_ `n`.

We call `k >= 2` a **good base** of `n`, if all digits of `n` base `k` are `1`'s.

**Example 1:**
    
    
    **Input:** n = "13"
    **Output:** "3"
    **Explanation:** 13 base 3 is 111.
    

**Example 2:**
    
    
    **Input:** n = "4681"
    **Output:** "8"
    **Explanation:** 4681 base 8 is 11111.
    

**Example 3:**
    
    
    **Input:** n = "1000000000000000000"
    **Output:** "999999999999999999"
    **Explanation:** 1000000000000000000 base 999999999999999999 is 11.
    

**Constraints:**

  * `n` is an integer in the range `[3, 10^18]`.
  * `n` does not contain any leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0483_SmallestGoodBase_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0483_smallest_good_base/Solution0483_SmallestGoodBase_Approach1_test.py) · [`Solution0483_SmallestGoodBase_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0483_smallest_good_base/Solution0483_SmallestGoodBase_Approach2_test.py)

### 🐍 Python 1: Newton Convergence via Geometric Series — [`Solution0483_SmallestGoodBase_Approach1.py`](./Solution0483_SmallestGoodBase_Approach1.py)

#### 📝 Explanation

**Intuition**

For any good base, it is stated that every digit must be 1

Hence, for any n of base k, with a result of a good base.

$k^0+k^1+k^2\cdots k^m = n $

This follows the result of a geometric series

$a+ar^1+ar^2\cdots ar^n=\frac{a(r^n-1))}{r-1}=S$

Hence

$\frac{k^m-1}{k-1}=n$

**Approach**

How to solve $\frac{k^m-1}{k-1}=n$?

This results in a transcendental equation, which cannot be solved by analytical means

Newton's method may be used to find the value for which $k$ converges. Note that the convergent value of $k$ will return the base of the number.

$k\gt1 \cap k\in \text{Z} $

Hence, if k converges to a positive integer greater than 1, that is a solution. If we set the initial value of k to 2, then the first convergent value will be the minimum.

$f(x)=\frac{k^m-1}{k-1}-n=0$

By use of Newton's method:

$k_{n+1}=k_n-\frac{\frac{k^m-1}{k-1}-n}{(\frac{m(k-1)(k^{m-1})-(k^m-1))}{(k-1)^2})}$

From here, use the Newton method to a suitable degree of accuracy.
Small amounts of rounding done just in case convergence did not occur quick enough

Return first value that converges to an integer.

It can also be derived that the number of terms $m$ can be no greater than 60.

Writing the largest possible number in the smallest possible base:

$10^{18}=2^n$
$18\log_{10}(10)=n\log_{10}(2)$
$\frac{18}{log_{10}(2)}=n\approx 59.7947$

The first integer greater than $59.7947$ is $60$
Hence, m must be less than 60

**Complexity**

- Time complexity:
$O(log(N)^2)$

_Explanation source: [original post](https://leetcode.com/problems/smallest-good-base/solutions/6591037/)_

```python
from decimal import *

class Solution0483_SmallestGoodBase_Approach1(object):
    def smallestGoodBase(self, n):

        getcontext().prec = 26

        for m in range(60,1,-1):
            k=Decimal(2)
            for i in range(300):
                k = self.newtonMethod(k,m,int(n))

            basicRoundK = round(k)

            if (round(k,6)==basicRoundK and basicRoundK>1):
                return str(basicRoundK)

    def newtonMethod(self,k,m,n):
        numerator = (((k**m)-1)/(k-1))-n

        denominatorPt1 = m*(k-1)*(k**(m-1))-((k**m)-1)
        denominatorPt2 = (k-1)**2
        totalDenom = denominatorPt1/denominatorPt2

        return k - (numerator/totalDenom)
```

### 🐍 Python 2: just a lazy solution — [`Solution0483_SmallestGoodBase_Approach2.py`](./Solution0483_SmallestGoodBase_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/smallest-good-base/solutions/8581047/)_

```python
class Solution0483_SmallestGoodBase_Approach2:
    def smallestGoodBase(self, n: str) -> str:
        #find the smallest base(k) of n where all are 1 in k 
        #we dont know how many ones we have 


        #a number can have so many ones lets assumes m ones  

        #1*(k^0)+1*(k^1)+... 1*(k^(m-1))
        #this is summation of a GP 
        #1+k+k^2+...+k^m 
        #(k^(m)-1)/(k-1)

        #find the base k for the n 
        n=int(n)

        #(k**(m)-1)//(k-1)-n==0
        for m in range(1,101):
            low=2
            high=10**18 
            while low<=high:
                mid=(low+high)>>1 
                val=(mid**(m)-1)//(mid-1)-n
                if val==0:
                    ans=mid 
                    high=mid-1
                if val>0:
                    high=mid-1 
                else:
                    low=mid+1
        return str(ans)
```
