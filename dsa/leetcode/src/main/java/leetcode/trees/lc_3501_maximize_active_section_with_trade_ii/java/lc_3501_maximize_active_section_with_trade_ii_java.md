<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3501 — Maximize Active Section with Trade II

### *Trees & Tries · Array, String, Binary Search, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3501** | 🔴 Hard | Array, String, Binary Search, Segment Tree | [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach1.java`](./Solution3501_MaximizeActiveSectionWithTradeIi_Approach1.java) · [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach2.java`](./Solution3501_MaximizeActiveSectionWithTradeIi_Approach2.java) · [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach3.java`](./Solution3501_MaximizeActiveSectionWithTradeIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-active-section-with-trade-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach1.java`](./Solution3501_MaximizeActiveSectionWithTradeIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Trade allows us to turn two consecutive blocks of zeros into ones.

Let's call 1-block with a zero-block on each side a . A trade picks one valley and gains the total zeros of its two blocks. Everything outside the window is untouched, so

The augmented '1's only mean a zero-block touching the window edge still counts as flanked — they add nothing themselves.

**Key fact: the window only clips the edges**

Number the zero-blocks of  left to right: block  spans . Valley  uses blocks  and , has full value , and spans . Since blocks go rightward, both endpoints of the valley span increase with  — the spans form a staircase

Two consequences:
1. Usable valleys are a contiguous index range . "Left block reaches the window" () turns on at some  and stays on; "right block starts inside" () holds up to some . Two binary searches find them
2. Only valleys  and  can be cut by the window — every valley strictly between them lies fully inside and keeps its full value

For a possibly-cut valley, subtract exactly what pokes out:

Both corrections are 0 for an interior valley, so the same formula also covers ja = jb (one valley cut on both sides)

**Sparse table**

