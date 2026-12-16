[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1131 — Maximum of Absolute Value Expression (Python)

## 📖 Problem Statement

Given two arrays of integers with equal lengths, return the maximum value of:

`|arr1[i] - arr1[j]| + |arr2[i] - arr2[j]| + |i - j|`

where the maximum is taken over all `0 <= i, j < arr1.length`.

**Example 1:**
    
    
    **Input:** arr1 = [1,2,3,4], arr2 = [-1,4,5,6]
    **Output:** 13
    

**Example 2:**
    
    
    **Input:** arr1 = [1,-2,-5,0,10], arr2 = [0,-2,-1,-7,-4]
    **Output:** 20
    

**Constraints:**

  * `2 <= arr1.length == arr2.length <= 40000`
  * `-10^6 <= arr1[i], arr2[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1131_MaximumOfAbsoluteValueExpression_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1131_maximum_of_absolute_value_expression/Solution1131_MaximumOfAbsoluteValueExpression_Approach1_test.py) · [`Solution1131_MaximumOfAbsoluteValueExpression_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1131_maximum_of_absolute_value_expression/Solution1131_MaximumOfAbsoluteValueExpression_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution1131_MaximumOfAbsoluteValueExpression_Approach1.py`](./Solution1131_MaximumOfAbsoluteValueExpression_Approach1.py)

```python
class Solution1131_MaximumOfAbsoluteValueExpression_Approach1:
    def maxAbsValExpr(self, arr1: List[int], arr2: List[int]) -> int:
        '''
        |a1[i]-a1[j]| + |a2[i]-a2[j]| + |i-j|
        total 2(+ or -)**(no. of modules) == 2**3 cases

        --> a1[i]-a1[j]+a2[i]-a2[j]+i-j
            == (a1[i]+a2[i]+i) - (a1[j]+a2[j]+j)

        --> a1[i]-a1[j]+a2[i]-a2[j]-i-j
            == (a1[i]+a2[i]-i) - (a1[j]+a2[j]-j)

        ...etc
        '''
        val1,val2,val3,val4=[],[],[],[]
        for i in range(len(arr1)):
            val1.append(i+arr1[i]+arr2[i])
            val2.append(i+arr1[i]-arr2[i])
            val3.append(i-arr1[i]+arr2[i])
            val4.append(i-arr1[i]-arr2[i])
        ans=0
        ans=max(ans,max(val1)-min(val1))
        ans=max(ans,max(val2)-min(val2))
        ans=max(ans,max(val3)-min(val3))
        ans=max(ans,max(val4)-min(val4))
        return ans
```

### 🐍 Python 2: 1131. Maximum of Absolute Value Expression — [`Solution1131_MaximumOfAbsoluteValueExpression_Approach2.py`](./Solution1131_MaximumOfAbsoluteValueExpression_Approach2.py)

#### 📝 Explanation

**Intuition**

First open the modulus and make different cases.

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-of-absolute-value-expression/solutions/7342778/)_

```python
class Solution1131_MaximumOfAbsoluteValueExpression_Approach2:
    def maxAbsValExpr(self, arr1: List[int], arr2: List[int]) -> int:
        '''
        1. Consider i > j
        2. Case 1: arr1[i] > arr1[j] & arr2[i] > arr2[j] 
            = arr1[i] - arr1[j] + arr2[i] - arr2[j] + i - j
            = (arr1[i] + arr2[i] + i) - (arr1[j] + arr2[j] + j)


        3. Case 2: arr1[i] < arr1[j] & arr2[i] > arr2[j] 
            = arr1[j] - arr1[i] + arr2[i] - arr2[j] + i - j
            = (arr2[i] - arr1[i] + i) - (arr2[j] - arr1[j] + j)

        4. Case 3: arr1[i] > arr1[j] & arr2[i] < arr2[j] 
            = arr1[i] - arr1[j] + arr2[j] - arr2[i] + i - j
            = (arr1[i] - arr2[i] + i) - (arr1[j] - arr2[j] + j)

        5. Case 4: arr1[i] < arr1[j] & arr2[i] < arr2[j] 
            = arr1[j] - arr1[i] + arr2[j] - arr2[i] + i - j
            = (arr1[j] + arr2[j] - j) - (arr1[i] + arr2[i] - i)

        6. Calculate Max for all cases
        '''

        arr_case_1 = []
        arr_case_2 = []
        arr_case_3 = []
        arr_case_4 = []

        for i in range(len(arr1)):
            arr_case_1.append(arr1[i] + arr2[i] + i)
            arr_case_2.append(arr2[i] - arr1[i] + i)
            arr_case_3.append(arr1[i] - arr2[i] + i)
            arr_case_4.append(arr1[i] + arr2[i] - i)

        case_1 = max(arr_case_1) - min(arr_case_1)
        case_2 = max(arr_case_2) - min(arr_case_2)
        case_3 = max(arr_case_3) - min(arr_case_3)
        case_4 = max(arr_case_4) - min(arr_case_4)

        output = max(case_1, case_2, case_3, case_4)

        return output
```
