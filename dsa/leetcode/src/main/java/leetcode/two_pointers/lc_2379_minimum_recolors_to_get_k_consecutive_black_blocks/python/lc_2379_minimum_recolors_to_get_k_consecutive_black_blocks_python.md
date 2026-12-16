[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2379 — Minimum Recolors to Get K Consecutive Black Blocks (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `blocks` of length `n`, where `blocks[i]` is either `'W'` or `'B'`, representing the color of the `i^th` block. The characters `'W'` and `'B'` denote the colors white and black, respectively.

You are also given an integer `k`, which is the desired number of **consecutive** black blocks.

In one operation, you can **recolor** a white block such that it becomes a black block.

Return _the**minimum** number of operations needed such that there is at least **one** occurrence of _`k` _consecutive black blocks._

**Example 1:**
    
    
    **Input:** blocks = "WBBWWBBWBW", k = 7
    **Output:** 3
    **Explanation:**
    One way to achieve 7 consecutive black blocks is to recolor the 0th, 3rd, and 4th blocks
    so that blocks = "BBBBBBBWBW". 
    It can be shown that there is no way to achieve 7 consecutive black blocks in less than 3 operations.
    Therefore, we return 3.
    

**Example 2:**
    
    
    **Input:** blocks = "WBWBBBW", k = 2
    **Output:** 0
    **Explanation:**
    No changes need to be made, since 2 consecutive black blocks already exist.
    Therefore, we return 0.
    

**Constraints:**

  * `n == blocks.length`
  * `1 <= n <= 100`
  * `blocks[i]` is either `'W'` or `'B'`.
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2379_minimum_recolors_to_get_k_consecutive_black_blocks/Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1_test.py) · [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2379_minimum_recolors_to_get_k_consecutive_black_blocks/Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2_test.py) · [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2379_minimum_recolors_to_get_k_consecutive_black_blocks/Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1.py`](./Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1.py)

```python
class Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach1:
    def minimumRecolors(self, blocks: str, k: int) -> int:
        block_queue = deque()
        num_whites = 0

        # Initiate queue with first k values
        for i in range(k):
            current_char = blocks[i]
            if current_char == "W":
                num_whites += 1
            block_queue.append(current_char)

        # Set initial minimum
        num_recolors = num_whites

        for i in range(k, len(blocks)):

            # Remove front element from queue and update current number of white blocks
            if block_queue.popleft() == "W":
                num_whites -= 1

            # Add current element to queue and update current number of white blocks
            current_char = blocks[i]
            if current_char == "W":
                num_whites += 1
            block_queue.append(current_char)

            # Update minimum
            num_recolors = min(num_recolors, num_whites)

        return num_recolors
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2.py`](./Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2.py)

```python
class Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2:
    def minimumRecolors(self, blocks: str, k: int) -> int:
        left = 0
        num_whites = 0
        num_recolors = float("inf")

        # Move right pointer
        for right in range(len(blocks)):

            # Increment num_whites if block at right pointer is white
            if blocks[right] == "W":
                num_whites += 1

            # k consecutive elements are found
            if right - left + 1 == k:

                # Update minimum
                num_recolors = min(num_recolors, num_whites)

                # Decrement num_whites if block at left pointer is white
                if blocks[left] == "W":
                    num_whites -= 1

                # Move left pointer
                left += 1

        return num_recolors
```

### 🐍 Python 3: Sliding window with fixed len||beats 100% — [`Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3.py`](./Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Easy problem for small testcases, a  good exercise for learning sliding window.
Solve it by using sliding window with the fixed length k
C++ , C & Python are made without if.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on English subtitles if necessary]
1. Use `std::count` to count how many 'W' are in the first window as `W`, & initialize `recolor=W`
2. Use a single loop to update `recolor` & `W` as follows

3. Python string has `count` method. Using it can solve the question in the same way
4. There are very few wheels in C language. The counting 'W' for the 1st window is using the loop
5. It is to note that the C function `strlen` takes a linear time not the constant time. So in the main loop, the condition is set to be `blocks[r]!='\0'`
**Real RUN for testcases**

Add some output to the submitted Python for the testcase `"WBBWWBBWBW"
7` one has

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
C++: $O(1)$
**Codes|C++, Python, C 0ms beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/solutions/6510851/)_

```python
class Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach3:
    def minimumRecolors(self, blocks: str, k: int) -> int:
        n=len(blocks)
        recolor=W=blocks[:k].count('W')
        for l in range(n-k):
            W+=(blocks[l+k]=='W')-(blocks[l]=='W')
            recolor=min(recolor, W)
        return recolor
```
