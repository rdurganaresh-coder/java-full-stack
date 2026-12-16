[← Back to Dynamic Programming](../../README.md)

# 🧩 #3563 — Lexicographically Smallest String After Adjacent Removals (Python)

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters.

You can perform the following operation any number of times (including zero):

  * Remove **any** pair of **adjacent** characters in the string that are **consecutive** in the alphabet, in either order (e.g., `'a'` and `'b'`, or `'b'` and `'a'`).
  * Shift the remaining characters to the left to fill the gap.



Return the **lexicographically smallest** string that can be obtained after performing the operations optimally.

**Note:** Consider the alphabet as circular, thus `'a'` and `'z'` are consecutive.

**Example 1:**

**Input:** s = "abc"

**Output:** "a"

**Explanation:**

  * Remove `"bc"` from the string, leaving `"a"` as the remaining string.
  * No further operations are possible. Thus, the lexicographically smallest string after all possible removals is `"a"`.



**Example 2:**

**Input:** s = "bcda"

**Output:** ""

**Explanation:**

  * **​​​​​​​** Remove `"cd"` from the string, leaving `"ba"` as the remaining string.
  * Remove `"ba"` from the string, leaving `""` as the remaining string.
  * No further operations are possible. Thus, the lexicographically smallest string after all possible removals is `""`.



**Example 3:**

**Input:** s = "zdce"

**Output:** "zdce"

**Explanation:**

  * Remove `"dc"` from the string, leaving `"ze"` as the remaining string.
  * No further operations are possible on `"ze"`.
  * However, since `"zdce"` is lexicographically smaller than `"ze"`, the smallest string after all possible removals is `"zdce"`.



**Constraints:**

  * `1 <= s.length <= 250`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1_test.py`](../../../../../../test/python/dp/lc_3563_lexicographically_smallest_string_after_adjacent_removals/Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1_test.py) · [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2_test.py`](../../../../../../test/python/dp/lc_3563_lexicographically_smallest_string_after_adjacent_removals/Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2_test.py) · [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3_test.py`](../../../../../../test/python/dp/lc_3563_lexicographically_smallest_string_after_adjacent_removals/Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3_test.py)

### 🐍 Python 1: [Python] DNC DP, find empty blocks — [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1.py`](./Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1.py)

#### 📝 Explanation

We can use a DP of `empty(i, j)` that keeps track of whether `S[i..j]` can be removed completely by operations.

The answer is either `S[i] + dp(i + 1)`, or we have killed some block `S[i..j]` and the answer is `dp(j + 1)`.

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/solutions/6778525/)_

```python
class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1:
    def lexicographicallySmallestString(self, S: str) -> str:
        N = len(S)
        A = [ord(c) - ord("a") for c in S]

        @cache
        def empty(i, j):
            # Can S[i..j] be removed completely?
            if i > j:
                return 1
            if abs(A[i] - A[j]) in [1, 25] and empty(i + 1, j - 1):
                return 1
            return any(empty(i, k) and empty(k + 1, j) for k in range(i + 1, j, 2))

        @cache
        def dp(i):
            # Answer for S[i:]
            if i == N:
                return ""
            ans = S[i] + dp(i + 1)
            for j in range(i + 1, N, 2):
                if empty(i, j):
                    ans = min(ans, dp(j + 1))
            return ans

        return dp(0)
```

### 🐍 Python 2: O(N^2) Modeling string as directed graph -> BFS on graph — [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2.py`](./Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem is quite hard because greedy fails badly.  It is sometimes necessary to make a suboptimal pair removal to enable a bigger win later.

Furthermore, naively trying to use DP & recursion doesn't work because there's still too much redundancy.  Eg: 'abcdef' - the a/b c/d and e/f pairs can be removed in any of 3! orders.  If you remove the b/c or d/e pairs, you fail.

If you think about it, recursive DP basically amounts to traversing a graph: eg abcdef -> abcd -> ab -> ''.  After traversing *every* path, you find a min along all those paths.  If you memoize properly, later traversals will return early, but the problem is that even the very first traversal can get very slow.

What if instead of the traversing the full string state, you traverse the chars one at a time to build your string?  Suppose an oracle tells you what chars can follow the 'a' (using knowledge of all possible pair removals): b/d/f.  With naive DP, you have to traverse them all in case certain pair removals can help you get rid of other chars.  Here, the oracle has done the job for you.  B will lead to the lexicographically smallest string; the other options can be immediately dumped.

Of course, we need such an oracle first...

**Approach**

0) Pad the string on the left & right with a dummy char that represents the start & end of the string.  It's not necessary, but it cleans up a lot of edge cases.  To make comparing easy, also convert all chars to ints using ord.
1) To construct the oracle, represent the string as a graph.  By default, each char points to the next char.  To represent pair deletions, we insert edges.  For z->a->b->y, if we remove a/b, we now have an edge z->y.  Traverse the string in reverse.  The reason is that whatever shenanigans happen in the front doesn't affect the back.  So once the back is processed, it remains valid as we proceed to the front.
2) With the oracle in place, greedily run BFS starting from the dummy start node.  If there are ties, include them all in the BFS.  Once you reach the end, return the path.

**Dry Run**

