[← Back to Binary Search](../../README.md)

# 🧩 #3398 — Smallest Substring With Identical Characters I (Python)

## 📖 Problem Statement

You are given a binary string `s` of length `n` and an integer `numOps`.

You are allowed to perform the following operation on `s` **at most** `numOps` times:

  * Select any index `i` (where `0 <= i < n`) and **flip** `s[i]`. If `s[i] == '1'`, change `s[i]` to `'0'` and vice versa.



You need to **minimize** the length of the **longest** substring of `s` such that all the characters in the substring are **identical**.

Return the **minimum** length after the operations.

**Example 1:**

**Input:** s = "000001", numOps = 1

**Output:** 2

**Explanation:**

By changing `s[2]` to `'1'`, `s` becomes `"001001"`. The longest substrings with identical characters are `s[0..1]` and `s[3..4]`.

**Example 2:**

**Input:** s = "0000", numOps = 2

**Output:** 1

**Explanation:**

By changing `s[0]` and `s[2]` to `'1'`, `s` becomes `"1010"`.

**Example 3:**

**Input:** s = "0101", numOps = 0

**Output:** 1

**Constraints:**

  * `1 <= n == s.length <= 1000`
  * `s` consists only of `'0'` and `'1'`.
  * `0 <= numOps <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3398_smallest_substring_with_identical_characters_i/Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1_test.py) · [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3398_smallest_substring_with_identical_characters_i/Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2_test.py) · [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3398_smallest_substring_with_identical_characters_i/Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3_test.py)

### 🐍 Python 1: Why GroupSize / (mid + 1) Formula | Why Binary-search | Why special case for mid=1 | EXPLAINED — [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1.py`](./Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1.py)

#### 📝 Explanation

**Why Binary Search**

- For finding min/max , see if we are able to eliminate either left/lower or right/higher portion of possibilities based on current value. In this problem, the current value is **current longest identical sub-array length**.

- Let's take sample binary array and compute the relation between the **longest-identical length** and **operations** through table
  Sample Binary Array : 0 0 0 0 0 0 0 0 0 0 0 0 0 (13 0s)

<table>
  <thead>
    <tr>
      <th>Longest Identical Length</th>
      <th>Operations</th>
      <th>End Result</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>13</td>
      <td>0</td>
      <td> 0 0 0 0 0 0 0 0 0 0 0 0 0 </td>
    </tr>
    <tr>
      <td>12</td>
      <td>1</td>
<td> 0 0 0 0 0 0 0 0 0 0 0 0 <ins>1</ins> </td>
    </tr>
    <tr>
      <td>5</td>
      <td>2</td>
<td> 0 0 0 0 0 <ins>1</ins> 0 0 0 0 0 <ins>1</ins> 0 </td>
    </tr>
    <tr>
      <td>4</td>
      <td>2</td>
<td> 0 0 0 0 <ins>1</ins> 0 0 0 0 <ins>1</ins> 0 0 0 </td>
    </tr>
    <tr>
      <td>3</td>
      <td>3</td>
<td> 0 0 0 <ins>1</ins> 0 0 0 <ins>1</ins> 0 0 0 <ins>1</ins> 0 </td>
    </tr>
    <tr>
      <td>2</td>
      <td>4</td>
<td> 0 0 <ins>1</ins> 0 0 <ins>1</ins> 0 0 <ins>1</ins> 0 0 <ins>1</ins> 0 </td>
    </tr>
    <tr>
      <td>1</td>
      <td>6</td>
<td> 0 <ins>1</ins> 0 <ins>1</ins> 0 <ins>1</ins> 0 <ins>1</ins> 0 <ins>1</ins> 0 <ins>1</ins> 0 </td>
    </tr>
  </tbody>
</table>

- We can clearly observe **More the longest-identical length, less the operations**

- Let's say given **numOps = 2** for above example **13 consecutive 0s**:

  - If **current longest identical sub-array** is **3** then the operations count is 3 which **exceeds numOps**. This means operations count for lengths `2` and `1` will also exceed numOps (as verified from the table).

  - If **current longest identical sub-array** is **5** then the operations count is 2 which is **within numOps**. This means operations count for lengths from 6 to 12 will also within numOps (as verified from table). Store 5 in a temporary variable and reduce the problem scope to lengths 4-1.

  - This process shows how we can eliminate either the left or right portion of lengths based on any current value, indicating the use of **Binary Search**.

