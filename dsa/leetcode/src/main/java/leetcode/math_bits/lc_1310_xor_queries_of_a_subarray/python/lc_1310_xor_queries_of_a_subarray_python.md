[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1310 — XOR Queries of a Subarray (Python)

## 📖 Problem Statement

You are given an array `arr` of positive integers. You are also given the array `queries` where `queries[i] = [left_i, right_i]`.

For each query `i` compute the **XOR** of elements from `left_i` to `right_i` (that is, `arr[left_i] XOR arr[left_i + 1] XOR ... XOR arr[right_i]` ).

Return an array `answer` where `answer[i]` is the answer to the `i^th` query.

**Example 1:**
    
    
    **Input:** arr = [1,3,4,8], queries = [[0,1],[1,2],[0,3],[3,3]]
    **Output:** [2,7,14,8] 
    **Explanation:** 
    The binary representation of the elements in the array are:
    1 = 0001 
    3 = 0011 
    4 = 0100 
    8 = 1000 
    The XOR values for queries are:
    [0,1] = 1 xor 3 = 2 
    [1,2] = 3 xor 4 = 7 
    [0,3] = 1 xor 3 xor 4 xor 8 = 14 
    [3,3] = 8
    

**Example 2:**
    
    
    **Input:** arr = [4,8,2,10], queries = [[2,3],[1,3],[0,0],[0,3]]
    **Output:** [8,0,4,4]
    

**Constraints:**

  * `1 <= arr.length, queries.length <= 3 * 10^4`
  * `1 <= arr[i] <= 10^9`
  * `queries[i].length == 2`
  * `0 <= left_i <= right_i < arr.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1310_XorQueriesOfASubarray_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1310_xor_queries_of_a_subarray/Solution1310_XorQueriesOfASubarray_Approach1_test.py) · [`Solution1310_XorQueriesOfASubarray_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1310_xor_queries_of_a_subarray/Solution1310_XorQueriesOfASubarray_Approach2_test.py) · [`Solution1310_XorQueriesOfASubarray_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1310_xor_queries_of_a_subarray/Solution1310_XorQueriesOfASubarray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1310_XorQueriesOfASubarray_Approach1.py`](./Solution1310_XorQueriesOfASubarray_Approach1.py)

```python
class Solution1310_XorQueriesOfASubarray_Approach1:
    def xorQueries(self, arr: List[int], queries: List[List[int]]) -> List[int]:
        result = []
        # Process each query
        for q in queries:
            xor_sum = 0
            # Calculate XOR for the range [q[0], q[1]]
            for i in range(q[0], q[1] + 1):
                xor_sum ^= arr[i]
            result.append(xor_sum)
        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1310_XorQueriesOfASubarray_Approach2.py`](./Solution1310_XorQueriesOfASubarray_Approach2.py)

```python
class Solution1310_XorQueriesOfASubarray_Approach2:
    def xorQueries(self, arr: List[int], queries: List[List[int]]) -> List[int]:
        # Build prefix XOR array
        prefix_xor = [0] * (len(arr) + 1)
        for i in range(len(arr)):
            prefix_xor[i + 1] = prefix_xor[i] ^ arr[i]

        # Store the XOR result for each query in a variable
        result = [prefix_xor[r + 1] ^ prefix_xor[l] for l, r in queries]
        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1310_XorQueriesOfASubarray_Approach3.py`](./Solution1310_XorQueriesOfASubarray_Approach3.py)

```python
class Solution1310_XorQueriesOfASubarray_Approach3:
    def xorQueries(self, arr, queries):
        result = []

        # Step 1: Convert arr into an in-place prefix XOR array
        for i in range(1, len(arr)):
            arr[i] ^= arr[i - 1]

        # Step 2: Resolve each query using the prefix XOR array
        for left, right in queries:
            if left > 0:
                result.append(arr[left - 1] ^ arr[right])
            else:
                result.append(arr[right])

        return result
```
