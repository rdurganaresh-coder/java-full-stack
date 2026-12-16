[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3445 — Maximum Difference Between Even and Odd Frequency II (Python)

## 📖 Problem Statement

You are given a string `s` and an integer `k`. Your task is to find the **maximum** difference between the frequency of **two** characters, `freq[a] - freq[b]`, in a substring `subs` of `s`, such that:

  * `subs` has a size of **at least** `k`.
  * Character `a` has an _odd frequency_ in `subs`.
  * Character `b` has a **non-zero** _even frequency_ in `subs`.



Return the **maximum** difference.

**Note** that `subs` can contain more than 2 **distinct** characters.

**Example 1:**

**Input:** s = "12233", k = 4

**Output:** -1

**Explanation:**

For the substring `"12233"`, the frequency of `'1'` is 1 and the frequency of `'3'` is 2. The difference is `1 - 2 = -1`.

**Example 2:**

**Input:** s = "1122211", k = 3

**Output:** 1

**Explanation:**

For the substring `"11222"`, the frequency of `'2'` is 3 and the frequency of `'1'` is 2. The difference is `3 - 2 = 1`.

**Example 3:**

**Input:** s = "110", k = 3

**Output:** -1

**Constraints:**

  * `3 <= s.length <= 3 * 10^4`
  * `s` consists only of digits `'0'` to `'4'`.
  * The input is generated that at least one substring has a character with an even frequency and a character with an odd frequency.
  * `1 <= k <= s.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3445_maximum_difference_between_even_and_odd_frequency_ii/Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1_test.py) · [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3445_maximum_difference_between_even_and_odd_frequency_ii/Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2_test.py) · [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3445_maximum_difference_between_even_and_odd_frequency_ii/Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1.py`](./Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1.py)

```python
class Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1:
    def maxDifference(self, s: str, k: int) -> int:
        def getStatus(cnt_a: int, cnt_b: int) -> int:
            return ((cnt_a & 1) << 1) | (cnt_b & 1)

        n = len(s)
        ans = float("-inf")
        for a in ["0", "1", "2", "3", "4"]:
            for b in ["0", "1", "2", "3", "4"]:
                if a == b:
                    continue

                best = [float("inf")] * 4
                cnt_a = cnt_b = 0
                prev_a = prev_b = 0
                left = -1
                for right in range(n):
                    cnt_a += s[right] == a
                    cnt_b += s[right] == b
                    while right - left >= k and cnt_b - prev_b >= 2:
                        left_status = getStatus(prev_a, prev_b)
                        best[left_status] = min(
                            best[left_status], prev_a - prev_b
                        )
                        left += 1
                        prev_a += s[left] == a
                        prev_b += s[left] == b

                    right_status = getStatus(cnt_a, cnt_b)
                    if best[right_status ^ 0b10] != float("inf"):
                        ans = max(
                            ans, cnt_a - cnt_b - best[right_status ^ 0b10]
                        )

        return ans
```

### 🐍 Python 2: [C++/Python] Prefix Sum + Math (Explanation) — [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2.py`](./Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2.py)

#### 📝 Explanation

---
**Intuition**

- Intuitively, when dealing with frequencies and subarrays, you might sense that prefix sums could be useful in this scenario.
**Explanation**

Some setups are required, which are prefix sums denoted by `pre` and closest next denoted by `closest_right`.
$pre[x][i]$ is the count of indices $j \le i$ s.t $A_j=x$.
$closest\_right[x][i]$ is the minimum $j \geq i$ s.t $A_j=x$.

- Fix the "odd-frequencied" number and the "even-frequencied" number, there are 20 pairs.
- For two indices $i$ and $j$, it is only possible if $j \ge i + k - 1$. Then, the answer is $CountOdd(i, j) - CountEven(i, j)$ where:
  - $CountOdd(i, j)$ is odd and $CountEven(i, j)$ is even
  - $CountOdd(i, j) = pre[odd][j] - pre[odd][i - 1]$
  - $CountEven(i, j) = pre[even][j] - pre[even][i - 1]$
- $$
ans = (pre[odd][j] - pre[odd][i - 1]) - (pre[even][j] - pre[even][i - 1]) \newline
            ans = pre[odd][j] - pre[odd][i - 1] - pre[even][j] + pre[even][i - 1] \newline
            ans = (pre[odd][j] - pre[even][j]) - pre[odd][i - 1] + pre[even][i - 1] \newline
$$
- If you fix $i$, then you can find optimal $j$ by finding the maximum $(pre[odd][j] - pre[even][j])$.
- We store $(pre[odd][j] - pre[even][j])$ in a vector, then compute the suffix max. This way, we can get the max for $[j, j + 1, j + 2, ..., n]$ in $O(1)$
- Now we need to make sure:
A. $$(pre[odd][j] - pre[odd][i - 1])$$ is odd$$ \newline
(pre[odd][j] - pre[odd][i - 1]) = 1 \mod 2 \newline
pre[odd][j] = pre[odd][i - 1] + 1 \mod 2 \newline
good\_parity = pre[odd][i - 1] + 1 \mod 2 \newline$$
B. $$(pre[even][j] - pre[even][i - 1])$$ is even$$ \newline
(pre[even][j] - pre[even][i - 1]) = 0 \mod 2 \newline
pre[even][j] = pre[even][i - 1] \mod 2 \newline
good\_parity = pre[even][i - 1] \mod 2$$
- So now, we divide the suffix max based on 2 keys: $pre[odd][j]$ and $pre[even][j]$. Call the keys `odd_parity` and `even_parity`.
- For an index $i$: (from math above)
    - $good\_odd\_parity = pre[odd][i - 1] + 1 \mod 2$
    - $good\_even\_parity = pre[even][i - 1] \mod 2$
