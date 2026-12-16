<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3569 — Maximize Count of Distinct Primes After Split

### *Trees & Tries · Array, Hash Table, Math, Segment Tree, Number Theory, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3569** | 🔴 Hard | Array, Hash Table, Math, Segment Tree, Number Theory, Ordered Set | [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1.java`](./Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1.java) · [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2.java`](./Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2.java) · [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3.java`](./Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` having length `n` and a 2D integer array `queries` where `queries[i] = [idx, val]`.

For each query:

  1. Update `nums[idx] = val`.
  2. Choose an integer `k` with `1 <= k < n` to split the array into the non-empty prefix `nums[0..k-1]` and suffix `nums[k..n-1]` such that the sum of the counts of **distinct** prime values in each part is **maximum**.



**Note:** The changes made to the array in one query persist into the next query.

Return an array containing the result for each query, in the order they are given.

**Example 1:**

**Input:** nums = [2,1,3,1,2], queries = [[1,2],[3,3]]

**Output:** [3,4]

**Explanation:**

  * Initially `nums = [2, 1, 3, 1, 2]`.
  * After 1^st query, `nums = [2, 2, 3, 1, 2]`. Split `nums` into `[2]` and `[2, 3, 1, 2]`. `[2]` consists of 1 distinct prime and `[2, 3, 1, 2]` consists of 2 distinct primes. Hence, the answer for this query is `1 + 2 = 3`.
  * After 2^nd query, `nums = [2, 2, 3, 3, 2]`. Split `nums` into `[2, 2, 3]` and `[3, 2]` with an answer of `2 + 2 = 4`.
  * The output is `[3, 4]`.



**Example 2:**

**Input:** nums = [2,1,4], queries = [[0,1]]

**Output:** [0]

**Explanation:**

  * Initially `nums = [2, 1, 4]`.
  * After 1^st query, `nums = [1, 1, 4]`. There are no prime numbers in `nums`, hence the answer for this query is 0.
  * The output is `[0]`.



**Constraints:**

  * `2 <= n == nums.length <= 5 * 10^4`
  * `1 <= queries.length <= 5 * 10^4`
  * `1 <= nums[i] <= 10^5`
  * `0 <= queries[i][0] < nums.length`
  * `1 <= queries[i][1] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Java || Simple || Beats 94% || O(log n) — [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1.java`](./Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1.java)

#### 📝 Explanation

**Intuition**

Scans all distinct primes in the array after every query, even if the update only affects one or two primes.

This leads to O(p * n) time in worst case per query, where p is the number of unique primes.

**Approach**

The interval [minIndex, maxIndex] for each prime.

Use a difference array (like a segment tree or prefix sum array) to track how many primes are active in each position.

Use a segment tree with range max to keep the max of all possible split points.

**Complexity**

- Time complexity:
O(log n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/solutions/6800811/)_

```java
import java.util.*;

public class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1 {
    static final int MAXV = 100_001;

    private boolean[] isPrime = new boolean[MAXV];

    public Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1() {
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i < MAXV; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < MAXV; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }

    class SegmentTree {
        int[] sum, max;
        int size;

        SegmentTree(int n) {
            size = 1;
            while (size < n + 2) size <<= 1;
            sum = new int[2 * size];
            max = new int[2 * size];
        }

        void pointAdd(int pos, int delta) {
            int i = pos + size;
            sum[i] += delta;
            max[i] = Math.max(sum[i], 0);
            for (i >>= 1; i > 0; i >>= 1) {
                sum[i] = sum[2 * i] + sum[2 * i + 1];
                max[i] = Math.max(max[2 * i], sum[2 * i] + max[2 * i + 1]);
            }
        }

        void applyRange(int from, int to, int delta) {
            if (from + 1 <= to) {
                pointAdd(from + 1, delta);
                pointAdd(to + 1, -delta);
            }
        }

        int getMax() {
            return max[1];
        }
    }

    public int[] maximumCount(int[] nums, int[][] queries) {
        int n = nums.length;

        SegmentTree segTree = new SegmentTree(n);
        Map<Integer, TreeSet<Integer>> primeIndices = new HashMap<>();
        int distinct = 0;

        // Initialize
        for (int i = 0; i < n; i++) {
            int v = nums[i];
            if (isPrime[v]) {
                primeIndices.computeIfAbsent(v, x -> new TreeSet<>()).add(i);
            }
        }

        for (int p : primeIndices.keySet()) {
            TreeSet<Integer> set = primeIndices.get(p);
            int first = set.first(), last = set.last();
            segTree.applyRange(first, last, +1);
            distinct++;
        }

        int[] result = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int idx = queries[q][0], val = queries[q][1];
            int old = nums[idx];

            if (old == val) {
                result[q] = distinct + segTree.getMax();
                continue;
            }

            // Remove old value
            if (isPrime[old]) {
                TreeSet<Integer> set = primeIndices.get(old);
                int f1 = set.first(), l1 = set.last();
                segTree.applyRange(f1, l1, -1);
                set.remove(idx);
                if (set.isEmpty()) {
                    primeIndices.remove(old);
                    distinct--;
                } else {
                    int f2 = set.first(), l2 = set.last();
                    segTree.applyRange(f2, l2, +1);
                }
            }

            // Add new value
            if (isPrime[val]) {
                if (!primeIndices.containsKey(val)) {
                    TreeSet<Integer> set = new TreeSet<>();
                    set.add(idx);
                    primeIndices.put(val, set);
                    segTree.applyRange(idx, idx, +1);
                    distinct++;
                } else {
                    TreeSet<Integer> set = primeIndices.get(val);
                    int f1 = set.first(), l1 = set.last();
                    segTree.applyRange(f1, l1, -1);
                    set.add(idx);
                    int f2 = set.first(), l2 = set.last();
                    segTree.applyRange(f2, l2, +1);
                }
            }

            nums[idx] = val;
            result[q] = distinct + segTree.getMax();
        }

        return result;
    }
}
```

