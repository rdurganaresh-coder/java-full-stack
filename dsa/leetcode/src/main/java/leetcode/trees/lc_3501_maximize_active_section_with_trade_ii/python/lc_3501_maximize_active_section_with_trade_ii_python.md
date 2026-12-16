[← Back to Trees & Tries](../../README.md)

# 🧩 #3501 — Maximize Active Section with Trade II (Python)

## 📖 Problem Statement

You are given a binary string `s` of length `n`, where:

  * `'1'` represents an **active** section.
  * `'0'` represents an **inactive** section.



You can perform **at most one trade** to maximize the number of active sections in `s`. In a trade, you:

  * Convert a contiguous block of `'1'`s that is surrounded by `'0'`s to all `'0'`s.
  * Afterward, convert a contiguous block of `'0'`s that is surrounded by `'1'`s to all `'1'`s.



Additionally, you are given a **2D array** `queries`, where `queries[i] = [l_i, r_i]` represents a substring `s[l_i...r_i]`.

For each query, determine the **maximum** possible number of active sections in `s` after making the optimal trade on the substring `s[l_i...r_i]`.

Return an array `answer`, where `answer[i]` is the result for `queries[i]`.

**Note**

  * For each query, treat `s[l_i...r_i]` as if it is **augmented** with a `'1'` at both ends, forming `t = '1' + s[l_i...r_i] + '1'`. The augmented `'1'`s **do not** contribute to the final count.
  * The queries are independent of each other.



**Example 1:**

**Input:** s = "01", queries = [[0,1]]

**Output:** [1]

**Explanation:**

Because there is no block of `'1'`s surrounded by `'0'`s, no valid trade is possible. The maximum number of active sections is 1.

**Example 2:**

**Input:** s = "0100", queries = [[0,3],[0,2],[1,3],[2,3]]

**Output:** [4,3,1,1]

**Explanation:**

  * Query `[0, 3]` → Substring `"0100"` → Augmented to `"101001"`  
Choose `"0100"`, convert `"0100"` → `"0000"` → `"1111"`.  
The final string without augmentation is `"1111"`. The maximum number of active sections is 4.

  * Query `[0, 2]` → Substring `"010"` → Augmented to `"10101"`  
Choose `"010"`, convert `"010"` → `"000"` → `"111"`.  
The final string without augmentation is `"1110"`. The maximum number of active sections is 3.

  * Query `[1, 3]` → Substring `"100"` → Augmented to `"11001"`  
Because there is no block of `'1'`s surrounded by `'0'`s, no valid trade is possible. The maximum number of active sections is 1.

  * Query `[2, 3]` → Substring `"00"` → Augmented to `"1001"`  
Because there is no block of `'1'`s surrounded by `'0'`s, no valid trade is possible. The maximum number of active sections is 1.




**Example 3:**

**Input:** s = "1000100", queries = [[1,5],[0,6],[0,4]]

**Output:** [6,7,2]

**Explanation:**

  * Query `[1, 5]` → Substring `"00010"` → Augmented to `"1000101"`  
Choose `"00010"`, convert `"00010"` → `"00000"` → `"11111"`.  
The final string without augmentation is `"1111110"`. The maximum number of active sections is 6.

  * Query `[0, 6]` → Substring `"1000100"` → Augmented to `"110001001"`  
Choose `"000100"`, convert `"000100"` → `"000000"` → `"111111"`.  
The final string without augmentation is `"1111111"`. The maximum number of active sections is 7.

  * Query `[0, 4]` → Substring `"10001"` → Augmented to `"1100011"`  
Because there is no block of `'1'`s surrounded by `'0'`s, no valid trade is possible. The maximum number of active sections is 2.




**Example 4:**

**Input:** s = "01010", queries = [[0,3],[1,4],[1,3]]

**Output:** [4,4,2]

**Explanation:**

  * Query `[0, 3]` → Substring `"0101"` → Augmented to `"101011"`  
Choose `"010"`, convert `"010"` → `"000"` → `"111"`.  
The final string without augmentation is `"11110"`. The maximum number of active sections is 4.

  * Query `[1, 4]` → Substring `"1010"` → Augmented to `"110101"`  
Choose `"010"`, convert `"010"` → `"000"` → `"111"`.  
The final string without augmentation is `"01111"`. The maximum number of active sections is 4.

  * Query `[1, 3]` → Substring `"101"` → Augmented to `"11011"`  
Because there is no block of `'1'`s surrounded by `'0'`s, no valid trade is possible. The maximum number of active sections is 2.




