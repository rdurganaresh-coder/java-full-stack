<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3234 — Count the Number of Substrings With Dominant Ones

### *Strings · String, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3234** | 🟡 Medium | String, Enumeration | [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1.java`](./Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1.java) · [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2.java`](./Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2.java) · [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3.java`](./Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-substrings-with-dominant-ones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `s`.

Return the number of substrings with **dominant** ones.

A string has **dominant** ones if the number of ones in the string is **greater than or equal to** the **square** of the number of zeros in the string.

**Example 1:**

**Input:** s = "00011"

**Output:** 5

**Explanation:**

The substrings with dominant ones are shown in the table below.

i | j | s[i..j] | Number of Zeros | Number of Ones  
---|---|---|---|---  
3 | 3 | 1 | 0 | 1  
4 | 4 | 1 | 0 | 1  
2 | 3 | 01 | 1 | 1  
3 | 4 | 11 | 0 | 2  
2 | 4 | 011 | 1 | 2  
  
**Example 2:**

**Input:** s = "101101"

**Output:** 16

**Explanation:**

The substrings with **non-dominant** ones are shown in the table below.

Since there are 21 substrings total and 5 of them have non-dominant ones, it follows that there are 16 substrings with dominant ones.

i | j | s[i..j] | Number of Zeros | Number of Ones  
---|---|---|---|---  
1 | 1 | 0 | 1 | 0  
4 | 4 | 0 | 1 | 0  
1 | 4 | 0110 | 2 | 2  
0 | 4 | 10110 | 2 | 3  
1 | 5 | 01101 | 2 | 3  
  
**Constraints:**

  * `1 <= s.length <= 4 * 10^4`
  * `s` consists only of characters `'0'` and `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1.java`](./Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1.java)

```java
import java.util.*;

public class Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1 {

    public int numberOfSubstrings(String s) {
        int n = s.length();
        int[] pre = new int[n + 1];
        pre[0] = -1;
        for (int i = 0; i < n; i++) {
            if (i == 0 || (i > 0 && s.charAt(i - 1) == '0')) {
                pre[i + 1] = i;
            } else {
                pre[i + 1] = pre[i];
            }
        }
        int res = 0;
        for (int i = 1; i <= n; i++) {
            int cnt0 = s.charAt(i - 1) == '0' ? 1 : 0;
            int j = i;
            while (j > 0 && cnt0 * cnt0 <= n) {
                int cnt1 = (i - pre[j]) - cnt0;
                if (cnt0 * cnt0 <= cnt1) {
                    res += Math.min(j - pre[j], cnt1 - cnt0 * cnt0 + 1);
                }
                j = pre[j];
                cnt0++;
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Prefix Sum + Sqrt Decomposition | [Python / C++ / Java] — [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2.java`](./Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2.java)

#### 📝 Explanation

*How do you count substrings where*
$$ones≥(zeros)^2?$$
At first glance, the problem looks harmless.

A binary string.
A weird constraint.
A simple question:

**How many substrings satisfy it?**

But then reality hits you
`n` can be **40,000**.

Brute force?
Nope.
O(n²)?
Death.
Even fancy prefix-sum sweeps die quietly.

This blog walks you through the **optimized** and **clean** solution  the one that actually fits in Python, passes all constraints and feels satisfying to write.

**The Core Insight**

Let’s understand the inequality:
$$ones≥(zeros)^2$$

If a substring has:

* **0 zeros** → always valid
* **1 zero** → needs ≥1 ones
* **2 zeros** → needs ≥4 ones
* **3 zeros** → needs ≥9 ones
* **4 zeros** → needs ≥16 ones

Zeros grow linearly.
But the requirement grows *quadratically*.

This means:

> Substrings with many zeros are extremely rare.

That’s our way in.

**Split the Problem Smartly**

We break the world into two cases:

**Case 1: Substrings with 0 zeros**

Easy: just count lengths of consecutive 1-blocks.

If a block has length L:

Substrings = L(L+1)/2

Simple. Fast.

**Case 2: Substrings with z zeros, where z ≥ 1**

We observe:

* Only z up to √n matter.
* Beyond that, z² becomes too large to satisfy.

So we let:

$$B = √n≈200
$$