### 💡 Approach 2: Lazy segment tree java solution beats 96% time  — [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2.java`](./Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2.java)

#### 📝 Explanation

**Intuition**

We want to maximize the number of prime numbers that appear in both parts when the array is split into two parts. A prime number that appears in both halves contributes twice to the count, whereas if it's in only one part, it contributes just once.

To achieve this, we track the segments of each prime number using its first and last occurrence indices. The task then reduces to managing these segments efficiently and updating them dynamically as we process queries that modify the array.

This is best handled using a Segment Tree, which allows us to keep track of the number of primes that can be split across both parts efficiently.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

We use a HashMap<Integer, TreeSet<Integer>> to store the indices of each prime number in the array. The TreeSet provides efficient access to the first and last occurrence of any prime.

For every prime:

If it appears more than once, we mark the segment between its first and last occurrence as active in the segment tree. These are the primes that can be split and counted twice.

On each query (which updates the array at a specific index):

We remove the old value's index from its prime index set and update the segment tree if necessary (especially if the index was the first or last occurrence).

We then insert the new value and again update the segment tree accordingly.

The segment tree stores how many such overlapping prime segments exist at every index, and we query the maximum to determine the result for that query.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
- Each update operation in the segment tree takes O(log n).

There are N queries, hence the total complexity is O(N log n),
where N = number of queries, n = length of the array.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(10⁵) for the prime number sieve (not_prime[]).

O(n) for the segment tree arrays.

Additional O(n) for hash maps and TreeSets.

Total: O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/solutions/6801411/)_

