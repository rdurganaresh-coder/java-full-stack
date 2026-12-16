<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1923 — Longest Common Subpath

### *Binary Search · Array, Binary Search, Rolling Hash, Suffix Array, Hash Function, Suffix Automaton, Suffix Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1923** | 🔴 Hard | Array, Binary Search, Rolling Hash, Suffix Array, Hash Function, Suffix Automaton, Suffix Tree | [`Solution1923_LongestCommonSubpath_Approach1.java`](./Solution1923_LongestCommonSubpath_Approach1.java) · [`Solution1923_LongestCommonSubpath_Approach2.java`](./Solution1923_LongestCommonSubpath_Approach2.java) · [`Solution1923_LongestCommonSubpath_Approach3.java`](./Solution1923_LongestCommonSubpath_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-common-subpath/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a country of `n` cities numbered from `0` to `n - 1`. In this country, there is a road connecting **every pair** of cities.

There are `m` friends numbered from `0` to `m - 1` who are traveling through the country. Each one of them will take a path consisting of some cities. Each path is represented by an integer array that contains the visited cities in order. The path may contain a city **more than once** , but the same city will not be listed consecutively.

Given an integer `n` and a 2D integer array `paths` where `paths[i]` is an integer array representing the path of the `i^th` friend, return _the length of the**longest common subpath** that is shared by **every** friend's path, or _`0` _if there is no common subpath at all_.

A **subpath** of a path is a contiguous sequence of cities within that path.

**Example 1:**
    
    
    **Input:** n = 5, paths = [[0,1,_2,3_ ,4],
                           [_2,3_ ,4],
                           [4,0,1,_2,3_]]
    **Output:** 2
    **Explanation:** The longest common subpath is [2,3].
    

**Example 2:**
    
    
    **Input:** n = 3, paths = [[0],[1],[2]]
    **Output:** 0
    **Explanation:** There is no common subpath shared by the three paths.
    

**Example 3:**
    
    
    **Input:** n = 5, paths = [[_0_ ,1,2,3,4],
                           [4,3,2,1,_0_]]
    **Output:** 1
    **Explanation:** The possible longest common subpaths are [0], [1], [2], [3], and [4]. All have a length of 1.

**Constraints:**

  * `1 <= n <= 10^5`
  * `m == paths.length`
  * `2 <= m <= 10^5`
  * `sum(paths[i].length) <= 10^5`
  * `0 <= paths[i][j] < n`
  * The same city is not listed multiple times consecutively in `paths[i]`.

---

## ☕ Java Solutions

### 💡 Approach 1: [JAVA] BINARY SEARCH + ROLLING HASH | PRETTY HARD IMPLEMENTATION — [`Solution1923_LongestCommonSubpath_Approach1.java`](./Solution1923_LongestCommonSubpath_Approach1.java)

