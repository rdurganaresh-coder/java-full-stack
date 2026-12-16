[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1356 — Sort Integers by The Number of 1 Bits (Python)

## 📖 Problem Statement

You are given an integer array `arr`. Sort the integers in the array in ascending order by the number of `1`'s in their binary representation and in case of two or more integers have the same number of `1`'s you have to sort them in ascending order.

Return _the array after sorting it_.

**Example 1:**
    
    
    **Input:** arr = [0,1,2,3,4,5,6,7,8]
    **Output:** [0,1,2,4,8,3,5,6,7]
    **Explantion:** [0] is the only integer with 0 bits.
    [1,2,4,8] all have 1 bit.
    [3,5,6] have 2 bits.
    [7] has 3 bits.
    The sorted array by bits is [0,1,2,4,8,3,5,6,7]
    

**Example 2:**
    
    
    **Input:** arr = [1024,512,256,128,64,32,16,8,4,2,1]
    **Output:** [1,2,4,8,16,32,64,128,256,512,1024]
    **Explantion:** All integers have 1 bit in the binary representation, you should just sort them in ascending order.
    

**Constraints:**

  * `1 <= arr.length <= 500`
  * `0 <= arr[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1356_sort_integers_by_the_number_of_1_bits/Solution1356_SortIntegersByTheNumberOf1Bits_Approach1_test.py) · [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1356_sort_integers_by_the_number_of_1_bits/Solution1356_SortIntegersByTheNumberOf1Bits_Approach2_test.py) · [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1356_sort_integers_by_the_number_of_1_bits/Solution1356_SortIntegersByTheNumberOf1Bits_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach1.py`](./Solution1356_SortIntegersByTheNumberOf1Bits_Approach1.py)

```python
class Solution1356_SortIntegersByTheNumberOf1Bits_Approach1:
    def sortByBits(self, arr: List[int]) -> List[int]:
        arr.sort(key = lambda num: (num.bit_count(), num))
        return arr
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach2.py`](./Solution1356_SortIntegersByTheNumberOf1Bits_Approach2.py)

```python
class Solution1356_SortIntegersByTheNumberOf1Bits_Approach2:
    def sortByBits(self, arr: List[int]) -> List[int]:
        def find_weight(num):
            mask = 1
            weight = 0

            while num:
                if num & mask:
                    weight += 1
                    num ^= mask

                mask <<= 1

            return weight

        arr.sort(key = lambda num: (find_weight(num), num))
        return arr
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1356_SortIntegersByTheNumberOf1Bits_Approach3.py`](./Solution1356_SortIntegersByTheNumberOf1Bits_Approach3.py)

```python
class Solution1356_SortIntegersByTheNumberOf1Bits_Approach3:
    def sortByBits(self, arr: List[int]) -> List[int]:
        def find_weight(num):
            weight = 0

            while num:
                weight += 1
                num &= (num - 1)

            return weight

        arr.sort(key = lambda num: (find_weight(num), num))
        return arr
```