```java
import java.util.*;
import java.util.*;

public class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2 {
    static boolean not_prime[] = new boolean[ 100000 + 1];
    static {
        not_prime[0] = true;
        not_prime[1] = true;
        for (int j = 2; j < not_prime.length; j++) {
            for (int i = 2 * j; i < not_prime.length; i += j) {
                not_prime[i] = true;
            }
        }

    }

    class segmentTree {
        int seg[];
        int lazy[];
        int ini;
        HashMap<Integer, TreeSet<Integer>> map = new HashMap<>();
        HashSet<Integer> h = new HashSet<>();

        segmentTree(int arr[]) {
            int n = arr.length;
            n = (int) Math.ceil(Math.log(n) / Math.log(2));
            n = (int) Math.pow(2, n);
            ini = n;
            n = 2 * n + 1;
            lazy = new int[n];
            seg = new int[n];
            for (int i = 0; i < arr.length; i++) {
                if (!not_prime[arr[i]]) {
                    if (map.get(arr[i]) == null) {
                        map.put(arr[i], new TreeSet<Integer>());
                    }
                    map.get(arr[i]).add(i);
                    h.add(arr[i]);
                }
            }
            for (int i : h) {
                if (map.get(i).size() > 1) {
                    updateUtil(1, 0, arr.length - 1, map.get(i).ceiling(-1), map.get(i).floor(arr.length + 1), 1,0);
                }
            }
        }

        int update(int arr[], int idx, int x) {
            TreeSet<Integer> t = map.get(arr[idx]);
            if (!not_prime[arr[idx]]) {
                if (t.size() == 1) {
//                    t.remove(idx);
                    h.remove(arr[idx]);
                } else if (t.size() == 2) {
                    updateUtil(1, 0, arr.length - 1, t.ceiling(-1), t.floor(arr.length + 1), -1,0);
//                    t.remove(idx);
                } else {
                    if (t.floor(arr.length + 1) == idx) {
                        updateUtil(1, 0, arr.length - 1, t.floor(idx - 1)+1, idx, -1,0);
//                        t.remove(idx);
                    }
                    if (t.ceiling(-1) == idx) {
                        updateUtil(1, 0, arr.length - 1, idx, t.ceiling(idx + 1)-1, -1,0);

                    }

                }
                t.remove(idx);
            }
            arr[idx] = x;
            if (!not_prime[arr[idx]]) {
                if (map.get(arr[idx]) == null) {
                    map.put(arr[idx], new TreeSet<Integer>());
                }
                h.add(arr[idx]);
                t = map.get(arr[idx]);

                if (t.size() == 0) {
                    t.add(idx);

                } else if (t.size() == 1) {
                    t.add(idx);
                    updateUtil(1, 0, arr.length - 1, t.ceiling(-1), t.floor(arr.length), 1,0);
                } else {

                    if (t.floor(arr.length + 1) < idx) {
                        updateUtil(1, 0, arr.length - 1, t.floor(idx - 1)+1, idx, 1,0);
//                        t.add(idx);
                    }
                    if (t.ceiling(-1) > idx) {
                        updateUtil(1, 0, arr.length - 1, idx, t.ceiling(idx + 1)-1, 1,0);

                    }
//                    t.add(idx);
                }
                t.add(idx);

            }

            return seg[1] + h.size()+lazy[1];

        }

        int updateUtil(int idx, int ss, int ee, int s, int e, int x,int la) {
            if (ss > e || s > ee) {
                lazy[idx]+=la;
                return seg[idx]+lazy[idx];
            } else if (ss == ee) {
                seg[idx] += x + lazy[idx]+la;
                lazy[idx] = 0;
            } else if (s<=ss && e>=ee) {
                lazy[idx] +=  x + la;
                return seg[idx] + lazy[idx];
            } else {
                int mid = ss + (ee - ss) / 2;
                seg[idx] = Math.max(updateUtil(2 * idx, ss, mid, s, e, x,la+ lazy[idx]),
                        updateUtil(2 * idx + 1, mid + 1, ee, s, e, x ,la+ lazy[idx]));
                lazy[idx]=0;
            }
            return seg[idx]+lazy[idx];
        }

    }

    public int[] maximumCount(int[] nums, int[][] qs) {
        segmentTree s = new segmentTree(nums);
        int res[] = new int[qs.length];
        for (int i = 0; i < qs.length; i++) {
            res[i] = s.update(nums, qs[i][0], qs[i][1]);
        }
        return res;
    }


}
```

### 💡 Approach 3: Maximize Count of Distinct Primes After Split — [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3.java`](./Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3.java)

#### 📝 Explanation

**Maximize Count of Distinct Primes After Split***Bold**

**Precompute primes up to 100005 using Sieve of Eratosthenes**

        MAX_V = 100005
        is_p = [True for _ in range(MAX_V)]
        is_p[0] = is_p[1] = False
        for i in range(2, int(MAX_V**0.5) + 1):
            if is_p[i]:
                for j in range(i * i, MAX_V, i):
                    is_p[j] = False

**Segment tree for tracking overlaps at indices [1, n-1]**

        tree = [0 for _ in range(4 * n)]
        lazy = [0 for _ in range(4 * n)]

        def push(v):
            if lazy[v] != 0:
                tree[2 * v] += lazy[v]
                lazy[2 * v] += lazy[v]
                tree[2 * v + 1] += lazy[v]
                lazy[2 * v + 1] += lazy[v]
                lazy[v] = 0

        def update(v, tl, tr, l, r, val):
            if l > r:
                return
            if l == tl and r == tr:
                tree[v] += val
                lazy[v] += val
                return
            push(v)
            tm = (tl + tr) // 2
            update(2 * v, tl, tm, l, min(r, tm), val)
            update(2 * v + 1, tm + 1, tr, max(l, tm + 1), r, val)
            tree[v] = max(tree[2 * v], tree[2 * v + 1])

**Tracks sorted lists of indices where each prime number appears**

        d = {}