- To calculate the operations count for a given longest-identical-sub-array length, split the binary array into groups.
  **Example:**
  **Input:** `0 0 0 0 0 1 1 1 0 0 0 0`
  **Groups:** `[5, 3, 4]`

- For each group, apply the derived formula (explained in the **Why "group_size // (length + 1)" formula** section) to compute the operation count.

- The total operation count is the sum:
  $$Σ OP(G1) + OP(G2) + OP(G3) ... OP(GN)$$
  **For Groups:** `[5, 3, 4]`, **Total operations:** `Σ OP(5) + OP(3) + OP(4)`

- ### Example Calculation
    For a given longest identical length of `2`, **Groups:** [5, 3, 4]
    **Answer:**
    $$OP(5) = int(5 / 3) = 1 , OP(3) = int(3 / 3) = 1, OP(4) = int(4 / 3) = 1$$
    **Total operations:** `1 + 1 + 1 = 3`

**Why group_size // (length + 1) Formula**

- Let's say we are finding the number of operations to make the longest identical length `3` for `17` consecutive `0s`.

- **Length** = 3, **Group Size** = 17.

- Initial Array: `0 0 0 0 | 0 0 0 0 | 0 0 0 0 | 0 0 0 0 | 0`
  Here, we can see there are a maximum of **4 identical sub-arrays** that exceed the length `3`.
Note: To determine the maximum number of identical sub-arrays exceeding the given length, we consider the invalid identical sub-array length as `length + 1` (in this case, 3 + 1 = 4).

- We need to place flipped bit `1s` in each invalid sub-array. **Note: We shouldn't place flipped bit at extremes of invalid sub-array to avoid disturbing neighbor groups**
( For explanation, see **Edge cases of group_size // (length + 1) formula** )

- After flipping, the array becomes: 0 <ins>1</ins> 0 0 | 0 <ins>1</ins> 0 0 | 0 <ins>1</ins> 0 0 | 0 <ins>1</ins> 0 0 | 0.
  Now, the longest identical sub-array length is `3`.

- So, the **number of operations** required is the maximum number of invalid identical sub-arrays.

- Each invalid identical sub-array length is `length + 1` so total-invalid-sub-arrays is `group_size / (length + 1)` and remainder portion is not invalid one so we need to wrap with math.floor to this formula

- Formula: `floor(group_size / (length + 1))`

**Edge cases of above formula (length = 1)**

- As I mentioned earlier, We shouldn't place flipped bit at extremes of invalid sub-array to not disturb neighbor groups.

- Let's take an example 12 0s and 4 1s with length = 3

- Result after splitting the example into maximum no. of invalid identical-sub-arrays that exceeds length = 3 is
   0 0 0 0 | 0 0 0 0 | 0 0 0 0 | 1 1 1 1

- If we try to flip group of 0's with 1s at **extremes** for each invalid sub-array then result will be 0 0 0 <ins>1</ins> | 0 0 0 <ins>1</ins> | 0 0 0 <ins>1</ins> | 1 1 1 1 , we can clearly see the **last flipped 1 disturbed the next group of 1s** and made next group problem stmt from **four 1s** to **five 1s** which might lead to increase in operations unnecessarily.

- If we try to flip group of 0's with 1s at **non-extremes** for each invalid sub-array then result will be 0 <ins>1</ins> 0 0 | 0 <ins>1</ins> 0 0 | 0 <ins>1</ins> 0 0 | 1 1 1 1

- We can clearly see we resolved the issue for group of 0s by flipping with 1s at **3 places** whereas next group of 1s size is still same. Now we can easily flip one of the bit to **0** in **next group of 1s**

- Now result will be 0 <ins>1</ins> 0 0 | 0 <ins>1</ins> 0 0 | 0 <ins>1</ins> 0 0 | 1 <ins>0</ins> 1 1

- I guess by now , u probably got the idea why calculation for length `1` is different.

- For current length 1, the result after splitting into invalid identical subarrays (exceeding length 1) for the example (12 zeros and 4 ones) is
  0 0 | 0 0 | 0 0 | 0 0 | 0 0 | 0 0 | 1 1 | 1 1 .

- We can clearly notice that there is no way to flip bit at non-extremes as every bit is extreme to one of the invalid-sub-array. So when current-length is 1 then I am simply doing below calculation.

  - ops_for_odd_position_1s = **operations to make 1s at odd indices and 0s at even indices.**
  - ops_for_even_position_1s = **operations to make 1s at even indices and 0s at odd indices.**
  - `result = min(ops_for_odd_position_1s,ops_for_even_position_1s)`

  - Code snippet

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-i/solutions/6173944/)_

