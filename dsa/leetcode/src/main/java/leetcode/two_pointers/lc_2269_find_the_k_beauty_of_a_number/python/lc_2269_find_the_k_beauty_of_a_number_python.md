[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2269 — Find the K-Beauty of a Number (Python)

## 📖 Problem Statement

The **k-beauty** of an integer `num` is defined as the number of **substrings** of `num` when it is read as a string that meet the following conditions:

  * It has a length of `k`.
  * It is a divisor of `num`.



Given integers `num` and `k`, return _the k-beauty of_`num`.

Note:

  * **Leading zeros** are allowed.
  * `0` is not a divisor of any value.



A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** num = 240, k = 2
    **Output:** 2
    **Explanation:** The following are the substrings of num of length k:
    - "24" from "**_24_** 0": 24 is a divisor of 240.
    - "40" from "2 _**40**_ ": 40 is a divisor of 240.
    Therefore, the k-beauty is 2.
    

**Example 2:**
    
    
    **Input:** num = 430043, k = 2
    **Output:** 2
    **Explanation:** The following are the substrings of num of length k:
    - "43" from "_**43**_ 0043": 43 is a divisor of 430043.
    - "30" from "4 _**30**_ 043": 30 is not a divisor of 430043.
    - "00" from "43 _**00**_ 43": 0 is not a divisor of 430043.
    - "04" from "430 _**04**_ 3": 4 is not a divisor of 430043.
    - "43" from "4300 _**43**_ ": 43 is a divisor of 430043.
    Therefore, the k-beauty is 2.
    

**Constraints:**

  * `1 <= num <= 10^9`
  * `1 <= k <= num.length` (taking `num` as a string)

---

## 🐍 Python Solutions

**Python tests:** [`Solution2269_FindTheKBeautyOfANumber_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2269_find_the_k_beauty_of_a_number/Solution2269_FindTheKBeautyOfANumber_Approach1_test.py) · [`Solution2269_FindTheKBeautyOfANumber_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2269_find_the_k_beauty_of_a_number/Solution2269_FindTheKBeautyOfANumber_Approach2_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution2269_FindTheKBeautyOfANumber_Approach1.py`](./Solution2269_FindTheKBeautyOfANumber_Approach1.py)

```python
class Solution2269_FindTheKBeautyOfANumber_Approach1:
    def divisorSubstrings(self, v: int, k: int) -> int:
        return sum(v%u==0 for u in map(int,findall(rf'(?=(.{{{k}}}))',str(v))) if u)
```

### 🐍 Python 2: Find the K-Beauty of a Number Solution — [`Solution2269_FindTheKBeautyOfANumber_Approach2.py`](./Solution2269_FindTheKBeautyOfANumber_Approach2.py)

#### 📝 Explanation

**Intuition**

We need to count how many substrings of length k taken from the number divide the original number completely.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Convert num to string s
2. Iterate from 0 to len(s) - k
3. For each index, take substring s[i:i+k]
4. Convert it to integer sub
5. If:
- sub != 0
- num % sub == 0
- increment count
6. Return the final count

**Complexity**

- Time complexity: O(n.k)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-beauty-of-a-number/solutions/7778131/)_

```python
class Solution2269_FindTheKBeautyOfANumber_Approach2:
    def divisorSubstrings(self, num: int, k: int) -> int:
        count=0
        s=str(num)
        for i in range(len(s)-k+1):
            if int(s[i:i+k])!=0 and num%int(s[i:i+k])==0:
                count+=1
        return count
```