And for each number of zeros z ∈ [1..B],
for each block of z consecutive zeros:

* Determine valid L-range
* Determine valid R-range
* Use **two pointers** to slide and count endpoints efficiently

This eliminates the expensive O(n²) enumerations.

**The Final Algorithm (O(n √n))**

1. Precompute prefix sums of ones.
2. Collect zero indices.
3. Count pure-one substrings.
4. For each zero-block, for each z ≤ √n:

   * Determine allowable L-range
   * Determine allowable R-range
   * Maintain a pointer r that **only moves forward**
   * For each L, shift r until ones(L, r) ≥ z²
   * Add (Rmax – r + 1)

Everything is monotonic → **No TLE** in Python.

**Final Code**

**Why This Solution Wins**

* **No nested brute loops**
* **No repeated binary search for each L**
* **No extra logs**
* **Every pointer moves only forward**
* **Clean mathematics + efficient code**
* **Passes Python constraints comfortably**
* **Memory O(n)**

This is the exact type of solution top contestants submit.

**Final Thoughts**

This problem looks impossible at first.
But like most elegant problems, it unlocks once you see the shape of it:

* Zero groups
* Square growth
* √n boundary
* Monotonic pointers

Once these ideas click, the solution feels… beautiful.

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-substrings-with-dominant-ones/solutions/7349218/)_

