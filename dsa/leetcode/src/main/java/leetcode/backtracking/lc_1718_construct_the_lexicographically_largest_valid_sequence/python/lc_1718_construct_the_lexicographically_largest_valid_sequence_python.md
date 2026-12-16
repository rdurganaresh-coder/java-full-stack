[← Back to Backtracking](../../README.md)

# 🧩 #1718 — Construct the Lexicographically Largest Valid Sequence (Python)

## 📖 Problem Statement

Given an integer `n`, find a sequence with elements in the range `[1, n]` that satisfies all of the following:

  * The integer `1` occurs once in the sequence.
  * Each integer between `2` and `n` occurs twice in the sequence.
  * For every integer `i` between `2` and `n`, the **distance** between the two occurrences of `i` is exactly `i`.



The **distance** between two numbers on the sequence, `a[i]` and `a[j]`, is the absolute difference of their indices, `|j - i|`.

Return _the**lexicographically largest** sequence_ _. It is guaranteed that under the given constraints, there is always a solution._

A sequence `a` is lexicographically larger than a sequence `b` (of the same length) if in the first position where `a` and `b` differ, sequence `a` has a number greater than the corresponding number in `b`. For example, `[0,1,9,0]` is lexicographically larger than `[0,1,5,6]` because the first position they differ is at the third number, and `9` is greater than `5`.

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** [3,1,2,3,2]
    **Explanation:** [2,3,2,1,3] is also a valid sequence, but [3,1,2,3,2] is the lexicographically largest valid sequence.
    

**Example 2:**
    
    
    **Input:** n = 5
    **Output:** [5,3,1,4,3,5,2,4,2]
    

**Constraints:**

  * `1 <= n <= 20`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1_test.py`](../../../../../../test/python/backtracking/lc_1718_construct_the_lexicographically_largest_valid_sequence/Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1_test.py) · [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2_test.py`](../../../../../../test/python/backtracking/lc_1718_construct_the_lexicographically_largest_valid_sequence/Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2_test.py) · [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3_test.py`](../../../../../../test/python/backtracking/lc_1718_construct_the_lexicographically_largest_valid_sequence/Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1.py`](./Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1.py)

```python
class Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach1:
    def constructDistancedSequence(self, target_number: int) -> List[int]:
        # Initialize the result sequence with size 2*n - 1 filled with 0s
        result_sequence = [0] * (target_number * 2 - 1)

        # Keep track of which numbers are already placed in the sequence
        is_number_used = [False] * (target_number + 1)

        # Start recursive backtracking to construct the sequence
        self.find_lexicographically_largest_sequence(
            0, result_sequence, is_number_used, target_number
        )

        return result_sequence

    # Recursive function to generate the desired sequence
    def find_lexicographically_largest_sequence(
        self, current_index, result_sequence, is_number_used, target_number
    ):
        # If we have filled all positions, return true indicating success
        if current_index == len(result_sequence):
            return True

        # If the current position is already filled, move to the next index
        if result_sequence[current_index] != 0:
            return self.find_lexicographically_largest_sequence(
                current_index + 1,
                result_sequence,
                is_number_used,
                target_number,
            )

        # Attempt to place numbers from targetNumber to 1 for a
        # lexicographically largest result
        for number_to_place in range(target_number, 0, -1):
            if is_number_used[number_to_place]:
                continue

            is_number_used[number_to_place] = True
            result_sequence[current_index] = number_to_place

            # If placing number 1, move to the next index directly
            if number_to_place == 1:
                if self.find_lexicographically_largest_sequence(
                    current_index + 1,
                    result_sequence,
                    is_number_used,
                    target_number,
                ):
                    return True
            # Place larger numbers at two positions if valid
            elif (
                current_index + number_to_place < len(result_sequence)
                and result_sequence[current_index + number_to_place] == 0
            ):
                result_sequence[current_index + number_to_place] = (
                    number_to_place
                )

                if self.find_lexicographically_largest_sequence(
                    current_index + 1,
                    result_sequence,
                    is_number_used,
                    target_number,
                ):
                    return True

                # Undo the placement for backtracking
                result_sequence[current_index + number_to_place] = 0

            # Undo current placement and mark the number as unused
            result_sequence[current_index] = 0
            is_number_used[number_to_place] = False

        return False
```

### 🐍 Python 2: Beats 100% | 🔥Lexicographically Largest Sequence with Backtracking 💡 | Explanation & Code — [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2.py`](./Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2.py)

#### 📝 Explanation

**Youtube**

---

**🚀 **Lexicographically Largest Sequence with Backtracking 💡 | Explanation & Code**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