```java
import java.util.*;

public class Solution1923_LongestCommonSubpath_Approach1 
{
    public int longestCommonSubpath(int n, int[][] paths) 
    {
        /*
            Complexity Analysis:
            --------------------
            Let:
                • N = number of paths
                • M = average length of each path
                • L = minimum path length across all paths

            - Preprocessing each path with rolling hash:
                → O(M) per path, O(N * M) total.
            - For each candidate length ℓ (via binary search):
                → Compute all subpath hashes for each path → O(N * M).
                → Intersection of sets across N paths → worst-case O(N * M).
            - Binary search tries O(log L) different lengths.

            Overall Time Complexity:
                → O(N * M * log L).

            Space Complexity:
                - Hash arrays h1, h2, pow1, pow2 for each path → O(M) per path (reallocated each iteration).
                - Temporary hash sets per candidate length → O(M).
                - Overall → O(M).

            -------------------------------------------------------------------------

            Note:
                I always write my solutions in this detailed, story-like style because:
                    1. It forces me to understand *why* each step works, not just *how*.
                    2. It helps future readers (and myself) recall the reasoning process.
                    3. It documents both the dead ends and the final approach,
                       showing the evolution of thought.
                    4. It’s more than just code—it’s a guided explanation, almost like a tutorial.

                    If you find this style useful, please consider giving an upvote ❤️
                    so others can benefit from this explanation too!

            -------------------------------------------------------------------------

            Intuition:
            ----------
            At first glance, the problem looks like a graph traversal problem:
                - Cities (nodes) numbered 0..n-1
                - Paths are sequences of visited cities.

            But notice:
                • We don’t care about graph edges directly.
                • We only care about *subsequences of consecutive cities* (subpaths).
                • This is exactly like finding a "longest common substring" across multiple strings.

            Reframing:
                - Each path is like a string of symbols (city IDs).
                - We want the longest contiguous substring (subpath) that appears in ALL these "strings".

            This reduction is crucial:
                Graph → String problem → Longest Common Substring.

            -------------------------------------------------------------------------

            Key Observations:
            -----------------
            1. If a common subpath of length ℓ exists,
               then all smaller lengths < ℓ also exist.
               → This monotonic property allows **binary search on length ℓ**.

            2. To test a candidate length ℓ efficiently:
               - Extract all subpaths of length ℓ from each path.
               - Use a **rolling hash** (double hash to avoid collisions).
               - Compare via set intersection across all paths.

            3. Why rolling hash?
               - Direct substring comparison is too slow.
               - Hashing compresses each subpath into O(1) integers.
               - Rolling hash updates efficiently while sliding a window.

            -------------------------------------------------------------------------

            Approach:
            ---------
            1. Find the minimum path length among all paths → upper bound for binary search.
            2. Apply binary search on subpath length ℓ ∈ [1, minLength].
            3. For each ℓ:
                • For each path:
                    - Precompute prefix hashes and power tables.
                    - Extract all subpaths of length ℓ via rolling hash.
                    - Store them in a set.
                • Intersect these sets across all paths.
                • If intersection is non-empty → ℓ is feasible.
            4. Binary search narrows down to the largest feasible ℓ.

            -------------------------------------------------------------------------

            Example Dry Run:
            ----------------
            Suppose:
                paths = [
                    [0,1,2,3,4],
                    [2,3,4],
                    [4,0,1,2,3]
                ]

            Step 1: minLength = 3 (second path).
            Step 2: Binary search ℓ ∈ [1,3].

            ℓ = 2 → 
                - Path 1 substrings: { (0,1), (1,2), (2,3), (3,4) }
                - Path 2 substrings: { (2,3), (3,4) }
                - Path 3 substrings: { (4,0), (0,1), (1,2), (2,3) }
                - Intersection: { (2,3) }
                → feasible.

            ℓ = 3 →
                - Path 1: { (0,1,2), (1,2,3), (2,3,4) }
                - Path 2: { (2,3,4) }
                - Path 3: { (4,0,1), (0,1,2), (1,2,3) }
                - Intersection: { }
                → infeasible.

            Final Answer: ℓ = 2.

            -------------------------------------------------------------------------

            Edge Cases:
            -----------
            - All paths of length 1 → result must be 0 or 1.
            - One path much shorter than others → binary search automatically caps at minLength.
            - Identical paths → result = length of that path.
            - Completely disjoint paths → result = 0.

        */

        int minLength = Integer.MAX_VALUE ;
        for(int[] path : paths)
        {
            minLength = Math.min(minLength, path.length) ;
        }

        int res = 0 ;

        int low = 1 ;
        int high = minLength ;

        while(low <= high)
        {
            int mid = low + (high - low) / 2 ;

            if(check(mid, paths))
            {
                res = mid ;
                low = mid + 1 ;
            }
            else
            {
                high = mid - 1 ;
            }
        }

        return res ;
    }

    boolean check(int l, int[][] paths)
    {
        long mod1 = 1_000_000_007L ;
        long mod2 = 1_000_000_009L ;

        long base1 = 911382323L ;   
        long base2 = 972663749L ;

        Set<Pair> overall = null ;

        for(int[] path : paths)
        {
            int m = path.length ;

            long[] h1 = new long[m+1] ;
            long[] h2 = new long[m+1] ;
            long[] pow1 = new long[m+1] ;
            long[] pow2 = new long[m+1] ;

            pow1[0] = 1 ;
            pow2[0] = 1 ;

            for(int i = 0 ; i < m ; i++)
            {
                h1[i+1] = (h1[i] * base1 + path[i]) % mod1 ;
                h2[i+1] = (h2[i] * base2 + path[i]) % mod2 ;
                pow1[i+1] = (pow1[i] * base1) % mod1 ;
                pow2[i+1] = (pow2[i] * base2) % mod2 ;
            }

            Set<Pair> curr = new HashSet<>() ;

            for(int i = 0 ; i + l <= m ; i++)
            {
                long sub1 = (h1[i+l] - h1[i] * pow1[l] % mod1 + mod1) % mod1 ;
                long sub2 = (h2[i+l] - h2[i] * pow2[l] % mod2 + mod2) % mod2 ;
                curr.add(new Pair(sub1, sub2)) ;
            }

            if(overall == null) overall = curr ;
            else
            {
                overall.retainAll(curr) ;
                if(overall.isEmpty()) return false ;
            }
        }

        return !overall.isEmpty() ;
    }

    class Pair
    {
        long hash1 ;
        long hash2 ;

        Pair(long hash1, long hash2)
        {
            this.hash1 = hash1 ;
            this.hash2 = hash2 ;
        }

        @Override
        public boolean equals(Object o)
        {
            if(!(o instanceof Pair)) return false ;
            Pair p = (Pair) o ;
            return hash1 == p.hash1 && hash2 == p.hash2 ;
        }

        @Override
        public int hashCode()
        {
            return Objects.hash(hash1, hash2) ;
        }
    }
}
```

