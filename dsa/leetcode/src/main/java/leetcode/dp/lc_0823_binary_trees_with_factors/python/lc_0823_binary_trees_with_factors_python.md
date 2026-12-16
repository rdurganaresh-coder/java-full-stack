[← Back to Dynamic Programming](../../README.md)

# 🧩 #823 — Binary Trees With Factors (Python)

## 📖 Problem Statement

Given an array of unique integers, `arr`, where each integer `arr[i]` is strictly greater than `1`.

We make a binary tree using these integers, and each number may be used for any number of times. Each non-leaf node's value should be equal to the product of the values of its children.

Return _the number of binary trees we can make_. The answer may be too large so return the answer **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** arr = [2,4]
    **Output:** 3
    **Explanation:** We can make these trees: [2], [4], [4, 2, 2]

**Example 2:**
    
    
    **Input:** arr = [2,4,5,10]
    **Output:** 7
    **Explanation:** We can make these trees: [2], [4], [5], [10], [4, 2, 2], [10, 2, 5], [10, 5, 2].

**Constraints:**

  * `1 <= arr.length <= 1000`
  * `2 <= arr[i] <= 10^9`
  * All the values of `arr` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0823_BinaryTreesWithFactors_test.py`](../../../../../../test/python/dp/lc_0823_binary_trees_with_factors/Solution0823_BinaryTreesWithFactors_test.py)

### 🐍 Python 1: Iteration + Lookup | Explanation & Comments & Diagram — [`Solution0823_BinaryTreesWithFactors.py`](./Solution0823_BinaryTreesWithFactors.py)

#### 📝 Explanation

Approach: O(N^2) runtime O(N) space - where N=len(arr)
Iteration + Lookup
The array needs to be sorted in increasing order for this method to work.
Iterate through the array, for each array[i], we try modding with numbers to the left one by one
to find the factors of array[i]. For each factor, we can use valToCount map to lookup number of binary
trees so we don't recompute the recursion (note that there will be recursion if the factor can be broken up into more factors, so those will also be added to factors).

Diagram example: https://drive.google.com/file/d/1vwcfst55yrYAheA8glYI-enJSCd4S3x5/view?usp=sharing

_Explanation source: [original post](https://leetcode.com/problems/binary-trees-with-factors/solutions/1108180/)_

```python
class Solution0823_BinaryTreesWithFactors:
    def numFactoredBinaryTrees(self, arr: List[int]) -> int:
        arr.sort()
        #print("sorted input={}".format(arr))
        valToCount = {} #maps arr value to number of binary trees we can make having that value as root
        MOD = 10**9+7
        result = 0
        #for each arr[i] we will get the count of all possible binary trees that have arr[i] as root, and then add it to valToCount map
        for index,val in enumerate(arr):
            valResult = 1 #start off with just [arr[i]], then add more for each binary tree we can make with factors
            #find all factors (by checking to the left of val) and multiply the count of each pair of factors to get the combination for this factor pair's orientation
            for factorIdx in range(index-1,-1,-1):
                factorCandidate = arr[factorIdx]
                if val % factorCandidate == 0:
                    #this is a factor, so get the sum of the combinations for the [thisfactor,completementfactor] orientation 
                    #(i.e. this factor will go first, and later on when we iterate to another arr[factorIdx], we will use the other factor to go first).
                    factor2 = val // factorCandidate

                    #print("factorCandidate={},factor2={}".format(factorCandidate,factor2))
                    #check if factor2 exists in arr
                    if factor2 in valToCount:
                        #note that we can do lookups because any value to the left is already computed in the previous iteration of our first for loop
                        valResult += valToCount[factorCandidate] * valToCount[factor2]
                        valResult %= MOD

            #append val to map so we can reuse without having to recursively compute the result for value again
            valToCount[val] = valResult
            result += valResult
            result %= MOD

        return result
```