After the two binary searches, what's left of a query is:  over an arbitrary index range .  is built once and never changes — this is static range maximum, the textbook sparse-table situation:  to build, then  per query.
(A segment tree also works but pays  per query; here queries dominate, so the sparse table is the right trade while it won't change global asymptotics.)

**How to build**

 holds the max of the length- block starting at , i.e. max . Level  is  itself; each next level merges two adjacent half-blocks:

In the code it's build up to bottom pairing every block with the block  positions ahead of it

**Query**

Take , which is . Two length- blocks — one starting at , one ending at  — jointly cover the range, because  is more than half its length

The two blocks overlap in the middle — and that's completely fine, because counting an element twice can't change a  (). This overlap trick is exactly what makes the query $$O(1)$$; an operation like , where double counting corrupts the answer, couldn't use it.

**Approach**

**Precompute (once)**

zero-blocks via ; valley values ; a sparse table over  for $$O(1)$$ range max.

**Per query**

Border blocks

Middle full blocks , we will use precomputed sparse table to find maximum over those blocks

Then

and the answer is . If there are fewer than two blocks, or , no trade is possible => .

**Complexity**

- Time complexity:  $$O((n + q)logn)$$
   — number of zero-blocks ()
  precompute: $$O(n + mlogm)$$
  per query: $$logm$$
- Space complexity:  $$O(nlogn)$$ for sparse table

_Explanation source: [original post](https://leetcode.com/problems/maximize-active-section-with-trade-ii/solutions/8411604/)_

```java
import java.util.*;

class SegmentTree {

    private int n;
    private int[] arr;
    private int[] seg;

    private void build(int p, int l, int r) {
        if (l == r) {
            seg[p] = arr[l];
            return;
        }

        int mid = (l + r) >> 1;
        build(p << 1, l, mid);
        build((p << 1) | 1, mid + 1, r);
        seg[p] = Math.max(seg[p << 1], seg[(p << 1) | 1]);
    }

    private int _query(int p, int l, int r, int L, int R) {
        if (L <= l && r <= R) {
            return seg[p];
        }

        int mid = (l + r) >> 1;
        int res = 0;
        if (L <= mid) {
            res = Math.max(res, _query(p << 1, l, mid, L, R));
        }
        if (R > mid) {
            res = Math.max(res, _query((p << 1) | 1, mid + 1, r, L, R));
        }

        return res;
    }

    public SegmentTree(int[] arr) {
        this.arr = arr;
        this.n = arr.length;
        this.seg = new int[n << 2];
        build(1, 0, n - 1);
    }

    public int query(int L, int R) {
        if (L > R) {
            return 0;
        }

        return _query(1, 0, n - 1, L, R);
    }
}

public class Solution3501_MaximizeActiveSectionWithTradeIi_Approach1 {

    public List<Integer> maxActiveSectionsAfterTrade(
        String s,
        int[][] queries
    ) {
        int n = s.length();
        int cnt1 = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') {
                cnt1++;
            }
        }

        List<Integer> zeroBlocks = new ArrayList<>();
        List<Integer> blockLeft = new ArrayList<>();
        List<Integer> blockRight = new ArrayList<>();

        int i = 0;
        while (i < n) {
            int st = i;
            while (i < n && s.charAt(i) == s.charAt(st)) {
                i += 1;
            }
            if (s.charAt(st) == '0') {
                zeroBlocks.add(i - st);
                blockLeft.add(st);
                blockRight.add(i - 1);
            }
        }

        int m = zeroBlocks.size();
        if (m < 2) {
            // continuous 0 blocks less than 2 segments, return the answer directly
            List<Integer> result = new ArrayList<>();
            for (int q = 0; q < queries.length; q++) {
                result.add(cnt1);
            }
            return result;
        }

        int[] tmpSum = new int[m - 1];
        for (int k = 0; k < m - 1; k++) {
            tmpSum[k] = zeroBlocks.get(k) + zeroBlocks.get(k + 1);
        }
        SegmentTree seg = new SegmentTree(tmpSum);
        List<Integer> ans = new ArrayList<>();

        for (int[] q : queries) {
            int l = q[0],
                r = q[1];
            int idx = lowerBound(blockRight, l);
            int jdx = upperBound(blockLeft, r) - 1;

            // at most 1 continuous block of 0s within the substring
            if (idx > m - 1 || jdx < 0 || idx >= jdx) {
                ans.add(cnt1);
                continue;
            }
            int firstLen =
                blockRight.get(idx) - Math.max(blockLeft.get(idx), l) + 1; // actual length of the first consecutive block of 0s in the substring
            int lastLen =
                Math.min(blockRight.get(jdx), r) - blockLeft.get(jdx) + 1; // actual length of the last consecutive block of 0s in the substring
            // exactly 2 consecutive 0 blocks within the substring
            if (idx + 1 == jdx) {
                int bestGain = firstLen + lastLen;
                ans.add(cnt1 + bestGain);
                continue;
            }

            int val1 = firstLen + zeroBlocks.get(idx + 1);
            int val2 = zeroBlocks.get(jdx - 1) + lastLen;
            int val3 = seg.query(idx + 1, jdx - 2);
            int bestGain = Math.max(Math.max(val1, val2), val3);
            ans.add(cnt1 + bestGain);
        }

        return ans;
    }

    private int lowerBound(List<Integer> list, int target) {
        int left = 0,
            right = list.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private int upperBound(List<Integer> list, int target) {
        int left = 0,
            right = list.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach2.java`](./Solution3501_MaximizeActiveSectionWithTradeIi_Approach2.java)

```java
import java.util.*;

class SparseTable {

    private List<List<Integer>> st;

    public SparseTable(List<Integer> data) {
        st = new ArrayList<>();
        st.add(new ArrayList<>(data));
        int i = 1,
            N = st.get(0).size();
        while (2 * i <= N + 1) {
            List<Integer> pre = st.get(st.size() - 1);
            List<Integer> cur = new ArrayList<>();
            for (int j = 0; j < N - 2 * i + 1; j++) {
                cur.add(Math.max(pre.get(j), pre.get(j + i)));
            }
            st.add(cur);
            i <<= 1;
        }
    }

    public int query(int begin, int end) {
        if (begin > end) {
            return 0;
        }
        int len = end - begin + 1;
        int lg = 31 - Integer.numberOfLeadingZeros(len);
        return Math.max(
            st.get(lg).get(begin),
            st.get(lg).get(end - (1 << lg) + 1)
        );
    }
}

public class Solution3501_MaximizeActiveSectionWithTradeIi_Approach2 {

    public List<Integer> maxActiveSectionsAfterTrade(
        String s,
        int[][] queries
    ) {
        int n = s.length();
        int cnt1 = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') cnt1++;
        }

        List<Integer> zeroBlocks = new ArrayList<>();
        List<Integer> blockLeft = new ArrayList<>();
        List<Integer> blockRight = new ArrayList<>();

        int i = 0;
        while (i < n) {
            int st = i;

            while (i < n && s.charAt(i) == s.charAt(st)) {
                i += 1;
            }

            if (s.charAt(st) == '0') {
                zeroBlocks.add(i - st);
                blockLeft.add(st);
                blockRight.add(i - 1);
            }
        }

        int m = zeroBlocks.size();
        if (m < 2) {
            // continuous 0 blocks less than 2 segments, return the answer directly
            List<Integer> result = new ArrayList<>();
            for (int q = 0; q < queries.length; q++) {
                result.add(cnt1);
            }
            return result;
        }

        List<Integer> tmpSum = new ArrayList<>();
        for (int k = 0; k < m - 1; k++) {
            tmpSum.add(zeroBlocks.get(k) + zeroBlocks.get(k + 1));
        }
        SparseTable st = new SparseTable(tmpSum);
        List<Integer> ans = new ArrayList<>();

        for (int[] q : queries) {
            int l = q[0],
                r = q[1];
            int idx = lowerBound(blockRight, l);
            int jdx = upperBound(blockLeft, r) - 1;

            // at most 1 continuous block of 0s within the substring
            if (idx > m - 1 || jdx < 0 || idx >= jdx) {
                ans.add(cnt1);
                continue;
            }

            int firstLen =
                blockRight.get(idx) - Math.max(blockLeft.get(idx), l) + 1; // actual length of the first consecutive block of 0s in the substring
            int lastLen =
                Math.min(blockRight.get(jdx), r) - blockLeft.get(jdx) + 1; // actual length of the last consecutive block of 0s in the substring
            // exactly 2 consecutive 0 blocks within the substring
            if (idx + 1 == jdx) {
                int bestGain = firstLen + lastLen;
                ans.add(cnt1 + bestGain);
                continue;
            }

            int val1 = firstLen + zeroBlocks.get(idx + 1);
            int val2 = zeroBlocks.get(jdx - 1) + lastLen;
            int val3 = st.query(idx + 1, jdx - 2);
            int bestGain = Math.max(Math.max(val1, val2), val3);
            ans.add(cnt1 + bestGain);
        }

        return ans;
    }

    private int lowerBound(List<Integer> list, int target) {
        int left = 0,
            right = list.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private int upperBound(List<Integer> list, int target) {
        int left = 0,
            right = list.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach3.java`](./Solution3501_MaximizeActiveSectionWithTradeIi_Approach3.java)

