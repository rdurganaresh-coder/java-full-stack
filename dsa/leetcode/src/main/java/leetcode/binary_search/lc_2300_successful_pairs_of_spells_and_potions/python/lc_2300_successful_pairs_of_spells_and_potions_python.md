[← Back to Binary Search](../../README.md)

# 🧩 #2300 — Successful Pairs of Spells and Potions (Python)

## 📖 Problem Statement

You are given two positive integer arrays `spells` and `potions`, of length `n` and `m` respectively, where `spells[i]` represents the strength of the `i^th` spell and `potions[j]` represents the strength of the `j^th` potion.

You are also given an integer `success`. A spell and potion pair is considered **successful** if the **product** of their strengths is **at least** `success`.

Return _an integer array_`pairs` _of length_`n` _where_`pairs[i]`_is the number of**potions** that will form a successful pair with the _`i^th` _spell._

**Example 1:**
    
    
    **Input:** spells = [5,1,3], potions = [1,2,3,4,5], success = 7
    **Output:** [4,0,3]
    **Explanation:**
    - 0^th spell: 5 * [1,2,3,4,5] = [5,_**10**_ ,_**15**_ ,_**20**_ ,_**25**_]. 4 pairs are successful.
    - 1^st spell: 1 * [1,2,3,4,5] = [1,2,3,4,5]. 0 pairs are successful.
    - 2^nd spell: 3 * [1,2,3,4,5] = [3,6,_**9**_ ,_**12**_ ,_**15**_]. 3 pairs are successful.
    Thus, [4,0,3] is returned.
    

**Example 2:**
    
    
    **Input:** spells = [3,1,2], potions = [8,5,8], success = 16
    **Output:** [2,0,2]
    **Explanation:**
    - 0^th spell: 3 * [8,5,8] = [_**24**_ ,15,_**24**_]. 2 pairs are successful.
    - 1^st spell: 1 * [8,5,8] = [8,5,8]. 0 pairs are successful. 
    - 2^nd spell: 2 * [8,5,8] = [**_16_** ,10,_**16**_]. 2 pairs are successful. 
    Thus, [2,0,2] is returned.
    

**Constraints:**

  * `n == spells.length`
  * `m == potions.length`
  * `1 <= n, m <= 10^5`
  * `1 <= spells[i], potions[i] <= 10^5`
  * `1 <= success <= 10^10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2300_successful_pairs_of_spells_and_potions/Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1_test.py) · [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2300_successful_pairs_of_spells_and_potions/Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2_test.py) · [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2300_successful_pairs_of_spells_and_potions/Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach3_test.py)

### 🐍 Python 1: (Counting)sort then Binary search vs linear||3ms Beats 99.20% — [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1.py`](./Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done very long ago. Redo it by using `std::lower_bound`
Thinking process:
`sort+ binary search-> counting sort+binary search-> counting sort+ prefix sum/suffix sum`
[This film shows how to implement a linear solution with elapsed time 1ms. Please turn on the English subtitles if necessary]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. sort the vector `potions`
2. declare the vector `result(n, 0)`
3. let `m=|potions|` & `maxPotion=potions[m-1]`
4. Proceed the loop as follows:

5. return `result`
6. The version with a custom binary search is also provided.
7. Look the constraints carefully,`1 <= n, m <= 10^5
1 <= spells[i], potions[i] <= 10^5` the sorting method can be replaced by counting sort
8. Thanks to @Kostiantyn Lazukin mentioning his solution. Based on the container `freq` for counting sort, find the prefix sum for `freq`; it is very easy to obtain a linear solution
9. Add a Python code
10. Add a C code which uses suffix sum instead of prefix sum. Reuse the array `spell` as the returning answer
**counting sort is applicable for many LC's question, but look at the constraints**

[[2294. Partition Array Such That Maximum Difference Is K](https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/solutions/6859518/greedy-counting-sort-vs-sort-binary-search-c-beats-100-py3/). Please turn on the english subtitles if necessary]
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O((n+m)\log m)\to O(n+P+m\log n)\to O(n+P+m)$ where P=$\max(portions)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)\to O(10^5)$
**Code Counting sort+ prefix Sum|C++3ms|Py3 96ms Beats 99.59%|C using suffix sum 4ms beats 100%**

**Code|29 ms Beats 98.07%|with counting sort 26ms**

