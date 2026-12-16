[← Back to Trees & Tries](../../README.md)

# 🧩 #1505 — Minimum Possible Integer After at Most K Adjacent Swaps On Digits (Python)

## 📖 Problem Statement

You are given a string `num` representing **the digits** of a very large integer and an integer `k`. You are allowed to swap any two adjacent digits of the integer **at most** `k` times.

Return _the minimum integer you can obtain also as a string_.

**Example 1:**

![](../java/images/lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig_img1.jpg)
    
    
    **Input:** num = "4321", k = 4
    **Output:** "1342"
    **Explanation:** The steps to obtain the minimum integer from 4321 with 4 adjacent swaps are shown.
    

**Example 2:**
    
    
    **Input:** num = "100", k = 1
    **Output:** "010"
    **Explanation:** It's ok for the output to have leading zeros, but the input is guaranteed not to have any leading zeros.
    

**Example 3:**
    
    
    **Input:** num = "36789", k = 1000
    **Output:** "36789"
    **Explanation:** We can keep the number without any swaps.
    

**Constraints:**

  * `1 <= num.length <= 3 * 10^4`
  * `num` consists of only **digits** and does not contain **leading zeros**.
  * `1 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1_test.py`](../../../../../../test/python/trees/lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig/Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1_test.py) · [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2_test.py`](../../../../../../test/python/trees/lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig/Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2_test.py) · [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach3_test.py`](../../../../../../test/python/trees/lc_1505_minimum_possible_integer_after_at_most_k_adjacent_swaps_on_dig/Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach3_test.py)

### 🐍 Python 1: Python (Simple BIT) — [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1.py`](./Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/solutions/7471868/)_

```python
class BIT:
    def __init__(self,m):
        self.ans = [0]*(m+1)

    def update(self,i,val):
        while i < len(self.ans):
            self.ans[i] += val 
            i += i&-i 

    def query(self,i):
        total = 0 

        while i:
            total += self.ans[i]
            i -= i&-i 

        return total

class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1:
    def minInteger(self, num, k):
        n, dict1, res = len(num), defaultdict(deque), ""

        for i,x in enumerate(num):
            dict1[x].append(i)

        fenwick = BIT(n)

        for i in range(n):
            fenwick.update(i+1,1)

        for i in range(n):
            for v in "0123456789":
                if dict1[v]:
                    idx = dict1[v][0]
                    cnt = fenwick.query(idx)
                    if cnt <= k:
                        dict1[v].popleft()
                        k -= cnt 
                        res += v
                        fenwick.update(idx+1,-1)
                        break 

        return res
```

### 🐍 Python 2: SortedList abuse O(10 * n * log n) — [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2.py`](./Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2.py)

```python
class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach2:
    def minInteger(self, num: str, k: int) -> str:

        # we want every digit stored in sorted order in one big SL, so we store tuples:
        # (indexForKeepingSortedPositions, value)
        sl = SortedList()
        for i, v in enumerate(num):
            sl.add((i, int(v)))

        # now I will construct the answer one position at a time, trying smaller digits first
        # "can I bring a 1 to the front?"
        # we need the leftmost 1 that is still an option, and how many moves it takes to bring it to the left
        # its position in the big `sl` will literally tell us how far in the sl it is
        # sl.index(tuple) -> tells us the idx in the sl

        # but for a given digit, we also want the leftmost tuple for that digit, which is kind of key-ing
        # by the second term in the tuples

        # to support these, we also bookkeep 10 mini SLs for each digit, and the leftmost is just the active smallest one for that digit
        digitToSl = [SortedList() for _ in range(10)]

        for i, v in enumerate(num):
            digitToSl[int(v)].add((i, int(v)))

        remainOps = k
        res = []
        for i in range(len(num)):
            for d in range(10):
                miniSl = digitToSl[d]
                if not miniSl:
                    continue
                leftmostIdx, _ = miniSl[0]
                posInBig = sl.index((leftmostIdx, d))
                if posInBig <= remainOps:
                    remainOps -= posInBig
                    sl.remove((leftmostIdx, d))
                    res.append(str(d))
                    miniSl.pop(0)
                    break

        return ''.join(res)
```

### 🐍 Python 3: python 3 - Segment tree — [`Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach3.py`](./Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach3.py)

#### 📝 Explanation

**Intuition**

create digit2i defaultdict(deque)
Put all digit to st

st: store min digit
Range query: min digit in segment
Point update: update digit to I when removed

In each iteration, range query for min digit, d.
Find the leftmost index, i, of d.
Append d to ans. Update digit in i to I. Also add index with I to SortedList.

qr = min(k + infinity_num, len(num))

Append all unused digit to ans

**Approach**

Segment tree

**Complexity**

- Time complexity:
O(nlogn)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/solutions/8303844/)_

```python
class Node:
    def __init__(self) -> None:
        self.digit = float('inf')
        self.left = None
        self.right = None

class ST:
    def __init__(self) -> None:
        self.root = Node()

    def push(self, node) -> None:
        if node.left == None:
            node.left = Node()
        if node.right == None:
            node.right = Node()

    def query(self, tleft: int, tright: int, node: Node, ql: int, qr: int) -> int or float: # return smallest digit
        # propagate
        self.push(node)

        # no overlap
        if qr < tleft or tright < ql:
            return float('inf')
        # complete overlap
        if ql <= tleft and tright <= qr:
            return node.digit

        # partial overlap
        mid = (tleft + tright) // 2
        res1 = self.query(tleft, mid, node.left, ql, qr)
        res2 = self.query(mid + 1, tright, node.right, ql, qr)
        return min(res1, res2)

    def update(self, tleft: int, tright: int, node: Node, updatei: int, update_digit: int or float) -> None:
        # propagate
        self.push(node)

        # no overlap
        if not (tleft <= updatei <= tright):
            return
        # 1 point
        if tleft == tright:
            node.digit = update_digit
            return

        # cut half
        mid = (tleft + tright) // 2
        self.update(tleft, mid, node.left, updatei, update_digit)
        self.update(mid + 1, tright, node.right, updatei, update_digit)
        node.digit = min(node.left.digit, node.right.digit)

class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach3:
    def minInteger(self, num: str, k: int) -> str:

        num = list(num)
        digit2i = defaultdict(deque)
        tleft, tright = 0, len(num) - 1
        st = ST()

        for i, d in enumerate(num):
            d_int = int(d)
            st.update(tleft, tright, st.root, i, d_int)
            digit2i[d_int].append(i)
            num[i] = d_int

        active_i = sortedcontainers.SortedList(i for i in range(len(num)))
        ans = []

        while k > 0 and len(ans) != len(num):
            qr = len(num) - 1 if k >= len(active_i) else active_i[k]
            min_digit = st.query(tleft, tright, st.root, 0, qr)

            min_i = digit2i[min_digit].popleft()

            cuti = active_i.bisect_left(min_i)
            k -= cuti

            active_i.remove(min_i)
            ans.append(str(min_digit))

            st.update(tleft, tright, st.root, min_i, float('inf'))
            num[min_i] = float('inf')

        for digit in num:
            if digit != float('inf'):
                ans.append(str(digit))
        return ''.join(ans)
```
