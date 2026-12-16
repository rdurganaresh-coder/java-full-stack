[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1551 — Minimum Operations to Make Array Equal (Python)

## 📖 Problem Statement

You have an array `arr` of length `n` where `arr[i] = (2 * i) + 1` for all valid values of `i` (i.e., `0 <= i < n`).

In one operation, you can select two indices `x` and `y` where `0 <= x, y < n` and subtract `1` from `arr[x]` and add `1` to `arr[y]` (i.e., perform `arr[x] -=1 `and `arr[y] += 1`). The goal is to make all the elements of the array **equal**. It is **guaranteed** that all the elements of the array can be made equal using some operations.

Given an integer `n`, the length of the array, return _the minimum number of operations_ needed to make all the elements of arr equal.

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** 2
    **Explanation:** arr = [1, 3, 5]
    First operation choose x = 2 and y = 0, this leads arr to be [2, 3, 4]
    In the second operation choose x = 2 and y = 0 again, thus arr = [3, 3, 3].
    

**Example 2:**
    
    
    **Input:** n = 6
    **Output:** 9
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1551_MinimumOperationsToMakeArrayEqual_test.py`](../../../../../../test/python/math_bits/lc_1551_minimum_operations_to_make_array_equal/Solution1551_MinimumOperationsToMakeArrayEqual_test.py)

### 🐍 Python 1: 🎯Interview-Friendly Solution || O(1) TIME AND SPACE  ✅️ ||🧠Simple Math using AP Formula  — [`Solution1551_MinimumOperationsToMakeArrayEqual.py`](./Solution1551_MinimumOperationsToMakeArrayEqual.py)

#### 📝 Explanation

**Intuition**

- Given an integer N and to make the arr[N]={}; elements equal.
- We need to fill the N-elements array with condition :  **arr[i]=2*i+1**
- In one step, take 2 indices x and y and perform **arr[x]-=1** and **arr[y]+=1**
- Return the min number of steps required to make array elements equal

**Approach**

1. We can clearly see the array elements form a pattern - An arithmetic progression of [ **d:2** ]
2. So, We can use Sum of terms of **AP formula** to find the number of steps required to make the array elements equal.
3. W.K.T making the array elements equal to the **median** value is the efficient way. So we first take the median of arr, **Odd : N/2** , **Even : N/2** and **N/2-1**
4. Following two images is the approach for Even N and Odd N
5. FOR ODD :

FOR EVEN :
In this example, considering N/2 and N/2-1 term as a single  term - making ODD
- make all left elements of N/2-1 term equal to N/2-1 term ( 29)
- And all right elements of N/2 term equal to N/2 ( 31 )

**Complexity**

- Time complexity: **O(1)**

- Space complexity: **O(1)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-equal/solutions/7248064/)_

```python
class Solution1551_MinimumOperationsToMakeArrayEqual:
    def minOperations(self, n: int) -> int:
        a=2 # First term
        mid=n//2 # Num_Of_Terms
        res=0 
        if n%2==0:
            mid-=1
            res+=n//2
        l=2*mid # Last term
        res+=mid*((a+l)//2) #sum of terms formula n/2*(a+l)
        return res
```
