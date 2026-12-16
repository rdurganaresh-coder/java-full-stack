[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #927 — Three Equal Parts (Python)

## 📖 Problem Statement

You are given an array `arr` which consists of only zeros and ones, divide the array into **three non-empty parts** such that all of these parts represent the same binary value.

If it is possible, return any `[i, j]` with `i + 1 < j`, such that:

  * `arr[0], arr[1], ..., arr[i]` is the first part,
  * `arr[i + 1], arr[i + 2], ..., arr[j - 1]` is the second part, and
  * `arr[j], arr[j + 1], ..., arr[arr.length - 1]` is the third part.
  * All three parts have equal binary values.



If it is not possible, return `[-1, -1]`.

Note that the entire part is used when considering what binary value it represents. For example, `[1,1,0]` represents `6` in decimal, not `3`. Also, leading zeros **are allowed** , so `[0,1,1]` and `[1,1]` represent the same value.

**Example 1:**
    
    
    **Input:** arr = [1,0,1,0,1]
    **Output:** [0,3]
    

**Example 2:**
    
    
    **Input:** arr = [1,1,0,1,1]
    **Output:** [-1,-1]
    

**Example 3:**
    
    
    **Input:** arr = [1,1,0,0,1]
    **Output:** [0,2]
    

**Constraints:**

  * `3 <= arr.length <= 3 * 10^4`
  * `arr[i]` is `0` or `1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0927_ThreeEqualParts_test.py`](../../../../../../test/python/math_bits/lc_0927_three_equal_parts/Solution0927_ThreeEqualParts_test.py)

### 🐍 Python 1: String Hashing Solution (for non binary array as well!) — [`Solution0927_ThreeEqualParts.py`](./Solution0927_ThreeEqualParts.py)

#### 📝 Explanation

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(N)

_Explanation source: [original post](https://leetcode.com/problems/three-equal-parts/solutions/7159728/)_

```python
MOD = 10**9+7

class StringHashing:
    def __init__(self,arr):
        self.hash = [0]*(len(arr)+1)
        self.pow = [1]*(len(arr)+1)
        for i in range(len(arr)):
            self.hash[i+1] = (self.hash[i]*131+arr[i])%MOD
            self.pow[i+1] = (self.pow[i]*131)%MOD
    def query(self,start,end):
        return (self.hash[end]-(self.hash[start]*self.pow[end-start]))%MOD

class Solution0927_ThreeEqualParts:
    def threeEqualParts(self, arr: List[int]) -> List[int]:
        if arr==[0]*(len(arr)):
            return [0,len(arr)-1]
        arr = arr[::-1]
        count = 0
        while arr and arr[-1]==0:
            arr.pop()
            count += 1
        arr = arr[::-1]

        pref = [0]
        for i in arr:
            pref.append(pref[-1]+i)

        sh = StringHashing(arr)

        i = 0;j = 0
        while i<len(arr):
            j = max(j,i+1)
            while j<len(arr) and arr[j]==0:
                j += 1
            # from 0 to i inclusive, then  to j to j+i then len(arr)-i-1 to len(arr)-1 and from j+i+1 to len(arr)-i-1 must be zero
            # try:
            #     print(i,j)
            #     print(sh.query(0,i+1),sh.query(j,j+i+1),sh.query(len(arr)-i-1,len(arr)))
            # except:
            #     pass
            if j+i<len(arr)-i-1 and sh.query(0,i+1)==sh.query(j,j+i+1)==sh.query(len(arr)-i-1,len(arr)) and pref[len(arr)-i-1]-pref[j+i+1]==0:
                return [count+i,count+j+i+1]
            i += 1

        return [-1,-1]
```