### 💡 Approach 2: O(nlog^2n) using suffix array + lcp + monotonic deque. — [`Solution1923_LongestCommonSubpath_Approach2.java`](./Solution1923_LongestCommonSubpath_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/longest-common-subpath/solutions/6654783/)_

```java
import java.util.*;

public class Solution1923_LongestCommonSubpath_Approach2 {
    public static final int IDX = 0, RANK = 1, NEXT_RANK = 2;
    public int longestCommonSubpath(int n, int[][] paths) {
        /*
        this seems like a graph problem at first glance, but 
        it may just be a substring/subarray problem disguised as one.
        This is essentially asking for the longest common subarray from a list of arrays.

        */
        int m = paths.length, sum = m; 
        for(int[] path : paths) sum += path.length;
        int[] merged = new int[sum], owner  = new int[sum]; //owner denotes the original array/friend which "owned" owner[ptr] in the paths[][]
        int ptr = 0;
        for(int i = 0; i < m; i++) {
            for(int city : paths[i]) {
                owner[ptr] = i;
                merged[ptr++] = city;
            }
            owner[ptr] = -1;
            merged[ptr++] = n + i; //use as sentinel to seperate concats 
        }

        int[] suffix = getSuffixArray(merged);
        int[] rank = new int[sum];
        for(int i = 0; i < sum; i++) rank[suffix[i]] = i;
        int[] lcp = new int[sum];
        int h = 0;
        for(int i = 0; i < sum; i++) {
            if(rank[i] == 0) continue;
            int j = suffix[rank[i]-1];
            while(merged[i+h] == merged[j+h]) h++;
            lcp[rank[i]] = h;
            if(h > 0) h--;
        }
        int res = 0, covered = 0, left = 0;
        int[] cnt = new int[m]; //stores how much a certain friend occurs within the lcp window so we can tell when all friends are in window
        Deque<Integer> monoDeque = new ArrayDeque<>();//monondeque will store indices i into lcp[], in increasing order of lcp[i]

        for (int right = 0; right < sum; right++) {
            int id = owner[suffix[right]]; //start with the friend who owned the suffix on the right and add friend to the "covered" friends if it wasn't "covered already"
            if (id >= 0 && cnt[id]++ == 0) covered++;
            if (right > 0) {// add lcp[right] into window monoDeque
                while (!monoDeque.isEmpty() && lcp[monoDeque.peekLast()] >= lcp[right]) monoDeque.pollLast();
                monoDeque.offerLast(right);
            }
            while (covered == m) {  //if all the friends are covered (this means all have lcp in, so can take) from the left while we still cover all m paths
                if (left < right && !monoDeque.isEmpty()) res = Math.max(res, lcp[monoDeque.peekFirst()]); //the min LCP in range is the first in monoDeque (as monoDeque monotononically inc left to right)
                if (!monoDeque.isEmpty() && monoDeque.peekFirst() == left+1) monoDeque.pollFirst(); //remove left+1 from deque before closing it out of the window
                if (owner[suffix[left]] >= 0 && --cnt[owner[suffix[left]]] == 0) covered--; //if suffix being slid out of window removes a friend completely from window, decrement covered in window
                left++;
            }
        }

        return res;

    }

    private int[] getSuffixArray(int[] arr) {
        int n = arr.length;
        int[][] suf = new int[n][3]; //holds [idx, rank, next_rank]
        for(int i = 0; i < n; i++) {
            suf[i][IDX] = i;
            suf[i][RANK] = arr[i];
        }
        for(int i = 0; i < n; i++) suf[i][NEXT_RANK] = i + 1 < n ? suf[i+1][RANK] : -1;
        Arrays.sort(suf, (a, b) -> a[1] == b[1] ? a[2]-b[2] : a[1]-b[1]);
        int[] idxToPos = new int[n]; //maps the startign idx of suffix in arr to the current idx of said suffix in sorted suf array

        for(int sz = 2; sz < n; sz <<= 1) {
            int prevRankVal = suf[0][RANK];
            suf[0][RANK] = 0; //assign new rank of first to 0
            idxToPos[suf[0][IDX]] = 0;
            for(int i = 1; i < n; i++) {
                boolean isSame = suf[i][RANK] == prevRankVal && suf[i][NEXT_RANK] == suf[i-1][NEXT_RANK];
                prevRankVal = suf[i][RANK];
                suf[i][RANK] = suf[i-1][RANK] + (isSame ? 0 : 1);
                idxToPos[suf[i][IDX]] = i;
            }
            for(int i = 0; i < n; i++) suf[i][NEXT_RANK] = suf[i][IDX] + sz < n ? suf[idxToPos[suf[i][IDX] + sz]][RANK] : -1; //sets next ranks to the ranks of +sz to right neighbors
            Arrays.sort(suf, (a, b) -> a[1] == b[1] ? a[2]-b[2] : a[1]-b[1]);
        }

        int[] suffix = new int[n];
        for(int i = 0; i < n; i++) suffix[i] = suf[i][IDX];
        return suffix;
    }

}
```

