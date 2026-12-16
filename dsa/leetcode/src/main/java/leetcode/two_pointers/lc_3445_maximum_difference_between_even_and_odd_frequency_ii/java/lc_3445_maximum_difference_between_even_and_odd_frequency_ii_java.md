<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3445 — Maximum Difference Between Even and Odd Frequency II

### *Sliding Window & Two Pointers · String, Sliding Window, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3445** | 🔴 Hard | String, Sliding Window, Enumeration, Prefix Sum | [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1.java`](./Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1.java) · [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2.java`](./Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2.java) · [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3.java`](./Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1.java`](./Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1.java)

```java
import java.util.*;

public class Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1 {

    public int maxDifference(String s, int k) {
        int n = s.length();
        int ans = Integer.MIN_VALUE;
        for (char a = '0'; a <= '4'; ++a) {
            for (char b = '0'; b <= '4'; ++b) {
                if (a == b) {
                    continue;
                }
                int[] best = new int[4];
                Arrays.fill(best, Integer.MAX_VALUE);
                int cnt_a = 0, cnt_b = 0;
                int prev_a = 0, prev_b = 0;
                int left = -1;

                for (int right = 0; right < n; ++right) {
                    cnt_a += (s.charAt(right) == a) ? 1 : 0;
                    cnt_b += (s.charAt(right) == b) ? 1 : 0;

                    while (right - left >= k && cnt_b - prev_b >= 2) {
                        int left_status = getStatus(prev_a, prev_b);
                        best[left_status] = Math.min(
                            best[left_status],
                            prev_a - prev_b
                        );
                        ++left;
                        prev_a += (s.charAt(left) == a) ? 1 : 0;
                        prev_b += (s.charAt(left) == b) ? 1 : 0;
                    }

                    int right_status = getStatus(cnt_a, cnt_b);
                    if (best[right_status ^ 0b10] != Integer.MAX_VALUE) {
                        ans = Math.max(
                            ans,
                            cnt_a - cnt_b - best[right_status ^ 0b10]
                        );
                    }
                }
            }
        }
        return ans;
    }

    private int getStatus(int cnt_a, int cnt_b) {
        return ((cnt_a & 1) << 1) | (cnt_b & 1);
    }
}
```

### 💡 Approach 2: Easy to understand explanation for editorial solution — [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2.java`](./Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2.java)

#### 📝 Explanation

The core idea is to reframe the problem from finding a substring to finding two points in the string (a start and an end) that satisfy certain conditions. By iterating through all possible characters for a and b, the problem simplifies to: for a fixed a and b, find the maximum difference.

The solution uses a combination of prefix sums, bitmasking for states, and a sliding window/two-pointer approach to solve the problem efficiently for each pair of characters (a, b).

1. Brute-Force Character Selection

The problem is to find the max difference for some pair of characters a and b. Since the set of possible characters is very small ('0' to '4'), we can simply test every possible combination. We use a nested loop to iterate through all 20 pairs where a is not equal to b. The final answer will be the maximum value found across all these pairs.

2. Using Prefix Sums to Find Substring Frequencies

The frequency of a character in a substring `s[i...j]` can be calculated using prefix sums. Let `count(char, j)` be the number of times char appears in the prefix `s[0...j]`.

    freq[a] in s[i...j] = count(a, j) - count(a, i-1)
    freq[b] in s[i...j] = count(b, j) - count(b, i-1)

The value we want to maximize is `freq[a] - freq[b]`. Let's rewrite this:

    (count(a, j) - count(a, i-1)) - (count(b, j) - count(b, i-1))

Rearranging this gives us a crucial insight:

    (count(a, j) - count(b, j)) - (count(a, i-1) - count(b, i-1))

This means for a given substring ending at j, to maximize the total difference, we need to find a starting point i-1 that minimizes the term `count(a, i-1) - count(b, i-1)` while still satisfying the problem's parity conditions.

3. Using Bitmasks to Handle Parity (Odd/Even) Conditions

The problem has strict rules about the parity of frequencies: freq[a] must be odd, and freq[b] must be even.

The parity of a difference depends on the parity of the numbers being subtracted:

    odd - even = odd
    even - odd = odd
    odd - odd = even
    even - even = even

So, for freq[a] to be odd, the parities of `count(a, j)` and `count(a, i-1)` must be different. For freq[b] to be even, the parities of `count(b, j)` and `count(b, i-1)` must be the same.

