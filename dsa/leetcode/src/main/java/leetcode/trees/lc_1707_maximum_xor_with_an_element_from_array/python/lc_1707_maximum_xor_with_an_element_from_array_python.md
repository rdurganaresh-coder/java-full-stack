[← Back to Trees & Tries](../../README.md)

# 🧩 #1707 — Maximum XOR With an Element From Array (Python)

## 📖 Problem Statement

You are given an array `nums` consisting of non-negative integers. You are also given a `queries` array, where `queries[i] = [x_i, m_i]`.

The answer to the `i^th` query is the maximum bitwise `XOR` value of `x_i` and any element of `nums` that does not exceed `m_i`. In other words, the answer is `max(nums[j] XOR x_i)` for all `j` such that `nums[j] <= m_i`. If all elements in `nums` are larger than `m_i`, then the answer is `-1`.

Return _an integer array_`answer` _where_`answer.length == queries.length` _and_`answer[i]`_is the answer to the_`i^th` _query._

**Example 1:**
    
    
    **Input:** nums = [0,1,2,3,4], queries = [[3,1],[1,3],[5,6]]
    **Output:** [3,3,7]
    **Explanation:**
    1) 0 and 1 are the only two integers not greater than 1. 0 XOR 3 = 3 and 1 XOR 3 = 2. The larger of the two is 3.
    2) 1 XOR 2 = 3.
    3) 5 XOR 2 = 7.
    

**Example 2:**
    
    
    **Input:** nums = [5,2,4,6,6,3], queries = [[12,4],[8,1],[6,3]]
    **Output:** [15,-1,5]
    

**Constraints:**

  * `1 <= nums.length, queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= nums[j], x_i, m_i <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1707_MaximumXorWithAnElementFromArray_Approach1_test.py`](../../../../../../test/python/trees/lc_1707_maximum_xor_with_an_element_from_array/Solution1707_MaximumXorWithAnElementFromArray_Approach1_test.py) · [`Solution1707_MaximumXorWithAnElementFromArray_Approach2_test.py`](../../../../../../test/python/trees/lc_1707_maximum_xor_with_an_element_from_array/Solution1707_MaximumXorWithAnElementFromArray_Approach2_test.py) · [`Solution1707_MaximumXorWithAnElementFromArray_Approach3_test.py`](../../../../../../test/python/trees/lc_1707_maximum_xor_with_an_element_from_array/Solution1707_MaximumXorWithAnElementFromArray_Approach3_test.py)

### 🐍 Python 1: Offline Queries + Binary Trie for Maximum XOR — [`Solution1707_MaximumXorWithAnElementFromArray_Approach1.py`](./Solution1707_MaximumXorWithAnElementFromArray_Approach1.py)

#### 📝 Explanation

**Intuition**

For each query `[x, m]`, we need to find the maximum value of `x XOR num` among all `num` such that `num <= m`.

A Binary Trie can find the maximum XOR efficiently, but we first need to make sure that the Trie contains only numbers satisfying the query's limit.

We can solve this efficiently using **offline queries**:
- Sort `nums`.
- Sort queries by their limit `m`.
- Process queries from smallest `m` to largest.
- As `m` increases, insert all newly eligible numbers into the Binary Trie.
- Then query the Trie for the maximum XOR with `x`.

**Approach**

1. Sort `nums` in increasing order.
2. Store each query as `(m, x, index)` so we can sort queries by `m` while remembering their original positions.
3. Sort the queries by `m`.
4. Maintain a pointer `j` over `nums`.
5. For each query `(m, x, index)`:
   - Insert every number `nums[j] <= m` into the Binary Trie.
   - If no number has been inserted, the query has no valid answer, so store `-1`.
   - Otherwise, use the Binary Trie to find the maximum XOR with `x`.
6. Store the result at the query's original index.
7. Return the answer array.