```java
import java.util.*;

public class Solution3501_MaximizeActiveSectionWithTradeIi_Approach3 {

    public List<Integer> maxActiveSectionsAfterTrade(
        String s,
        int[][] queries
    ) {
        int n = s.length(),
            m = queries.length;
        int cnt1 = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') cnt1++;
        }
        // left[i]: represents the length of the continuous block ending at position i, which is the same as s[i]
        int[] left = new int[n];
        // right[i]: represents the length of the continuous block starting at position i with the same value as s[i]
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] =
                i > 0 && s.charAt(i - 1) == s.charAt(i) ? left[i - 1] + 1 : 1;
        }
        for (int i = n - 1; i >= 0; i--) {
            right[i] =
                i < n - 1 && s.charAt(i + 1) == s.charAt(i)
                    ? right[i + 1] + 1
                    : 1;
        }

        List<Integer> ans = new ArrayList<>(Collections.nCopies(m, -1));
        int block_size = (int) Math.sqrt(n);
        // query with length greater than block length
        List<int[]> longQueries = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int l = queries[i][0],
                r = queries[i][1];
            if (r - l + 1 > block_size) {
                longQueries.add(new int[] { l / block_size, l, r, i });
            } else {
                // queries shorter than block length, brute-force calculation
                ans.set(i, cnt1 + bruteForce(s, l, r));
            }
        }

        // sort by the ID of the block where the left endpoint is located as the first keyword, and by the right endpoint as the second keyword
        longQueries.sort((a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[2], b[2]);
        });

        Deque<Integer> subZeroBlocks = new ArrayDeque<>();
        int L = 0,
            R = 0,
            bestGain = 0;

        for (int i = 0; i < longQueries.size(); i++) {
            int[] q = longQueries.get(i);
            int bid = q[0],
                l = q[1],
                r = q[2],
                qid = q[3];

            if (i == 0 || bid > longQueries.get(i - 1)[0]) {
                // traverse to a new block, perform initialization operations
                L = (bid + 1) * block_size - 1; // L is initialized to the right endpoint of the block
                R = (bid + 1) * block_size; // R is initialized to the left endpoint of the next block
                subZeroBlocks.clear();
                bestGain = 0;
            }

            while (R <= r) {
                int sz = Math.min(r - R + 1, right[R]);
                if (s.charAt(R) == '0') {
                    if (!subZeroBlocks.isEmpty() && s.charAt(R - 1) == '0') {
                        subZeroBlocks.offerLast(subZeroBlocks.pollLast() + sz);
                    } else {
                        subZeroBlocks.offerLast(sz);
                    }
                    if (subZeroBlocks.size() >= 2) {
                        int last = subZeroBlocks.pollLast();
                        int secondLast = subZeroBlocks.peekLast();
                        subZeroBlocks.offerLast(last);
                        bestGain = Math.max(last + secondLast, bestGain);
                    }
                }
                R += sz;
            }

            // before moving the left endpoint L, backup the value of bestGain
            int tmp_bestGain = bestGain;
            // value of the first element of subZeroBlocks before moving the left endpoint
            int tmp_firstValue = subZeroBlocks.isEmpty()
                ? -1
                : subZeroBlocks.peekFirst();
            // the number of digits added from the left during the process of recording the movement of the left endpoint L
            int cnt = 0;

            while (L >= l) {
                int sz = Math.min(L - l + 1, left[L]);
                if (s.charAt(L) == '0') {
                    if (!subZeroBlocks.isEmpty() && s.charAt(L + 1) == '0') {
                        subZeroBlocks.offerFirst(
                            subZeroBlocks.pollFirst() + sz
                        );
                    } else {
                        subZeroBlocks.offerFirst(sz);
                        cnt++;
                    }
                    if (subZeroBlocks.size() >= 2) {
                        int first = subZeroBlocks.peekFirst();
                        subZeroBlocks.pollFirst();
                        int second = subZeroBlocks.peekFirst();
                        subZeroBlocks.offerFirst(first);
                        bestGain = Math.max(first + second, bestGain);
                    }
                }
                L -= sz;
            }

            // answering inquiries
            ans.set(qid, bestGain + cnt1);
            // restore left endpoint L
            L = (bid + 1) * block_size - 1;
            // restore bestGain
            bestGain = tmp_bestGain;
            // restore subZeroBlocks
            for (int j = 0; j < cnt; j++) {
                subZeroBlocks.pollFirst();
            }
            if (tmp_firstValue != -1) {
                subZeroBlocks.pollFirst();
                subZeroBlocks.offerFirst(tmp_firstValue);
            }
        }
        return ans;
    }

    private int bruteForce(String s, int l, int r) {
        int i = l;
        int best = 0;
        int prev = Integer.MIN_VALUE;

        while (i <= r) {
            int start = i;
            while (i <= r && s.charAt(i) == s.charAt(start)) {
                i++;
            }
            if (s.charAt(start) == '0') {
                int cur = i - start;
                if (prev != Integer.MIN_VALUE && prev + cur > best) {
                    best = prev + cur;
                }
                prev = cur;
            }
        }
        return best;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3501_maximize_active_section_with_trade_ii/java/Solution3501_MaximizeActiveSectionWithTradeIi_Approach1Test.java)
- [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3501_maximize_active_section_with_trade_ii/java/Solution3501_MaximizeActiveSectionWithTradeIi_Approach2Test.java)
- [`Solution3501_MaximizeActiveSectionWithTradeIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3501_maximize_active_section_with_trade_ii/java/Solution3501_MaximizeActiveSectionWithTradeIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
