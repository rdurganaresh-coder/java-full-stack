[← Back to Design & Data Structures](../../README.md)

# 🧩 #1865 — Finding Pairs With a Certain Sum (Python)

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2`. You are tasked to implement a data structure that supports queries of two types:

  1. **Add** a positive integer to an element of a given index in the array `nums2`.
  2. **Count** the number of pairs `(i, j)` such that `nums1[i] + nums2[j]` equals a given value (`0 <= i < nums1.length` and `0 <= j < nums2.length`).



Implement the `FindSumPairs` class:

  * `FindSumPairs(int[] nums1, int[] nums2)` Initializes the `FindSumPairs` object with two integer arrays `nums1` and `nums2`.
  * `void add(int index, int val)` Adds `val` to `nums2[index]`, i.e., apply `nums2[index] += val`.
  * `int count(int tot)` Returns the number of pairs `(i, j)` such that `nums1[i] + nums2[j] == tot`.



**Example 1:**
    
    
    **Input**
    ["FindSumPairs", "count", "add", "count", "count", "add", "add", "count"]
    [[[1, 1, 2, 2, 2, 3], [1, 4, 5, 2, 5, 4]], [7], [3, 2], [8], [4], [0, 1], [1, 1], [7]]
    **Output**
    [null, 8, null, 2, 1, null, null, 11]
    
    **Explanation**
    FindSumPairs findSumPairs = new FindSumPairs([1, 1, 2, 2, 2, 3], [1, 4, 5, 2, 5, 4]);
    findSumPairs.count(7);  // return 8; pairs (2,2), (3,2), (4,2), (2,4), (3,4), (4,4) make 2 + 5 and pairs (5,1), (5,5) make 3 + 4
    findSumPairs.add(3, 2); // now nums2 = [1,4,5,**_4_**,5,4]
    findSumPairs.count(8);  // return 2; pairs (5,2), (5,4) make 3 + 5
    findSumPairs.count(4);  // return 1; pair (5,0) makes 3 + 1
    findSumPairs.add(0, 1); // now nums2 = [**_2_** ,4,5,4,5,4]
    findSumPairs.add(1, 1); // now nums2 = [2,**_5_** ,5,4,5,4]
    findSumPairs.count(7);  // return 11; pairs (2,1), (2,2), (2,4), (3,1), (3,2), (3,4), (4,1), (4,2), (4,4) make 2 + 5 and pairs (5,3), (5,5) make 3 + 4
    

**Constraints:**

  * `1 <= nums1.length <= 1000`
  * `1 <= nums2.length <= 10^5`
  * `1 <= nums1[i] <= 10^9`
  * `1 <= nums2[i] <= 10^5`
  * `0 <= index < nums2.length`
  * `1 <= val <= 10^5`
  * `1 <= tot <= 10^9`
  * At most `1000` calls are made to `add` and `count` **each**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1865_FindingPairsWithACertainSum_Approach1_test.py`](../../../../../../test/python/design/lc_1865_finding_pairs_with_a_certain_sum/Solution1865_FindingPairsWithACertainSum_Approach1_test.py) · [`Solution1865_FindingPairsWithACertainSum_Approach2_test.py`](../../../../../../test/python/design/lc_1865_finding_pairs_with_a_certain_sum/Solution1865_FindingPairsWithACertainSum_Approach2_test.py) · [`Solution1865_FindingPairsWithACertainSum_Approach3_test.py`](../../../../../../test/python/design/lc_1865_finding_pairs_with_a_certain_sum/Solution1865_FindingPairsWithACertainSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1865_FindingPairsWithACertainSum_Approach1.py`](./Solution1865_FindingPairsWithACertainSum_Approach1.py)

```python
class FindSumPairs:

    def __init__(self, nums1: List[int], nums2: List[int]):
        self.nums1 = nums1
        self.nums2 = nums2
        self.cnt = Counter(nums2)

    def add(self, index: int, val: int) -> None:
        _nums2, _cnt = self.nums2, self.cnt

        _cnt[_nums2[index]] -= 1
        _nums2[index] += val
        _cnt[_nums2[index]] += 1

    def count(self, tot: int) -> int:
        _nums1, _cnt = self.nums1, self.cnt

        ans = 0
        for num in _nums1:
            if (rest := tot - num) in _cnt:
                ans += _cnt[rest]
        return ans
```

### 🐍 Python 2: Brute --> Better --> Optimal  (Something New) — [`Solution1865_FindingPairsWithACertainSum_Approach2.py`](./Solution1865_FindingPairsWithACertainSum_Approach2.py)

#### 📝 Explanation

**🔍 Problem Summary**

You’re given two arrays:

* `nums1` (length ≤ 1000)
* `nums2` (length ≤ 100000)

You need to support:

* `add(index, val)` → `nums2[index] += val`
* `count(tot)` → return number of `(i, j)` pairs where `nums1[i] + nums2[j] == tot`

---

**✅ Approach 1: Brute-Force**

**Intuition**

Loop through all pairs `(i, j)` and check if the sum equals the target.

**Complexity**

* Time: `O(n1 * n2)` for each `count` call
* Space: `O(1)`

**⚙️ Approach 2: Better Using HashMap on-the-fly**

**Intuition**

Each `count(tot)` can use a hashmap of `nums2` frequencies (built fresh each time).

---

**Complexity**

* Time: `O(n^2)` for count
* Space: `O(n^2)`

---

**🚀 Approach 3: Optimal (Persistent Frequency Map)**

**Intuition**

Precompute frequency of elements in `nums2` and update on-the-fly.

**Complexity**

* `add(index, val)` → `O(1)`
* `count(tot)` → `O(n1)`
* Space: `O(n2)` for the frequency map

---

**🔬 Deep Testcase Explanation**

**Example**

1. **count(7)** → Find `i, j` where `nums1[i] + nums2[j] == 7`
   For each value in `nums1`, check `tot - val` in `nums2_freq`:

   * 1 → need 6 → no
   * 2 → need 5 → exists 3 times
   * 3 → need 4 → exists 2 times
     So total: `3*3 + 1*2 = 11`

2. **add(3, 2)** → index 3 in `nums2` becomes 4 → freq of 2--, 4++

3. **count(8)** →
   Need pairs adding to 8

   * 3 → needs 5 → freq = 3
     So only (5,2) and (5,4) → Total = 2

---

**📊 Comparison of Approaches**

$$O(n)$$
| Approach    | Time for `add()` | Time for `count()` | Extra Space | Notes                         |
| ----------- | ---------------- | ------------------ | ----------- | ----------------------------- |
| Brute-force | $$O(1) $$            | $$O(n^1 × n^2)$$         | $$O(1)$$        | Too slow for large inputs     |
| Better      | O(1)             |$$ O(n^2) $$             | O$$(n^2)$$       | Builds map each time          |
| ✅ Optimal   | O(1)             |$$ O(n^1)$$              | O$$(n^2) $$      | Maintains freq map of `nums2` |

**📘 Deep Test Case Explanation (Optimal Approach)**

**Step-by-step**

* `nums1 = [1, 1, 2, 2, 2, 3]`
* `nums2 = [1, 4, 5, 2, 5, 4]`

Precomputed freq of nums2:

Now we compute for each element of `nums1` the needed complement:

| nums1\[i] | target - nums1\[i] | freq in nums2 | Contribution |
| --------- | ------------------ | ------------- | ------------ |
| 1         | 6                  | 0             | 0            |
| 1         | 6                  | 0             | 0            |
| 2         | 5                  | 2             | 2            |
| 2         | 5                  | 2             | 2            |
| 2         | 5                  | 2             | 2            |
| 3         | 4                  | 2             | 2            |

Total = `0 + 0 + 2 + 2 + 2 + 2 = 8`

_Explanation source: [original post](https://leetcode.com/problems/finding-pairs-with-a-certain-sum/solutions/6924332/)_

```python
class FindSumPairs:
    def __init__(self, nums1, nums2):
        self.n1 = nums1
        self.n2 = nums2

    def add(self, index, val):
        self.n2[index] += val

    def count(self, tot):
        res = 0
        for x in self.n1:
            for y in self.n2:
                if x + y == tot:
                    res += 1
        return res
```

### 🐍 Python 3: Simple Solution — [`Solution1865_FindingPairsWithACertainSum_Approach3.py`](./Solution1865_FindingPairsWithACertainSum_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/finding-pairs-with-a-certain-sum/solutions/6925615/)_

```python
class FindSumPairs:
    def __init__(self, nums1: List[int], nums2: List[int]):
        self.nums1 = nums1
        self.nums2 = nums2
        self.freq = Counter(nums2)

    def add(self, index: int, val: int) -> None:
        self.freq[self.nums2[index]] -= 1  # Remove old one
        self.nums2[index] += val
        self.freq[self.nums2[index]] += 1  # Count new one

    def count(self, tot: int) -> int:
        ans = 0
        for a in self.nums1:  
            ans += self.freq[tot - a]  # a + b = tot -> b = tot - a
        return ans
```