We can represent the parity of the two prefix counts (count(a), count(b)) as a 2-bit state:

    Bit 1: count(a) % 2 (1 for odd, 0 for even)
    Bit 0: count(b) % 2 (1 for odd, 0 for even)

This gives us 4 possible states for any prefix:

    00 (Decimal 0): count(a) is even, count(b) is even.
    01 (Decimal 1): count(a) is even, count(b) is odd.
    10 (Decimal 2): count(a) is odd, count(b) is even.
    11 (Decimal 3): count(a) is odd, count(b) is odd.

Our target substring must have the state 10 (`freq[a]` odd, `freq[b]` even).

The state of a substring is the XOR of the states of its endpoint prefixes. Why? Let's say the 2 endpoints are `i` and `j` and so the prefix states are `state_i` and `state_j`. Let's consider bit 0 which is `count(b)`:

    bit 0 state_i     bit 0 state_j     XOR      b's parity in s[i, j]
         0                 0             0        even - even = even = 0
         0                 1             1        odd - even = odd = 1
         1                 0             1        even - odd = odd = 1
         1                 1             0        odd - odd = even = 0

You can see the XOR will give the correct parity of b in `s[i, j]` when we XOR bit 0 of the 2 states.
Similarly, it will also give the correct parity of a in `s[i, j]` when we XOR bit 1 of the 2 states. Therefore the state of the whole substring is the XOR of the states of the 2 endpoint prefixes.

If `state_j` is the state for prefix `s[0, j]` and `state_{i-1}` is for prefix `s[0, i-1]`, then:

    target_state = state_j ⊕ state_{i-1}
    10 = state_j ⊕ state_{i-1}
    Therefore, state_{i-1} = state_j ⊕ 10.

This tells us: for a prefix ending at j with state `state_j`, we must find a previous prefix ending at i-1 that had the state `state_j ⊕ 10`.

4. The best Array and the Two-Pointer Logic

This is where all the pieces come together. We iterate through the string with a right pointer, representing the end of our potential substring.

 - `right`: The main iterator, moving from 0 to n-1. It defines the prefix `s[0...right]`.
 - `left`: A second pointer that trails behind. It defines the prefix `s[0...left]` that we consider as a potential starting point (specifically, left+1 is the start of the substring).
 - `best[4]`: An array to store the minimum value of `prev_a - prev_b` seen so far for each of the 4 possible parity states. `best[status]` holds this minimum value for all prefixes `s[0...left]` that have the state status.

The process for each `right`:

 - Advance right: Move right one step, and update the prefix counts `cnt_a` and `cnt_b` for the prefix `s[0...right]`.
 - Update best array: Before calculating an answer, we potentially advance the `left` pointer. The while loop updates the `best` array. It processes prefixes ending at `left` only when they are valid candidates to start a substring (i.e., `right - left >= k`). For each such `left`, we calculate its state (`left_status`) and update `best[left_status]` with the minimum `prev_a - prev_b` seen.
 - Calculate Answer:
     - Get the state for the current prefix `s[0...right]`, let's call it `right_status`.
     - Find the required state for the starting prefix: `required_status = right_status ⊕ 0b10`.
     - Look up `best[required_status]`. This gives us the minimum `prev_a - prev_b` for a valid starting prefix that satisfies the parity rules.
     - The potential answer for this `right` is `(cnt_a - cnt_b) - best[required_status]`.
     - We update our global maximum ans with this value.

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-ii/solutions/6831146/)_