In the Binary Trie, for every bit:
- Prefer the opposite bit because it makes that XOR bit equal to `1`.
- If the opposite bit does not exist, follow the same bit.

**Complexity**

- **Time complexity:** $$O(n\log n + q\log q + 31(n+q)) = O(n\log n + q\log q)$$
  Sorting `nums` and the queries takes `O(n log n + q log q)`. Each number is inserted once and each query performs a 31-bit Trie search.

- **Space complexity:** $$O(31n + q) = O(n+q)$$
  The Binary Trie stores at most 31 nodes per inserted number, while the queries and answer array require `O(q)` space.

**⭐ If this solution helped you, please **consider upvoting** it!**

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/solutions/8492428/)_

```python
class TrieNode:
    def __init__(self):
        self.children = [None, None]


class Trie:
    def __init__(self):
        self.root = TrieNode()

    def insert(self, num):
        node = self.root

        for i in range(30, -1, -1):
            b = (num >> i) & 1

            if node.children[b] is None:
                node.children[b] = TrieNode()

            node = node.children[b]

    def mXor(self, num):
        node = self.root
        op = 0

        for i in range(30, -1, -1):
            b = (num >> i) & 1
            o = 1 - b

            if node.children[o] is not None:
                op |= (1 << i)
                node = node.children[o]
            else:
                node = node.children[b]

        return op


class Solution1707_MaximumXorWithAnElementFromArray_Approach1:
    def maximizeXor(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        nums.sort()

        qs = []

        for i, (x, m) in enumerate(queries):
            qs.append((m, x, i))

        qs.sort()

        t = Trie()
        j = 0
        ans = [-1] * len(queries)

        for m, x, i in qs:
            while j < len(nums) and nums[j] <= m:
                t.insert(nums[j])
                j += 1

            if j == 0:
                ans[i] = -1
            else:
                ans[i] = t.mXor(x)

        return ans
```

### 🐍 Python 2: Maximum XOR With an Element from Array — Bitwise Trie & Offline Query Optimization. — [`Solution1707_MaximumXorWithAnElementFromArray_Approach2.py`](./Solution1707_MaximumXorWithAnElementFromArray_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/solutions/8128049/)_

```python
class Trie:
    def __init__(self):
        self.tree = {}   
        self.bits = 31

    # adds binary representation of a number to trie
    def add(self,value):
        node = self.tree
        for i in range(self.bits,-1,-1):
            bit = 1 if (1<<i) & value else 0
            if bit not in node : node[bit] = {}
            node = node[bit]
        return 

    # finda max Xor of 'value' with every number present in trie
    def findMax(self,value):
        if not self.tree : return -1   
        node = self.tree
        maxXor = 0
        for i in range(self.bits,-1,-1):
            bit = 1 if (1<<i) & value else 0
            req = 1-bit
            if req in node:
                maxXor |= (1<<i)
                node = node[req]
            else:
                node = node[bit]
        return maxXor

class Solution1707_MaximumXorWithAnElementFromArray_Approach2:
    def maximizeXor(self, nums: List[int], queries: List[List[int]]) -> List[int]:

        ln = len(nums)
        trie = Trie()

        nums.sort()
        queries = [ [i[0],i[1],ind] for ind,i in enumerate(queries)]
        queries.sort(key = lambda x : x[1])

        res = [-1] * len(queries)

        ind = 0
        for x,maxValue,i in queries:
            while ind < ln and nums[ind] <= maxValue:
                trie.add(nums[ind])
                ind += 1
            res[i] = trie.findMax(x)

        return res
```

### 🐍 Python 3: Easy Beginner Friendly Explained Solution (Greedy + Trie)-  Accepted & Easy to understand slow (T_T) — [`Solution1707_MaximumXorWithAnElementFromArray_Approach3.py`](./Solution1707_MaximumXorWithAnElementFromArray_Approach3.py)

#### 📝 Explanation

**Intuition**