**A single-element list pointer allows inner modifications without 'nonlocal'**

        u_cnt = [0]

        def rem_prime(p):
            if p not in d or not d[p]:
                return
            u_cnt[0] -= 1
            if len(d[p]) > 1:
                l, r = d[p][0], d[p][-1]
                if l + 1 <= r:
                    update(1, 1, n - 1, l + 1, r, -1)

        def add_prime(p):
            if p not in d or not d[p]:
                return
            u_cnt[0] += 1
            if len(d[p]) > 1:
                l, r = d[p][0], d[p][-1]
                if l + 1 <= r:
                    update(1, 1, n - 1, l + 1, r, 1)

**Initialize prime occurrences tracking**

        for i, x in enumerate(nums):
            if is_p[x]:
                if x not in d:
                    d[x] = []
                d[x].append(i)

        for p in list(d.keys()):
            if len(d[p]) > 1:
                l, r = d[p][0], d[p][-1]
                if l + 1 <= r:
                    update(1, 1, n - 1, l + 1, r, 1)

        u_cnt[0] = len([k for k in d if d[k]])

        ans = [0 for _ in range(len(queries))]
        import bisect

        for q, (idx, val) in enumerate(queries):
            old = nums[idx]
            if old == val:
                ans[q] = u_cnt[0] + tree[1]
                continue

**Remove old number's active intervals**

            if is_p[old]:
                rem_prime(old)
                d[old].remove(idx)
                add_prime(old)

            nums[idx] = val

**Insert new number's active intervals**

            if is_p[val]:
                if val not in d:
                    d[val] = []
                rem_prime(val)
                bisect.insort(d[val], idx)
                add_prime(val)

            ans[q] = u_cnt[0] + tree[1]

        return ans

_Explanation source: [original post](https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/solutions/8550550/)_

```java
import java.util.*;

public class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3 {
    private int[] tree;
    private int[] lazy;
    private int n;

    private void push(int v) {
        if (lazy[v] != 0) {
            tree[2 * v] += lazy[v];
            lazy[2 * v] += lazy[v];
            tree[2 * v + 1] += lazy[v];
            lazy[2 * v + 1] += lazy[v];
            lazy[v] = 0;
        }
    }

    private void update(int v, int tl, int tr, int l, int r, int val) {
        if (l > r) return;
        if (l == tl && r == tr) {
            tree[v] += val;
            lazy[v] += val;
            return;
        }
        push(v);
        int tm = (tl + tr) / 2;
        update(2 * v, tl, tm, l, Math.min(r, tm), val);
        update(2 * v + 1, tm + 1, tr, Math.max(l, tm + 1), r, val);
        tree[v] = Math.max(tree[2 * v], tree[2 * v + 1]);
    }

    private void modifyPrime(int p, Map<Integer, ArrayList<Integer>> d, int val) {
        ArrayList<Integer> list = d.get(p);
        if (list == null || list.isEmpty()) return;
        update(1, 1, n - 1, list.get(0) + 1, n - 1, val);
        update(1, 1, n - 1, 1, list.get(list.size() - 1), val);
    }

    public int[] maximumCount(int[] nums, int[][] queries) {
        n = nums.length;
        int maxV = 100005;
        boolean[] isP = new boolean[maxV];
        Arrays.fill(isP, true);
        isP[0] = isP[1] = false;
        for (int i = 2; i * i < maxV; i++) {
            if (isP[i]) {
                for (int j = i * i; j < maxV; j += i) {
                    isP[j] = false;
                }
            }
        }

        tree = new int[4 * n];
        lazy = new int[4 * n];

        Map<Integer, ArrayList<Integer>> d = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            if (isP[x]) {
                d.putIfAbsent(x, new ArrayList<>());
                d.get(x).add(i);
            }
        }

        for (int p : d.keySet()) {
            modifyPrime(p, d, 1);
        }

        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int idx = queries[q][0];
            int val = queries[q][1];
            int old = nums[idx];

            if (old == val) {
                ans[q] = tree[1];
                continue;
            }

            if (isP[old]) {
                modifyPrime(old, d, -1);
                ArrayList<Integer> list = d.get(old);
                int pos = Collections.binarySearch(list, idx);
                list.remove(pos);
                modifyPrime(old, d, 1);
            }

            nums[idx] = val;

            if (isP[val]) {
                d.putIfAbsent(val, new ArrayList<>());
                modifyPrime(val, d, -1);
                ArrayList<Integer> list = d.get(val);
                int pos = Collections.binarySearch(list, idx);
                if (pos < 0) pos = -(pos + 1);
                list.add(pos, idx);
                modifyPrime(val, d, 1);
            }

            ans[q] = tree[1];
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3569_maximize_count_of_distinct_primes_after_split/java/Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1Test.java)
- [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3569_maximize_count_of_distinct_primes_after_split/java/Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2Test.java)
- [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3569_maximize_count_of_distinct_primes_after_split/java/Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