```java
import java.util.*;

public class Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2 {

    public int maxDifference(String s, int k) {
        int n = s.length();
        // Initialize answer to a very small number.
        int ans = Integer.MIN_VALUE;

        // Step 1: Iterate through all possible pairs of distinct characters (a, b).
        for (char a = '0'; a <= '4'; ++a) {
            for (char b = '0'; b <= '4'; ++b) {
                if (a == b) {
                    continue;
                }

                // --- Start of logic for a single (a, b) pair ---

                // best[status] stores the minimum (prev_a - prev_b) for a prefix
                // with the parity state 'status'. Initialize with a large value.
                int[] best = new int[4];
                Arrays.fill(best, Integer.MAX_VALUE);

                // cnt_a, cnt_b: Prefix counts for the 'right' pointer (s[0...right]).
                int cnt_a = 0, cnt_b = 0;
                // prev_a, prev_b: Prefix counts for the 'left' pointer (s[0...left]).
                int prev_a = 0, prev_b = 0;
                // 'left' tracks the end of the prefix we are recording in the 'best' array.
                int left = -1;

                // The main loop iterating through the string with the 'right' pointer.
                for (int right = 0; right < n; ++right) {
                    // Update prefix counts for the current 'right' position.
                    cnt_a += (s.charAt(right) == a) ? 1 : 0;
                    cnt_b += (s.charAt(right) == b) ? 1 : 0;

                    // This loop updates the 'best' array. It advances the 'left' pointer
                    // and records the state of the prefix ending at 'left'.
                    // The conditions ensure that any substring starting at 'left + 1'
                    // will have a length of at least 'k'.
                    // Also, `cnt_b - prev_b >= 2` since b appears an even number of times in the substring,
                    // but zero occurrences must be excluded (and 1 must also be excluded since it's odd, obviously)
                    while (right - left >= k && cnt_b - prev_b >= 2) {
                        // Get the parity state for the prefix ending at 'left'.
                        int left_status = getStatus(prev_a, prev_b);

                        // Update the 'best' array with the minimum value of (prev_a - prev_b)
                        // for this specific state.
                        best[left_status] = Math.min(
                                best[left_status],
                                prev_a - prev_b
                        );

                        // Advance the left pointer and its corresponding prefix counts.
                        ++left;
                        prev_a += (s.charAt(left) == a) ? 1 : 0;
                        prev_b += (s.charAt(left) == b) ? 1 : 0;
                    }

                    // Now, calculate the potential answer for the current 'right' pointer.
                    // 1. Get the parity state for the prefix ending at 'right'.
                    int right_status = getStatus(cnt_a, cnt_b);

                    // 2. Determine the required state for the start-prefix.
                    // We need `left_status = right_status XOR 10` (binary).
                    int required_status = right_status ^ 0b10;

                    // 3. If we have seen a valid starting prefix with the required state...
                    if (best[required_status] != Integer.MAX_VALUE) {
                        // Calculate the difference: (cnt_a-cnt_b) - min(prev_a-prev_b).
                        // This maximizes the expression.
                        ans = Math.max(
                                ans,
                                cnt_a - cnt_b - best[required_status]
                        );
                    }
                }
            }
        }
        return ans;
    }

    /**
     * Helper function to calculate the 2-bit parity state.
     * Bit 1: parity of cnt_a. Bit 0: parity of cnt_b.
     */
    private int getStatus(int cnt_a, int cnt_b) {
        // (cnt_a & 1) is 1 if cnt_a is odd, 0 if even.
        // << 1 shifts it to the second bit position.
        // | (cnt_b & 1) puts the parity of cnt_b in the first bit position.
        return ((cnt_a & 1) << 1) | (cnt_b & 1);
    }
}
```

### 💡 Approach 3: ✔️ Easiest Solution & Detail Explanation ✔️ | 🌟 O(N) 🌟 | 🔥 DP + Sliding Window + Prefix Sum🔥 — [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3.java`](./Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3.java)

#### 📝 Explanation

---

---

---

**💡 Intuition**

We’re given a `string` of `digits` from `0` to `4` and asked to find the **maximum difference between the frequency of two digits** `a` and `b` in any substring of at **least length** `k`, such that the **frequency** of `a` is `odd` and the **frequency** of `b` is `even`. Since we only have `5` possible **digits**, we can try **all pairs** `a, b` where `a != b`. For each such **pair**, we scan the `string` while **tracking how many times** each `digit` has appeared up to every **point** using **prefix sums**. To quickly find substrings that meet our **conditions** `odd-even` `parity` `length ≥ k`, we use a **sliding window and a lookup table that tracks the best past frequencies using modulo** `2` logic. This allows us to **efficiently calculate the difference for valid substrings in constant time while scanning**.

**📜🔢 Approach**

`Step 1` **Loop Over All Digit Pairs (a, b)**

- Digits range from `0` to `4` → total `5` **digits**
- For each pair `a, b`
    - where `a != b` **total 20 pairs**:
    - We will check all **substrings** to find max `freq[a] - freq[b]` **satisfying conditions**