1. Basic solution is O(N^2) - run loop for every queries and find the maximum after doing xor nums[i]^queries[j][0].
1. But After watching the constraints it was enough to predict the complexity i.e O(nlogn).
1. The advanced version of the XOR operation for two numbers includes an additional constraint: the resulting value must be less than the specified limit.
1. **Now It's clear that we have to use trie to store the values but the major challenge is we don't know whether value is smaller or not while computing the XOR?**
1. To address the aforementioned issue, we will sort the array of queries and keep track of their exact positions while returning the results.
1. Also sort the nums array, we will refrain from adding data into the trie if it's smaller the queries[i] value.
2. From point **5 & 6** we made our solution similar to max xor of 2 numbers problem.

****
**Approach**

1. Generate a result list with default value -1 and size matches the length of the queries array.
2. Sort both the queries and nums array.
2. Start the loop for every query to find the solution.
3. Check if the mi is smaller or not than the values in nums , if yes then just continue.
4. If point 4 is invalid then run a loop and insert the binary values in Trie until point nums[i] value becomes greater again than the expected mi.
5. Then try to search the max value in Trie. (max_value approach below)
6. Append the value at exact location and return the result at last.

**SEARCH MAX:** **EASY-PEASY**

Basic concept of xor is needed & greedy logic.
1.  Basic xor 1^1 = 0 , 0^0 = 0 , 1^0 = 1
2.  Now run on every bit greedily think if my significant bit is 1 then i don't even care about that much about my lower bits because 2^i is always  greater for 2^(i-1), 2^(i-2) .... 0
3. So, if my current bit is 0 then I will always select 1 or if my current bit is 1 then i will select 0.
4. If no option left then i will select the 1 in case of 1 or 0 in case of 0.

**DO KINDLY READ THE OTHER SOLUTIONS AS WELL BEAUTIFUL MATH BASED SOLUTIONS (THIS IS A BASIC SOLUTION NO FUN IN IT)**

****
**Complexity**

- Time complexity: O(NlogN)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(3 * 32 * N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/solutions/6177836/)_

```python
class Trie:

    def __init__(self):
        self.trieNode = {"end": False}
    def insert(self, bit):
        pnt = self
        for i in bit:
            if i not in pnt.trieNode:
                pnt.trieNode[i] = Trie()
            pnt = pnt.trieNode[i]
        pnt.trieNode["end"] = True

    def search(self, bit):
        pnt = self
        ans = ''
        for i in bit:
            if i == '0':
                if "1" in pnt.trieNode:
                    pnt = pnt.trieNode['1']
                    ans += '1'
                    continue
                pnt = pnt.trieNode['0']
                ans += '0'
            else:
                if "0" in pnt.trieNode:
                    pnt = pnt.trieNode['0']
                    ans += '1'
                    continue
                pnt = pnt.trieNode['1']
                ans += '0'
        return int(ans,2)




class Solution1707_MaximumXorWithAnElementFromArray_Approach3:
    def sort_2d_with_index(self,arr):
        indexed_arr = [(i, row) for i, row in enumerate(arr)]
        indexed_arr.sort(key=lambda x: x[1][1])  # Sorting by second element of each row
        sorted_arr = [row[1] for row in indexed_arr]  # Sorted rows
        original_indices = [row[0] for row in indexed_arr]  # Original indices
        return sorted_arr, original_indices

    def maximizeXor(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        trieObj = Trie()
        result = [-1 for i in range(len(queries))]
        newQ, indArr = self.sort_2d_with_index(queries)
        nums.sort()
        start = 0
        for row, i in enumerate(newQ):
            xV,cV = i
            if(cV<nums[0]):
                continue

            for j in range(start,len(nums)):
                if(nums[start] > cV):
                    break
                binary = format(nums[start],'032b')
                trieObj.insert(binary)
                start += 1
            binary = format(xV,'032b')
            result[indArr[row]] = trieObj.search(binary)
        return result
```