### 💡 Approach 3: JAVA — [`Solution1923_LongestCommonSubpath_Approach3.java`](./Solution1923_LongestCommonSubpath_Approach3.java)

```java
import java.util.*;

public class Solution1923_LongestCommonSubpath_Approach3 {
    private static final long MOD = (long) 1e11 + 3;
    private static final long BASE = 100003;
    private long[] power;

    public int longestCommonSubpath(int n, int[][] paths) {
        // Find the minimum length among all paths
        int minLen = Integer.MAX_VALUE;
        for (int[] path : paths) {
            minLen = Math.min(minLen, path.length);
        }

        // Precompute powers of BASE up to minLen
        power = new long[minLen + 1];
        power[0] = 1;
        for (int i = 1; i <= minLen; i++) {
            power[i] = mulmod(power[i - 1], BASE, MOD);
        }

        // Binary search for the maximum common subpath length
        int left = 0, right = minLen;
        int result = 0;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (hasCommonSubpath(paths, mid)) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    private boolean hasCommonSubpath(int[][] paths, int len) {
        if (len == 0) return true;

        // Map to store hash frequencies
        Map<Long, Integer> hashFreq = new HashMap<>();

        for (int[] path : paths) {
            if (path.length < len) return false;

            // Compute rolling hash for all subpaths of length `len`
            Set<Long> seenHashes = new HashSet<>();
            long hash = 0;

            // Compute initial hash
            for (int i = 0; i < len; i++) {
                hash = (hash + mulmod(power[len - i], path[i] + 1, MOD)) % MOD;
            }
            seenHashes.add(hash);

            // Slide window to compute subsequent hashes
            for (int i = len; i < path.length; i++) {
                hash = (hash - mulmod(power[len], path[i - len] + 1, MOD) + MOD) % MOD;
                hash = mulmod(hash, BASE, MOD);
                hash = (hash + mulmod(power[1], path[i] + 1, MOD)) % MOD;
                seenHashes.add(hash);
            }

            // Update hash frequencies
            for (long h : seenHashes) {
                hashFreq.put(h, hashFreq.getOrDefault(h, 0) + 1);
                if (hashFreq.get(h) == paths.length) {
                    return true;
                }
            }
        }
        return false;
    }

    private long mulmod(long a, long b, long mod) {
        return ((a % mod) * (b % mod)) % mod;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1923_LongestCommonSubpath_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1923_longest_common_subpath/java/Solution1923_LongestCommonSubpath_Approach1Test.java)
- [`Solution1923_LongestCommonSubpath_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1923_longest_common_subpath/java/Solution1923_LongestCommonSubpath_Approach2Test.java)
- [`Solution1923_LongestCommonSubpath_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1923_longest_common_subpath/java/Solution1923_LongestCommonSubpath_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