**Constraints:**

  * `1 <= n == s.length <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.
  * `queries[i] = [l_i, r_i]`
  * `0 <= l_i <= r_i < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3501_maximize_active_section_with_trade_ii/Solution3501_MaximizeActiveSectionWithTradeIi_Approach1_test.py) · [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3501_maximize_active_section_with_trade_ii/Solution3501_MaximizeActiveSectionWithTradeIi_Approach2_test.py) · [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach3_test.py`](../../../../../../test/python/trees/lc_3501_maximize_active_section_with_trade_ii/Solution3501_MaximizeActiveSectionWithTradeIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach1.py`](./Solution3501_MaximizeActiveSectionWithTradeIi_Approach1.py)

```python
class SegmentTree:
    def __init__(self, arr):
        self.n = len(arr)
        self.arr = arr
        self.seg = [0] * (self.n << 2)

        if self.n:
            self.build(1, 0, self.n - 1)

    def build(self, p: int, l: int, r: int) -> None:
        if l == r:
            self.seg[p] = self.arr[l]
            return

        mid = (l + r) >> 1

        self.build(p << 1, l, mid)
        self.build(p << 1 | 1, mid + 1, r)

        self.seg[p] = max(self.seg[p << 1], self.seg[p << 1 | 1])

    def query(self, L: int, R: int) -> int:
        if L > R:
            return 0

        def _query(p: int, l: int, r: int) -> int:
            if L <= l and r <= R:
                return self.seg[p]

            mid = (l + r) >> 1
            res = 0

            if L <= mid:
                res = max(res, _query(p << 1, l, mid))

            if R > mid:
                res = max(res, _query(p << 1 | 1, mid + 1, r))

            return res

        return _query(1, 0, self.n - 1)


class Solution3501_MaximizeActiveSectionWithTradeIi_Approach1:
    def maxActiveSectionsAfterTrade(
        self, s: str, queries: List[List[int]]
    ) -> List[int]:
        n = len(s)
        cnt1 = s.count("1")

        zeroBlocks = []
        blockLeft = []
        blockRight = []

        i = 0
        while i < n:
            st = i

            while i < n and s[i] == s[st]:
                i += 1

            if s[st] == "0":
                zeroBlocks.append(i - st)
                blockLeft.append(st)
                blockRight.append(i - 1)

        m = len(zeroBlocks)
        if (
            m < 2
        ):  # continuous 0 blocks less than 2 segments, return the answer directly
            return [cnt1] * len(queries)

        tmpSum = [zeroBlocks[i] + zeroBlocks[i + 1] for i in range(m - 1)]
        seg = SegmentTree(tmpSum)
        ans = []

        for l, r in queries:
            i = bisect_left(blockRight, l)
            j = bisect_right(blockLeft, r) - 1

            # at most 1 continuous block of 0s within the substring
            if i > m - 1 or j < 0 or i >= j:
                ans.append(cnt1)
                continue

            firstLen = (
                blockRight[i] - max(blockLeft[i], l) + 1
            )  # actual length of the first consecutive block of 0s in the substring

            lastLen = (
                min(blockRight[j], r) - blockLeft[j] + 1
            )  # actual length of the last consecutive block of 0s in the substring

            # exactly 2 consecutive 0 blocks within the substring
            if i + 1 == j:
                bestGain = firstLen + lastLen
                ans.append(cnt1 + bestGain)
                continue

            val1 = firstLen + zeroBlocks[i + 1]

            val2 = zeroBlocks[j - 1] + lastLen

            val3 = seg.query(i + 1, j - 2)

            bestGain = max(val1, val2, val3)

            ans.append(cnt1 + bestGain)

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach2.py`](./Solution3501_MaximizeActiveSectionWithTradeIi_Approach2.py)

```python
class SparseTable:
    def __init__(self, data: list):
        self.st = [list(data)]
        i, N = 1, len(self.st[0])
        while 2 * i <= N + 1:
            pre = self.st[-1]
            self.st.append(
                [max(pre[j], pre[j + i]) for j in range(N - 2 * i + 1)]
            )
            i <<= 1

    def query(self, begin: int, end: int):
        if begin > end:
            return 0
        lg = (end - begin + 1).bit_length() - 1
        return max(self.st[lg][begin], self.st[lg][end - (1 << lg) + 1])


class Solution3501_MaximizeActiveSectionWithTradeIi_Approach2:
    def maxActiveSectionsAfterTrade(
        self, s: str, queries: List[List[int]]
    ) -> List[int]:
        n = len(s)
        cnt1 = s.count("1")

        zeroBlocks = []
        blockLeft = []
        blockRight = []

        i = 0
        while i < n:
            st = i

            while i < n and s[i] == s[st]:
                i += 1

            if s[st] == "0":
                zeroBlocks.append(i - st)
                blockLeft.append(st)
                blockRight.append(i - 1)

        m = len(zeroBlocks)
        if (
            m < 2
        ):  # continuous 0 blocks less than 2 segments, return the answer directly
            return [cnt1] * len(queries)

        tmpSum = [zeroBlocks[i] + zeroBlocks[i + 1] for i in range(m - 1)]
        st = SparseTable(tmpSum)
        ans = []

        for l, r in queries:
            i = bisect_left(blockRight, l)
            j = bisect_right(blockLeft, r) - 1

            # at most 1 continuous block of 0s within the substring
            if i > m - 1 or j < 0 or i >= j:
                ans.append(cnt1)
                continue

            firstLen = (
                blockRight[i] - max(blockLeft[i], l) + 1
            )  # actual length of the first consecutive block of 0s in the substring

            lastLen = (
                min(blockRight[j], r) - blockLeft[j] + 1
            )  # actual length of the last consecutive block of 0s in the substring

            # exactly 2 consecutive 0 blocks within the substring
            if i + 1 == j:
                bestGain = firstLen + lastLen
                ans.append(cnt1 + bestGain)
                continue

            val1 = firstLen + zeroBlocks[i + 1]

            val2 = zeroBlocks[j - 1] + lastLen

            val3 = st.query(i + 1, j - 2)

            bestGain = max(val1, val2, val3)

            ans.append(cnt1 + bestGain)

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach3.py`](./Solution3501_MaximizeActiveSectionWithTradeIi_Approach3.py)