Given an integer `n`, construct a sequence of size `2 * n - 1` that satisfies the following:
1️⃣ The number `1` occurs exactly once.
2️⃣ Each number from `2` to `n` occurs twice.
3️⃣ The two occurrences of a number `i` must be placed exactly `i` indices apart.

Our goal is to generate the lexicographically largest valid sequence.

---

**Example**

**Input**

**Output**

**Explanation**

Two possible valid sequences are `[3,1,2,3,2]` and `[2,3,2,1,3]`. Since `3` appears earlier in `[3,1,2,3,2]`, it is lexicographically larger.

---

**📝 Approach**

We will use **Backtracking** to try all valid placements for each number from `n` to `1`.

1️⃣ **Backtracking:** Recursively attempt to place numbers and backtrack if invalid.
2️⃣ **Used Array:** Track placed numbers to avoid duplication.
3️⃣ **Lexicographical Priority:** Place larger numbers first for the largest sequence.

---

**🚀 Code Implementations**

**🟡 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python Solution**

---

**🔵 JavaScript Solution**

---

**⚡ Complexity**

- **Time Complexity:** `O(n!)` due to backtracking.
- **Space Complexity:** `O(n)` for the result and `used` arrays.

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/construct-the-lexicographically-largest-valid-sequence/solutions/6427658/)_

```python
class Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2:
    def constructDistancedSequence(self, n: int) -> List[int]:
        result = [0] * (2 * n - 1)
        used = [False] * (n + 1)
        self.backtrack(result, used, n, 0)
        return result

    def backtrack(self, result: List[int], used: List[bool], n: int, index: int) -> bool:
        while index < len(result) and result[index] != 0:
            index += 1
        if index == len(result):
            return True

        for i in range(n, 0, -1):
            if used[i]:
                continue

            if i == 1:
                result[index] = 1
                used[1] = True
                if self.backtrack(result, used, n, index + 1):
                    return True
                result[index] = 0
                used[1] = False
            elif index + i < len(result) and result[index + i] == 0:
                result[index] = i
                result[index + i] = i
                used[i] = True
                if self.backtrack(result, used, n, index + 1):
                    return True
                result[index] = 0
                result[index + i] = 0
                used[i] = False

        return False
```

### 🐍 Python 3: Backtracking+bitset||C++ beats 100% Py3 — [`Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3.py`](./Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use recursive function to backtack with bitset to mark as visited
C++ `std::bitset` is a good substitution for bitmask.
Python solution uses bitmask
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare `int n, az;
    bitset<21> viz = 0;
    vector<int> ans;` as member variables where `az=2*n-1` be the total number of positions & `viz[i]==1` denotes the number `i` is used.
2. define recursive `bool dfs(int pos)` to find if it is possible to place a number at `pos`.
3. the base case is `if (pos==az) return viz.count()==n;`  whether all numbers used
4. when `ans[pos]!= 0` to return `dfs(pos+1)` which has been placed & skips this `pos` & goes to next position `pos+1`
5. Otherwise proceed the loop

6. when the loop is through return false
7. in the function `vector<int> constructDistancedSequence(int n)` let `this->n=n;
        az=2*n-1;
        ans.assign(az, 0);`
8. Proceed `dfs(0)` return `ans`
9. Python code is made by using bitmask
10. C++ using bitmask is added.

**Python code**

**Backtracking on other problems**

Let's consider some very classical problems
[37. Sudoku Solver](https://leetcode.com/problems/sudoku-solver/solutions/3622243/beats-9927cc-solves-via-backtracking-bool-arrays-in-3-ms/)
[78. Subsets](https://leetcode.com/problems/subsets/solutions/5186389/bit-mask-backtracking-0ms-beats-100/)
[Please turn on English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/construct-the-lexicographically-largest-valid-sequence/solutions/6427413/)_

```python
class Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach3:
    def constructDistancedSequence(self, n: int) -> List[int]:
        az=n*2-1
        ans=[0]*az
        def dfs(pos, viz=0):
            if pos==az:
                return viz.bit_count()==n
            if ans[pos]!=0:
                return dfs(pos+1, viz)
            for j in range(n, 0, -1):
                if (viz>>j)&1==1: 
                    continue
                next_pos=pos+j if j>1 else pos

                if next_pos>=az or ans[next_pos]!=0:
                    continue
                ans[pos]=ans[next_pos]=j
                viz|=(1<<j)

                if dfs(pos+1, viz):
                    return True
                ans[pos]=ans[next_pos]=0
                viz&=(~(1<<j))
            return False

        dfs(0)
        return ans
```