```java
import java.util.*;

public class Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2 {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        int[] pref = new int[n + 1];
        for (int i = 0; i < n; i++)
            pref[i + 1] = pref[i] + (s.charAt(i) == '1' ? 1 : 0);

        List<Integer> Z = new ArrayList<>();
        for (int i = 0; i < n; i++)
            if (s.charAt(i) == '0') Z.add(i);
        int m = Z.size();

        long ans = 0;  

        int i = 0;
        while (i < n) {
            if (s.charAt(i) == '0') { i++; continue; }
            int j = i;
            while (j < n && s.charAt(j) == '1') j++;
            long len = j - i;
            ans += len * (len + 1) / 2;
            i = j;
        }

        int B = (int)Math.sqrt(n) + 2;

        for (int a = 0; a < m; a++) {
            int Lmin = (a == 0 ? 0 : Z.get(a - 1) + 1), Lmax = Z.get(a);
            if (Lmin > Lmax) continue;

            for (int z = 1; z <= B; z++) {
                int b = a + z - 1;
                if (b >= m) break;

                int Rmin = Z.get(b), Rmax = (b + 1 < m ? Z.get(b + 1) - 1 : n - 1);
                if (Rmin > Rmax) continue;

                int need = z * z, r = Rmin;

                for (int l = Lmin; l <= Lmax; l++) {
                    if (pref[Rmax + 1] - pref[l] < need) continue;
                    while (r <= Rmax && pref[r + 1] - pref[l] < need) r++;
                    if (r > Rmax) break;
                    ans += (Rmax - r + 1);
                }
            }
        }

        return (int) ans;  
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3.java`](./Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We need to count all substrings in a binary string where the number of ones is greater than or equal to the square of the number of zeros. Instead of checking all possible substrings (which would be too slow), we use a clever approach that groups substrings by their zero positions.

**Key Insight:** The condition `ones >= zeros²` becomes very strict as zeros increase. For example, with 2 zeros we need at least 4 ones, with 3 zeros we need 9 ones, etc. This means we can stop early when zeros become too large.

---

The trick is to realize that we don't need to check substrings with too many zeros. If a substring already has 3 zeros and very few ones, adding more characters won't help - the squared term grows too fast.

The solution builds a "zero chain" - for each position, we remember where the previous zero was. Then for each possible substring end, we walk backwards through this chain of zeros, checking segments between consecutive zeros.

> Instead of checking all O(n²) substrings, we only check meaningful segments where the condition might be satisfied. For each substring end position, we look at segments ending there but starting at different zero positions.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Substrings with dominant ones: "1", "1", "01", "11", "011"
- **Answer:** 5

**💠 **Example 2**

**Analysis:**
- Total substrings: 21
- Substrings without dominant ones: 5
- **Answer:** 16

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZATION AND PREV_ZERO ARRAY</span>**

**What's happening:**
- `n = s.length()` → Get the string length
- `prev_zero = new int[n + 1]` → Create array to track zero positions (one extra for boundary)
- `prev_zero[0] = -1` → Mark that before string start, there's no zero
- `res = 0` → Initialize result counter

**The purpose:** `prev_zero[i]` will store the position of the last zero before index `i`. This creates a linked list of zero positions that we can traverse backwards.

---

**<span style="color:#1E90FF">STEP 2: BUILDING THE ZERO CHAIN</span>**

**What's happening:**
- `for (int i = 0; i < n; i++)` → Process each character position
- `if (i == 0 || s.charAt(i - 1) == '0')` → If at start or previous char was zero
- `prev_zero[i + 1] = i` → Record current position as last zero
- `else prev_zero[i + 1] = prev_zero[i]` → Carry forward previous zero position

**Example for "00011":**

**Why this works:** We're building a backward chain: `prev_zero[5] → 3 → 2 → 1 → 0 → -1`. This lets us efficiently find all zero positions before any given index.

---

**<span style="color:#1E90FF">STEP 3: PROCESSING SUBSTRINGS BY END POSITION</span>**

**What's happening:**
- `for (int end = 1; end <= n; end++)` → Consider each possible substring end
- `zero_count = ... ? 1 : 0` → Start counting zeros based on end character
- `current_pos = end` → Start walking backwards from end position

**The logic:** For each ending position, we'll walk backwards through zero positions, counting how many substrings ending here satisfy our condition.

---

**<span style="color:#1E90FF">STEP 4: WALKING THE ZERO CHAIN</span>**

**What's happening:**
- `while (current_pos > 0 && zero_count * zero_count <= n)` → Continue while we have zeros and condition is possible
- `segment_length = end - prev_zero[current_pos]` → Length from previous zero to end
- `one_count = segment_length - zero_count` → Calculate ones in this segment

**Early termination:** The loop stops when `zero_count² > n` because we'd need more ones than the string length, which is impossible.

---

**<span style="color:#1E90FF">STEP 5: CHECKING CONDITION AND COUNTING</span>**

**What's happening:**
- `if (zero_count * zero_count <= one_count)` → Check if condition is satisfied
- `max_valid_length = ... + 1` → How far we can shift start rightward while keeping condition true
- `available_length = ...` → Space between current and previous zero
- `res += Math.min(...)` → Add count of valid substrings in this segment

**The insight:** If a segment satisfies the condition, then all substrings starting between `prev_zero[current_pos] + 1` and `prev_zero[current_pos] + k` (where k is the minimum) also satisfy it.

---

**<span style="color:#1E90FF">STEP 6: MOVING TO PREVIOUS ZERO</span>**

**What's happening:**
- `current_pos = prev_zero[current_pos]` → Jump to previous zero in chain
- `zero_count++` → We're now considering one more zero

**The progression:** We're effectively moving leftward to the next earlier zero, expanding the segment we're considering to include more zeros.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-substrings-with-dominant-ones/solutions/7349870/)_

```java
import java.util.*;

public class Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3 {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        int[] prev_zero = new int[n + 1];
        prev_zero[0] = -1;
        int res = 0;

        for (int i = 0; i < n; i++) {
            if (i == 0 || s.charAt(i - 1) == '0') {
                prev_zero[i + 1] = i;
            } else {
                prev_zero[i + 1] = prev_zero[i];
            }
        }

        for (int end = 1; end <= n; end++) {
            int zero_count = s.charAt(end - 1) == '0' ? 1 : 0;
            int current_pos = end;

            while (current_pos > 0 && zero_count * zero_count <= n) {
                int segment_length = end - prev_zero[current_pos]; 
                int one_count = segment_length - zero_count;

                if (zero_count * zero_count <= one_count) {
                    int max_valid_length = one_count - zero_count * zero_count + 1;
                    int available_length = current_pos - prev_zero[current_pos];
                    res += Math.min(available_length, max_valid_length);
                }

                current_pos = prev_zero[current_pos];
                zero_count++;
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3234_count_the_number_of_substrings_with_dominant_ones/java/Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach1Test.java)
- [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3234_count_the_number_of_substrings_with_dominant_ones/java/Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach2Test.java)
- [`Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3234_count_the_number_of_substrings_with_dominant_ones/java/Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