`Step 2` **Build Prefix Sum Arrays**

- For a fixed `a, b`:
    - Create `s1[i]`: number of times digit `a` appears in `s[0..i-1]`
    - Create `s2[i]`: number of times digit `b` appears in `s[0..i-1]`
- This allows `O(1)` range `frequency` lookup for any substring.

`Step 3` **Initialize Lookup Table g**

- Create a `2 x 2` matrix `g[pa][pb]` track **max value** of `s2[j] - s1[j]`:
    - `pa = parity of freq[a]` at position `j` 0 = `even`, 1 = `odd`
    - `pb = parity of freq[b]` at position `j`
- This lets us know the best **previous prefix** `j` such that:
    - `freq[a]` in `prefix` is of opposite `parity` to current `freq[a]`
    - `freq[b]` has same `parity`
- This helps satisfying the condition in `freq[a]` to be `odd` and `freq[b]` `even`

`Step 4` **Slide Window Through the String**

- Use a **sliding window approach with two pointers**:
    - Pointer `i`: **current end of window**
    - Pointer `j`: start of window we maintain `i - j >= k`
- For every `i` from `k to n`:
    - While `i - j >= k` and **substring contains** both `a` and `b`:
        - Compute `pa = s1[j] % 2`
        - Compute `pb = s2[j] % 2`
        - Update `g[pa][pb] = max(g[pa][pb], s2[j] - s1[j])`
        - Slide `j++`

`Step 5` **Check Valid Substrings and Update Answer**

- For current `i`, compute:
    - `pa = s1[i] % 2`
    - `pb = s2[i] % 2 `
- To make `freq[a]` `odd` and `freq[b]` `even`:
    - We need a previous state where `freq[a]` was of **opposite parity** `1 - pa`
    - And `freq[b]` had same **parity**

`Step 6` **Return Result**

- After checking all `a, b` **pairs**
    - If no **valid substring found**
        - return `-1`
    - Else
        - return **maximum difference found**

**⏳📊 Complexity**

- Time complexity  : $$O(N)$$
- Space complexity : $$O(N)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-ii/solutions/6831340/)_

```java
import java.util.*;

public class Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3 
{
    public int maxDifference(String s, int k) 
    {
        int n = s.length();
        int ans = Integer.MIN_VALUE;

        // Step 1: Try all pairs of digits a != b
        for (int a = 0; a <= 4; ++a) 
        {
            for (int b = 0; b <= 4; ++b) 
            {
                if (a == b)
                {
                    continue;
                } 

                // Step 2: Prefix sums of counts of a and b
                int[] s1 = new int[n + 1];
                int[] s2 = new int[n + 1];
                for (int i = 1; i <= n; ++i) 
                {
                    s1[i] = s1[i - 1] + (s.charAt(i - 1) - '0' == a ? 1 : 0);
                    s2[i] = s2[i - 1] + (s.charAt(i - 1) - '0' == b ? 1 : 0);
                }

                // Step 3: g[pa][pb] stores max (s2[j] - s1[j]) for each parity
                int[][] g = new int[2][2];
                for (int i = 0; i < 2; i++)
                {
                    Arrays.fill(g[i], Integer.MIN_VALUE);
                } 

                int j = 0;

                // Step 4: Scan from position k
                for (int i = k; i <= n; i++) 
                {
                    while (i - j >= k && s1[i] > s1[j] && s2[i] > s2[j]) 
                    {
                        int pa = s1[j] % 2;
                        int pb = s2[j] % 2;
                        g[pa][pb] = Math.max(g[pa][pb], s2[j] - s1[j]);
                        j++;
                    }

                    int pa = s1[i] % 2;
                    int pb = s2[i] % 2;
                    int best = g[1 - pa][pb];
                    if (best != Integer.MIN_VALUE) 
                    {
                        ans = Math.max(ans, (s1[i] - s2[i]) + best);
                    }
                }
            }
        }

        return ans == Integer.MIN_VALUE ? -1 : ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3445_maximum_difference_between_even_and_odd_frequency_ii/java/Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach1Test.java)
- [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3445_maximum_difference_between_even_and_odd_frequency_ii/java/Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach2Test.java)
- [`Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3445_maximum_difference_between_even_and_odd_frequency_ii/java/Solution3445_MaximumDifferenceBetweenEvenAndOddFrequencyIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