```python
class Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach1:
    def minLength(self, s: str, numOps: int) -> int:
        binary_arr = []
        for char in s:
            binary_arr.append(int(char))
        group_arr = []
        for binary_num, itr in groupby(binary_arr):
            group_size = len(list(itr))
            group_arr.append(group_size)

        def operationsCount(length):
            if length == 1:
                ops_for_odd_position_1s = sum([int(val == ind % 2) for ind, val in enumerate(binary_arr)])
                ops_for_even_position_1s = sum([int(val != ind % 2) for ind, val in enumerate(binary_arr)])
                return min(ops_for_odd_position_1s, ops_for_even_position_1s)
            return sum([ group_size // (length + 1) for group_size in group_arr])

        l = 1
        r = len(s)
        res = -1
        while l <= r:
            mid = (l + r) // 2
            if operationsCount(mid) > numOps:
                l = mid + 1
            else:
                r = mid - 1
                res = mid
        return res
```

### 🐍 Python 2: Python3 || 9 lines, binary search  || T/S: 72% / 91% — [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2.py`](./Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2.py)

#### 📝 Explanation

Here's the plan:

1. We construct `valid`, a boolean function that accepts an integer representing a *substring length* and returns whether if there are sufficient operations available to accomplish the task for that length.

2. In `valid`, we allow for the case in which the *substring length* is one.
3. We determine the length of each *substring* in `s`.
4. We employ `valid` to execute a binary search and find the answer

[https://leetcode.com/problems/smallest-substring-with-identical-characters-i/submissions/1486647825/](https://leetcode.com/problems/smallest-substring-with-identical-characters-i/submissions/1486647825/)

I could be wrong, but I think that time complexity is **O*(*N*log*N*) and space complexity is *O*(*N*), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-i/solutions/6179238/)_

```python
class Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach2:
    def minLength(self, s: str, numOps: int) -> int:

        def valid(len_str: int)-> bool:
            if len_str == 1:
                sm = sum(map(lambda x: sum(x) % 2, enumerate(s)))
                return min(sm, n - sm) <= numOps

            return sum(g//(len_str + 1) for g in grp_len) <= numOps    


        n = len(s)
        s = list(map(int,s))

        grp_len = [len(list(grp)) for _, grp in groupby(s)]
        return bisect_left(range(1, n + 1), True, key = valid) + 1
```

### 🐍 Python 3: [Python] Simple binary search with explanation, check k = 1 — [`Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3.py`](./Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3.py)

#### 📝 Explanation

**Intuition**

Notice that we can group the input string like: '110111' -> [2, 1, 3], then do flip to reduce the length by converting the group into several small subgroups. E.g. '11111' -> '11011' can be represented by [5] -> [2, 1, 2]
**Approach**

The above approach does not work for any size 2 groups. Since we might increase the size of an adjacent group. E.g [1,2,1] -> [1,1,1,1] is not an valid flip ('1001' -> '1101'/'1011')
Therefore we need to manually check for k=1, and do binary search for k >= 2 cases

**Complexity**

- Time complexity: O(NlogN)
- Space complexity:O(N)

_Explanation source: [original post](https://leetcode.com/problems/smallest-substring-with-identical-characters-i/solutions/6172782/)_

```python
class Solution3398_SmallestSubstringWithIdenticalCharactersI_Approach3:
    def minLength(self, s: str, numOps: int) -> int:
        N = len(s)
        groups = [len(list(group)) for _, group in itertools.groupby(s)]
        heap = [-l for l in groups]

        pos = [str(i%2) for i in range(N)]
        neg = [str((i+1)%2) for i in range(N)]
        for cmp in [pos, neg]:
            if sum([a == b for a, b in zip(cmp, list(s))]) <= numOps:
                return 1

        def valid(k):
            return sum([a//(k+1) for a in groups]) <= numOps

        left, right = 0, N
        while left < right:
            mid = left + (right - left) // 2
            if valid(mid):
                right = mid
            else:
                left = mid + 1
        return max(2, left)
```