```python
class Solution3501_MaximizeActiveSectionWithTradeIi_Approach3:
    def maxActiveSectionsAfterTrade(
        self, s: str, queries: List[List[int]]
    ) -> List[int]:
        n, m = len(s), len(queries)
        cnt1 = s.count("1")

        left = [
            -1
        ] * n  # left[i]: represents the length of the continuous block ending at position i, which is the same as s[i]
        right = [
            -1
        ] * n  # right[i]: represents the length of the continuous block starting at position i with the same value as s[i]
        for i in range(n):
            left[i] = left[i - 1] + 1 if i > 0 and s[i - 1] == s[i] else 1
        for i in range(n - 1, -1, -1):
            right[i] = right[i + 1] + 1 if i < n - 1 and s[i + 1] == s[i] else 1

        ans = [-1] * m
        block_size = isqrt(n)

        longQueries = []  # query with length greater than block length

        def brute_force(l, r) -> int:
            i = l
            best = 0
            prev = -inf

            while i <= r:
                start = i

                while i <= r and s[i] == s[start]:
                    i += 1

                if s[start] == "0":
                    cur = i - start
                    best = prev + cur if prev + cur > best else best
                    prev = cur
            return best

        for i, (l, r) in enumerate(queries):
            if r - l + 1 > block_size:
                longQueries.append((l // block_size, l, r, i))
            else:
                ans[i] = cnt1 + brute_force(
                    l, r
                )  # queries shorter than block length, brute-force calculation

        # sort by the ID of the block where the left endpoint is located as the first keyword, and by the right endpoint as the second keyword
        longQueries.sort(key=lambda q: (q[0], q[2]))
        subZeroBlocks = deque()

        for i, (bid, l, r, qid) in enumerate(longQueries):
            if (
                i == 0 or bid > longQueries[i - 1][0]
            ):  # traverse to a new block, perform initialization operations
                L = (
                    bid + 1
                ) * block_size - 1  # L is initialized as the right endpoint of the block
                R = (
                    bid + 1
                ) * block_size  # R is initialized as the left endpoint of the next block
                subZeroBlocks.clear()
                bestGain = 0

            while R <= r:
                sz = min(r - R + 1, right[R])
                if s[R] == "0":
                    if subZeroBlocks and s[R - 1] == "0":
                        subZeroBlocks[-1] += sz
                    else:
                        subZeroBlocks.append(sz)
                    if len(subZeroBlocks) >= 2:
                        bestGain = max(
                            subZeroBlocks[-1] + subZeroBlocks[-2], bestGain
                        )
                R += sz

            tmp_bestGain = bestGain  # before moving the left endpoint L, backup the value of bestGain
            tmp_firstValue = (
                subZeroBlocks[0] if subZeroBlocks else None
            )  # value of the first element of subZeroBlocks before moving the left endpoint
            cnt = 0  # the number of digits added from the left during the process of recording the movement of the left endpoint L

            while L >= l:
                sz = min(L - l + 1, left[L])
                if s[L] == "0":
                    if subZeroBlocks and s[L + 1] == "0":
                        subZeroBlocks[0] += sz
                    else:
                        subZeroBlocks.appendleft(sz)
                        cnt += 1
                    if len(subZeroBlocks) >= 2:
                        bestGain = max(
                            subZeroBlocks[0] + subZeroBlocks[1], bestGain
                        )
                L -= sz

            ans[qid] = bestGain + cnt1  # answering inquiries

            # restore left endpoint L
            L = (bid + 1) * block_size - 1

            # restore bestGain
            bestGain = tmp_bestGain

            # restore subZeroBlocks
            for _ in range(cnt):
                subZeroBlocks.popleft()
            if tmp_firstValue:
                subZeroBlocks[0] = tmp_firstValue
        return ans
```
