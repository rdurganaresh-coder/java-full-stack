[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3074 — Apple Redistribution into Boxes (Python)

## 📖 Problem Statement

You are given an array `apple` of size `n` and an array `capacity` of size `m`.

There are `n` packs where the `i^th` pack contains `apple[i]` apples. There are `m` boxes as well, and the `i^th` box has a capacity of `capacity[i]` apples.

Return _the**minimum** number of boxes you need to select to redistribute these _`n` _packs of apples into boxes_.

**Note** that, apples from the same pack can be distributed into different boxes.

**Example 1:**
    
    
    **Input:** apple = [1,3,2], capacity = [4,3,1,5,2]
    **Output:** 2
    **Explanation:** We will use boxes with capacities 4 and 5.
    It is possible to distribute the apples as the total capacity is greater than or equal to the total number of apples.
    

**Example 2:**
    
    
    **Input:** apple = [5,5,5], capacity = [2,4,2,7]
    **Output:** 4
    **Explanation:** We will need to use all the boxes.
    

**Constraints:**

  * `1 <= n == apple.length <= 50`
  * `1 <= m == capacity.length <= 50`
  * `1 <= apple[i], capacity[i] <= 50`
  * The input is generated such that it's possible to redistribute packs of apples into boxes.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3074_AppleRedistributionIntoBoxes_Approach1_test.py`](../../../../../../test/python/arrays/lc_3074_apple_redistribution_into_boxes/Solution3074_AppleRedistributionIntoBoxes_Approach1_test.py) · [`Solution3074_AppleRedistributionIntoBoxes_Approach2_test.py`](../../../../../../test/python/arrays/lc_3074_apple_redistribution_into_boxes/Solution3074_AppleRedistributionIntoBoxes_Approach2_test.py) · [`Solution3074_AppleRedistributionIntoBoxes_Approach3_test.py`](../../../../../../test/python/arrays/lc_3074_apple_redistribution_into_boxes/Solution3074_AppleRedistributionIntoBoxes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3074_AppleRedistributionIntoBoxes_Approach1.py`](./Solution3074_AppleRedistributionIntoBoxes_Approach1.py)

```python
class Solution3074_AppleRedistributionIntoBoxes_Approach1:
    def minimumBoxes(self, apple: List[int], capacity: List[int]) -> int:
        total_apples = sum(apple)
        capacity.sort(reverse=True)

        need = 0
        while total_apples > 0:
            total_apples -= capacity[need]
            need += 1

        return need
```

### 🐍 Python 2: Greedy sort vs counting sort|beats 100% — [`Solution3074_AppleRedistributionIntoBoxes_Approach2.py`](./Solution3074_AppleRedistributionIntoBoxes_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Choose the box with the largest capacity firstly, then the box with the 2nd largest capacity etc.**
1st approach uses Greedy sort.
Later try others.
2nd approach uses counting sort.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `m=|capacity|`, `az=sum(apple)`
2. sort(capacity)
3. let `cnt=0`
4. Trasverse capacity backward
5. Each iteration do the following

**Counting Sort can solve many LC questions, also this one**

- [2966. Divide Array Into Arrays With Max Difference](https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/solutions/6855627/counting-sort-cc-vs-py3-1-linerbeats-100-xbs8/)
- [2294. Partition Array Such That Maximum Difference Is K](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/solutions/6859518/greedy-counting-sort-vs-sort-binary-search-c-beats-100-py3/)
[ LC 2294. Please turn on the English subtitles if necessary]
6. 2nd approach uses counting sort due to constraints `1 <= apple[i], capacity[i] <= 50`
7. Use C-array  `freq[51]={0}`
8. Compute `freq[x]++`, `xMax=max(capacity)` for x in capacity
9. set `x=0`
10. Use a loop to proceed

11. C code is made.
12. Python code is made by using `sorted` with `reverse=True`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(m\log m+n)$
Counting sort $O(m+n+M)$ where $M=\max(capacity)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|sort|)$
**Code greedy sort|C++ Py3 0ms**

**code Counting sort|C, C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/apple-redistribution-into-boxes/solutions/7434325/)_

```python
class Solution3074_AppleRedistributionIntoBoxes_Approach2:
    def minimumBoxes(self, apple: List[int], capacity: List[int]) -> int:
        az=sum(apple)
        for i, x in enumerate(sorted(capacity, reverse=True)):
            az-=x
            if az<=0: return i+1
        return -1
```

### 🐍 Python 3: Python 3   ||   Two Versions   ||   T/S: 99% / 98% — [`Solution3074_AppleRedistributionIntoBoxes_Approach3.py`](./Solution3074_AppleRedistributionIntoBoxes_Approach3.py)

#### 📝 Explanation

**Version 1:** Iteration

[https://leetcode.com/problems/apple-redistribution-into-boxes/submissions/1863953831/](https://leetcode.com/problems/apple-redistribution-into-boxes/submissions/1863953831/)

I could be wrong, but I think that time complexity is *O*(*N* log *N*) and space complexity is *O*(1), in which *N* ~ `len(capacity)`.

___
**Version 2:** Binary Search

[https://leetcode.com/problems/apple-redistribution-into-boxes/submissions/1863965443/](https://leetcode.com/problems/apple-redistribution-into-boxes/submissions/1863965443/)

I could be wrong, but I think that time complexity is *O*(*N* log *N*) and space complexity is *O*(1), in which *N* ~ `len(capacity)`.

_Explanation source: [original post](https://leetcode.com/problems/apple-redistribution-into-boxes/solutions/4851263/)_

```python
class Solution3074_AppleRedistributionIntoBoxes_Approach3:
    def minimumBoxes(self, apple: List[int], capacity: List[int]) -> int:

        appleCount = sum(apple)
        capacity.sort(reverse = True)

        for boxCnt, boxCap in enumerate(capacity):

            appleCount-= boxCap

            if appleCount <= 0:
                return boxCnt + 1
```