Example: zcdca
0) Pad string to 0zcdca0.  For clarity here, I won't bother with converting to ints.
1a) Create graph: 0->z->c->d->c->a->0.
1b) Skip a/0, since there's nothing to be done.  For c->a, since they're not consecutive chars, skip.
1c) For d->c, since they're consecutive chars, we can remove them.  Removing them makes c/a adjacent, so we add an edge: c->a
1c) c->d is again consecutive, so we can remove them.  That adds z->c.  We earlier added c->a; they're not consecutive, so ignore.
1d) There are two z->c, but they're not consecutive, so we ignore
2a) Start at 0.
2b) The next char is z.
2c) The next char is either the 1st or 2nd c.
2d) The 1st c continues to either d/a.  The 2nd c continues to a.  Of these, a is smallest.
2e) a continues to 0, ending the string.
2e) Answer: zca

**Complexity**

- Time complexity:
$O(N^2)$.  Worst case, it takes $N^2$ time to add $N^2$ edges.  BFS takes time between $N$ and $N^2$.  Total time is $N^2$.

- Space complexity:
$O(N^2)$ because there can be up to $N^2$ edges.

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/solutions/6781876/)_

```python
LOW = ord('a')
HIGH = ord('z')

class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2:
    def lexicographicallySmallestString(self, s: str) -> str:
        values = [0]
        values.extend(ord(char) for char in s)
        values.append(0)
        n = len(values)
        adj = [{idx+1} for idx in range(n)]
        adj[-1] = set()

        for idx in range(n-2,0,-1):
            prevSet = adj[idx-1]
            num1 = values[idx]
            for idx2 in adj[idx]:
                # consider all possibilities of idx -> idx2
                num2 = values[idx2]
                # check for consecutive chars
                # you can refactor as func to make it cleaner, but it's marginally slower
                # or you can have a single 300char wide line
                if abs(num1-num2)==1:
                    prevSet.update(adj[idx2])
                elif (num1==LOW and num2==HIGH) or (num1==HIGH and num2==LOW):
                    prevSet.update(adj[idx2])

        # BFS
        path = []
        prev = {0}
        end = n-1
        while True:
            curr = None
            currNum = HIGH+1
            for idx in prev:
                if end in adj[idx]:
                    return ''.join(path)
                for currIdx in adj[idx]:
                    val = values[currIdx]
                    if val<currNum:
                        currNum = val
                        curr = {currIdx}
                    elif val==currNum:
                        curr.add(currIdx)
            path.append(chr(currNum))
            prev = curr
```

### 🐍 Python 3: Python | Easy Explanation | O(n^3) — [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3.py`](./Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3.py)

#### 📝 Explanation

**Intuition**

To remove all deletable substrings optimally while minimizing the final string lexicographically, we need to know **which substrings are fully removable**.

The key insight is:

* A pair of adjacent characters is removable if they are **consecutive in the alphabet** (in circular order), like `"a"` and `"b"`, or `"z"` and `"a"`.
* A longer substring is removable if the characters at both ends are consecutive **and** the inner substring is also fully removable, or if the substring can be split into two smaller deletable parts.

Once we know which substrings can be fully removed, we can **build the answer from the end**, always choosing the lexicographically smallest option at each step: either keep the current character or remove a removable substring.

---

**Approach**

**Step 1: Precompute Deletable Substrings**

We define a 2D array `deletable[i][j] = True` if the substring `s[i..j]` can be fully removed.

* Substrings of length 2 are removable if the two characters are adjacent.
* For lengths ≥ 3, a substring is removable if:

  1. The endpoints are adjacent and the inner substring is deletable.
  2. The substring can be split into two deletable halves.

**Step 2: DP for Lexicographically Smallest Result**

Let `ans[i]` be the lexicographically smallest string we can get from `s[i:]`.

We compute this from right to left:

* Option 1: Keep `s[i]` → string becomes `s[i] + ans[i+1]`
* Option 2: Remove `s[i..j]` if it’s deletable, and take `ans[j+1]` instead

Pick the minimum of all such valid options.

---

**Complexity**

* **Time complexity:**
  $O(n^3)$

  * Filling `deletable[i][j]` involves two nested loops and potentially a third inner loop for checking splits.
  * The second pass (building the answer) takes $O(n^2)$ time.

* **Space complexity:**
  $O(n^2)$ for the `deletable` table and $O(n)$ for the `ans` array.

---

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/solutions/6874020/)_

```python
class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3:
    def lexicographicallySmallestString(self, s: str) -> str:
        def adj(a,b):
            return abs(ord(a)-ord(b))==1 or abs(ord(a)-ord(b))==25

        n=len(s)
        deletable=[[0]*n for _ in range(n)]
        for i in range(n-1):
            if adj(s[i],s[i+1]):
                deletable[i][i+1]=1

        for length in range(3,n+1):
            for i in range(n-length+1):
                j=i+length-1
                if adj(s[i],s[j]) and deletable[i+1][j-1]:
                    deletable[i][j]=1
                    continue

                for k in range(i+1,j):
                    if deletable[i][k] and deletable[k+1][j]:
                        deletable[i][j]=1
                        break


        ans=[""]*(n+1)

        for i in range(n-1,-1,-1):
            best=s[i]+ans[i+1]
            for j in range(i+1,n):
                if deletable[i][j]:
                    best=min(best,ans[j+1])
            ans[i]=best

        return ans[0]
```
