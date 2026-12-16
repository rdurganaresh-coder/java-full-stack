[← Back to Dynamic Programming](../../README.md)

# 🧩 #413 — Arithmetic Slices (Python)

## 📖 Problem Statement

An integer array is called arithmetic if it consists of **at least three elements** and if the difference between any two consecutive elements is the same.

  * For example, `[1,3,5,7,9]`, `[7,7,7,7]`, and `[3,-1,-5,-9]` are arithmetic sequences.



Given an integer array `nums`, return _the number of arithmetic**subarrays** of_ `nums`.

A **subarray** is a contiguous subsequence of the array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 3
    **Explanation:** We have 3 arithmetic slices in nums: [1, 2, 3], [2, 3, 4] and [1,2,3,4] itself.
    

**Example 2:**
    
    
    **Input:** nums = [1]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 5000`
  * `-1000 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0413_ArithmeticSlices_test.py`](../../../../../../test/python/dp/lc_0413_arithmetic_slices/Solution0413_ArithmeticSlices_test.py)

### 🐍 Python 1: Solution with Mathematical Proof  in O(1) Space ( No DP) [ Sliding Window ] — [`Solution0413_ArithmeticSlices.py`](./Solution0413_ArithmeticSlices.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The intution of this problem was first of all checking Subarrays in AP (arithematic progression).

---

**First Of all what is AP ?**
in simple words its sequence which is growing linearly or in more formally the difference between any two consecutive terms ( known as common difference ) is constant .
for ex -
[ -9,-5,-1,3,7,11, ....]
we can see the common difference is 4 ie (-5 -(-9)) or ( -1 -(-5)) or (3 - (-1)) or (11-7) ....

the nth term of AP is $$ tn = a + (n-1)*d$$
where a is first term and d is common difference

---

**So Question ask for all subarrays in AP ( with min 3 terms )**

---

let say we have valid AP subarray [1,2,3,4] ( its common diff is 1)
valid subarrays = [1,2,3] , [2,3,4] and [1,2,3,4]
ie answer is 3

ex [5,9,13,17] ( common diff is 4)
valid subarrays = [5,9,13] , [9,13,17] and [5,9,13,17]
ie answer is 3

lets take one more ex [5,9,13,17,21] ( common diff is 4)
valid subarrays = [5,9,13] , [9,13,17] , [13,17,21] , [5,9,13,17]  , [9,13,17,21]  and [5,9,13,17,21]
ie answer is 6

---

***so here we get first obervation*** - we Find the Max length of AP subarray .
All the subarrays inside it are counted properly else we will overcount.( like in [5,9,13,17,21] we already counted for subarray [5,9,13,17] )

***Second observation*** - that Number of subarrays depends on its Lenght

---

so if
| Length (x) | Subarrays f(x) |
| :--- | :--- |
| 3 | 1 |
| 4 | 3 |
| 5 | 6 |
| 6 | 10 |
| 7 | 15 |
| 8 | 21 |
|.  |  . |
|.  |  . |

---

there might not clear pattern in this sequence [ 1 3 6 10 15 21 . . . . ]
but in their difference is .
| Sequence $f(x)$ | 1 | | 3 | | 6 | | 10 | | 15 |
| :--- | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: | :-: |
| 1st Difference  | | 2 | | 3 | | 4 | | 5 | |
| 2nd Difference  | | | 1 | | 1 | | 1 | | |

so let say our $$f(x)$$ be function for number of subarrays of length x
our pattern shows
$$f(x)-f(x-1)$$ is in AP.

we can see some fimilar thing in calculus ( derivatives )
if we use try to use some mathematical manipulation here ie we can write 1 = x-(x-1)
then
$$f(x)-f(x-1) / (x-(x-1))$$ is in Ap

this $$f(x)-f(x-1) / (x-(x-1)) $$ is first order derivative of f(x) or simply differentiation of $$f(x) $$ ie $$ f'(x)$$

and again doing it we get our last sequence ( differnce of difference ) ie [ 1 1 1 1 1 ... ] which is constant .

This means $$ f(x) $$ is quadratic .

so double derivative is constant or double differentiation is constant
mathematically : $$f''(x) = constant$$  ---( and we know that constant is 1 )

so now we have $$f''(x) = 1$$  we know $$f(3) , f(4) $$and$$ f(5$$) etc
thus integrating both sides we get

$$f'(x) = 1*x + c $$        ---( c in integration const )

again integrating both sides we get
$$f(x) = (x^2)/2 + cx + d  $$  ---( d in integration const )

using f(3)= 1 and f(4)=3  we can get c =-3/2 and  d=1;
$$f(x) = (x^2)/2 - 3x/2 + 1$$

further simplifying we finally get
$$f(x) = (x-1)(x-2)/2$$;

given longest length '$$x$$' of AP subarray all valid  AP subarrays ( min len 3 ) is $$(x-1)(x-2)/2$$;

**Approach**

<!-- Describe your approach to solving the problem. -->
Maintain count = 0;
So use sliding window to find out the max length of Subarray which is in AP
then for each AP subarray use f(lenght) to calculate number of subarrays
update count += f(length)

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$ - sliding window efficiently captures each element once using that i=r-1 jumps
$$f(x) $$--O(1)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$ -- constant space  , we used no Extra space.

_Explanation source: [original post](https://leetcode.com/problems/arithmetic-slices/solutions/7353387/)_

```python
class Solution0413_ArithmeticSlices:
    def f(self, length: int) -> int: 
        return (length - 1) * (length - 2) // 2

    def numberOfArithmeticSlices(self, nums: List[int]) -> int:
        cnt = 0
        n = len(nums)
        i = 1

        while i < n:
            l = i - 1   # First term of AP (index)
            r = i       # second term of AP  (index)
            d = nums[r] - nums[l] # common difference 

            while r < n and nums[r] - nums[r - 1] == d:
                r += 1

            length = r - l    # length of AP 
            sum_val = self.f(length)  # contributions of this AP
            cnt = (cnt + sum_val) 

            i = r # we already scanned this subarray so skip/ jump

        return cnt
```