**C++ using custom binary search**

_Explanation source: [original post](https://leetcode.com/problems/successful-pairs-of-spells-and-potions/solutions/7257556/)_

```python
class Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1:
    def successfulPairs(self, spells: List[int], potions: List[int], success: int) -> List[int]:
        freq=Counter(potions)
        pMax=max(freq)
        F=[0]*(1+pMax)
        for p, f in freq.items():
            F[p]=f
        freq=list(accumulate(F))
        n, m=len(spells), len(potions)
        res=[0]*n
        for i, x in enumerate(spells):
            k=(success+x-1)//x
            if k<=pMax:
                res[i]=m-freq[k-1]
        return res
```

### 🐍 Python 2: Easy Explanation || Binary Search+Sorting || JAVA,C++,PYTHON — [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2.py`](./Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2.py)

#### 📝 Explanation

**Intuition**

We are given two arrays — `spells` and `potions` — and we must find for each spell how many potions can form a *successful pair* such that:
\[
spell \times potion \geq success
\]
A brute-force approach would take \(O(n \times m)\) time since it compares each spell with every potion.
To optimize, we can **sort the potions** and use **binary search** for each spell to find the first potion that forms a successful pair.

---

**Approach**

1. Sort the `potions` array.
2. For each spell:
   - Use **binary search** to find the smallest index `i` where
     \[
     spells[k] \times potions[i] \geq success
     \]
   - The number of successful pairs is `potions.length - i`.
3. If no potion satisfies the condition, return `0` for that spell.
4. Return the final result array.

---

**Complexity**

- **Time Complexity:** \(O((n + m) \log m)\)
  - Sorting potions: \(O(m \log m)\)
  - Binary search for each spell: \(O(n \log m)\)
- **Space Complexity:** \(O(1)\)

---

_Explanation source: [original post](https://leetcode.com/problems/successful-pairs-of-spells-and-potions/solutions/7257716/)_

```python
class Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2:
    def successfulPairs(self, spells: List[int], potions: List[int], success: int) -> List[int]:
        potions.sort()
        n = len(spells)
        ans = []

        for spell in spells:
            idx = self.bs(potions, spell, success)
            ans.append(len(potions) - idx if idx != -1 else 0)
        return ans

    def bs(self, potions, strength, success):
        low, high = 0, len(potions) - 1
        idx = -1
        while low <= high:
            mid = (low + high) // 2
            if potions[mid] * strength >= success:
                idx = mid
                high = mid - 1
            else:
                low = mid + 1
        return idx
```

### 🐍 Python 3: Very Easy Solution✅✅ || Binary Search || C++ || Java || Python — [`Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach3.py`](./Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem requires us to determine, for each spell, how many potions can form a successful pair where
`**spell[i] * potions[j] ≥ success**`.

A brute-force approach would compare every spell with every potion, leading to **O(n × m)** time complexity, which is inefficient for large inputs.
To optimize, we can **sort the potions array** and use **binary search** for each spell to find the smallest potion that forms a successful pair.

---

**Approach**

1. **Sort the `potions` array** to allow efficient binary search.
2. For each spell:
   - Use binary search to find the **first potion** such that
     `spell[i] * potions[mid] ≥ success`.
   - All potions to the **right** of that index will also satisfy the condition.
   - Therefore, the count of successful pairs = `total_potions - found_index`.
3. Store these counts in the answer array and return it.

---

**Complexity**

- **Time Complexity:**
  - Sorting `potions`: `O(m log m)`
  - Binary search for each spell: `O(n log m)`
  - **Total:** `O(m log m + n log m)`

- **Space Complexity:**
  `O(1)` (excluding the output array) — since sorting is in-place and we use only a few extra variables.

---

_Explanation source: [original post](https://leetcode.com/problems/successful-pairs-of-spells-and-potions/solutions/7257807/)_

```python
from bisect import bisect_left

class Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach3:
    def successfulPairs(self, spells, potions, success):
        potions.sort()
        m = len(potions)
        ans = []

        for sp in spells:
            left, right = 0, m - 1
            index = -1

            while left <= right:
                mid = (left + right) // 2
                if sp * potions[mid] >= success:
                    index = mid
                    right = mid - 1
                else:
                    left = mid + 1

            ans.append(0 if index == -1 else m - index)

        return ans
```