- There is also a case where $cnt\_even = 0$ or $cnt\_odd = 0$. To resolve this, we don't query $suf[i + k - 1]$ but also make sure that there is at least one `odd` and one `even`. So we query `suf[max(i + k - 1, closest_right[odd][i], closest_right[even][i])]`
---
**Original comment block when solving**

---
**Complexity**

- Time complexity: $O(2*5n+20*(4n+n+4n+n)) = O(210n)=O(n)$
  $210n$ seems like a lot, but $n$ is only up to $30.000$ which means $210n$ is up to $6.300.000$ which is quite low considering modern judging systems usually do around $1e8$ operations per second, so a MAX_CONSTRAINT test would only take $0.063s$ (ignoring other constants).
- Space complexity: $O(2*5*n+4*n)=O(14n)=O(n)$
---
**The original Python3 code took 6 seconds, so I asked GPT to optimize it with numpy and it was brought down to 1300ms.**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-ii/solutions/6360587/)_

```python
import numpy as np

class Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2:
    def maxDifference(self, s: str, k: int) -> int:
        n = len(s)
        arr = np.frombuffer(s.encode('ascii'), dtype=np.uint8) - ord('0')
        pre = np.empty((5, n), dtype=np.int64)
        for x in range(5):
            is_x = (arr == x).astype(np.int64)
            pre[x] = np.cumsum(is_x)
        closest_right = np.full((5, n), n, dtype=np.int64)
        for x in range(5):
            indices = np.flatnonzero(arr == x)
            if indices.size:
                pos = np.searchsorted(indices, np.arange(n))
                valid = pos < indices.size
                closest_right[x, valid] = indices[pos[valid]]

        best = -10**9
        for odd in range(5):
            for even in range(5):
                if odd == even:
                    continue
                odd_pre = pre[odd]
                even_pre = pre[even]

                odd_parity = (odd_pre % 2).astype(np.int64)
                even_parity = (even_pre % 2).astype(np.int64)

                suf = np.full((2, 2, n), -10**9, dtype=np.int64)

                valid_mask = (odd_pre > 0) & (even_pre > 0)
                diff = odd_pre - even_pre
                idx = np.where(valid_mask)[0]

                suf[odd_parity[idx], even_parity[idx], idx] = diff[idx]


                for p in (0, 1):
                    for q in (0, 1):
                        suf[p, q] = np.maximum.accumulate(suf[p, q][::-1])[::-1]

                m = n - k + 1
                start_idx = np.arange(m, dtype=np.int64)

                odd_below = np.where(start_idx == 0, 0, odd_pre[start_idx - 1])
                even_below = np.where(start_idx == 0, 0, even_pre[start_idx - 1])

                good_odd_parity = (odd_below + 1) % 2
                good_even_parity = even_below % 2

                q1 = start_idx + k - 1
                q2 = closest_right[odd, start_idx]
                q3 = closest_right[even, start_idx]
                query = np.maximum.reduce([q1, q2, q3])

                valid_q = query < n
                candidate = -10**9 * np.ones(m, dtype=np.int64)

                for p in (0, 1):
                    for q in (0, 1):
                        mask = (good_odd_parity == p) & (good_even_parity == q) & valid_q
                        if np.any(mask):
                            candidate[mask] = np.maximum(candidate[mask],
                                                         suf[p, q][query[mask]] - odd_below[mask] + even_below[mask])
                best = max(best, candidate.max())
        return int(best)
```

### 🐍 Python 3: [Python3] sliding window  — [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3.py`](./Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3.py)

#### 📝 Explanation

**Intuition**

The trick to solve this problem efficiently is to 1) calculate occurrence of a given pair of characters, 2) track occurrence parities and difference, 3) retrieve proper parity pair to calculate maximum difference.

**Approach**

First, let's simplify the question by only considering a given pair of characters e.g. `0` and `1`. In this case, let's find out the maximum difference when `0` has odd frequency and `1` has even frequency.

We can find the above via sliding window. When looping through `s`, we keep record of the parity of `0` and `1` occurrences. For example, when going through `00011222`, the pairty looks like `(1, 0), (0, 0), (1, 0), (1, 1), (1, 0), (1, 0), (1, 0), (1, 0)`. In the meantime, we keep trace of the difference of their occurrence.

At a given parity e.g. `(1, 0)`, we need 1) the current occurrence difference and 2) the historical lowest occurrence for parity `(0, 0)` since we need `0` to occur odd times and `1` to occur even times.

The above is the center of the algorithm, while the rest is just implementation details.

**Complexity**

- Time complexity: `O(N)`
- Space complexity: `O(N)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-ii/solutions/6359973/)_

```python
class Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3:
    def maxDifference(self, s: str, k: int) -> int:
        ans = -inf
        for a in "01234": 
            for b in "01234": 
                if a != b: 
                    seen = defaultdict(lambda : inf)
                    pa = [0]
                    pb = [0]
                    ii = 0 
                    for i, ch in enumerate(s): 
                        pa.append(pa[-1])
                        pb.append(pb[-1])
                        if ch == a: pa[-1] += 1
                        elif ch == b: pb[-1] += 1
                        while ii <= i-k+1 and pa[ii] < pa[-1] and pb[ii] < pb[-1]: 
                            key = (pa[ii] % 2, pb[ii] % 2) 
                            diff = pa[ii] - pb[ii]
                            seen[key] = min(seen[key], diff)
                            ii += 1
                        key = (1 - pa[-1] % 2, pb[-1] % 2) 
                        diff = pa[-1] - pb[-1]
                        ans = max(ans, diff - seen[key])
        return ans
```
