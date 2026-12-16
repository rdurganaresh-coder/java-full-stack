[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1394 — Find Lucky Integer in an Array (Python)

## 📖 Problem Statement

Given an array of integers `arr`, a **lucky integer** is an integer that has a frequency in the array equal to its value.

Return _the largest**lucky integer** in the array_. If there is no **lucky integer** return `-1`.

**Example 1:**
    
    
    **Input:** arr = [2,2,3,4]
    **Output:** 2
    **Explanation:** The only lucky number in the array is 2 because frequency[2] == 2.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,2,3,3,3]
    **Output:** 3
    **Explanation:** 1, 2 and 3 are all lucky numbers, return the largest of them.
    

**Example 3:**
    
    
    **Input:** arr = [2,2,2,3,3]
    **Output:** -1
    **Explanation:** There are no lucky numbers in the array.
    

**Constraints:**

  * `1 <= arr.length <= 500`
  * `1 <= arr[i] <= 500`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1394_FindLuckyIntegerInAnArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_1394_find_lucky_integer_in_an_array/Solution1394_FindLuckyIntegerInAnArray_Approach1_test.py) · [`Solution1394_FindLuckyIntegerInAnArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_1394_find_lucky_integer_in_an_array/Solution1394_FindLuckyIntegerInAnArray_Approach2_test.py) · [`Solution1394_FindLuckyIntegerInAnArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_1394_find_lucky_integer_in_an_array/Solution1394_FindLuckyIntegerInAnArray_Approach3_test.py)

### 🐍 Python 1: Count freq& backward loop vs 1-liner Counter||C++ Py3 beats 100% — [`Solution1394_FindLuckyIntegerInAnArray_Approach1.py`](./Solution1394_FindLuckyIntegerInAnArray_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It's an easy question which can be done in quick.

Python code uses Counter & written in one line.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `int freq[501]={0}, xMax=0`
2. Use a loop to find `freq` & `xMax`
3. Use a backward loop to find the largest x such that `freq[x]==x`; if the loop is through, there is no such x, return -1.
4. The Python is using `Counter(arr)` to replace `freq`
5. That code is written 1-line.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(501)$
**Code||C++ 0ms**

**Python 1-liner|0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-lucky-integer-in-an-array/solutions/6920991/)_

```python
class Solution1394_FindLuckyIntegerInAnArray_Approach1:
    def findLucky(self, arr: List[int]) -> int:
        return max((x for x, f in Counter(arr).items() if x==f), default=-1)
```

### 🐍 Python 2: Beat 100% simple seven lines of code — [`Solution1394_FindLuckyIntegerInAnArray_Approach2.py`](./Solution1394_FindLuckyIntegerInAnArray_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-lucky-integer-in-an-array/solutions/6921347/)_

```python
class Solution1394_FindLuckyIntegerInAnArray_Approach2:
    def findLucky(self, arr: list[int]) -> int:
        from collections import Counter

        freq = Counter(arr)
        lucky = -1

        for num, count in freq.items():
            if num == count:
                lucky = max(lucky, num)

        return lucky
```

### 🐍 Python 3: Python3 ||  filter, then max || T/S: 99% / 96% — [`Solution1394_FindLuckyIntegerInAnArray_Approach3.py`](./Solution1394_FindLuckyIntegerInAnArray_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/find-lucky-integer-in-an-array/submissions/1686665066/](https://leetcode.com/problems/find-lucky-integer-in-an-array/submissions/1686665066/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(arr)`.

_Explanation source: [original post](https://leetcode.com/problems/find-lucky-integer-in-an-array/solutions/6921019/)_

```python
class Solution1394_FindLuckyIntegerInAnArray_Approach3:
    def findLucky(self, arr: list[int]) -> int:

        d = defaultdict(int)
        for num in arr: d[num]+= 1

        return max(filter(lambda x: d[x] == x, d), default = -1)
```
