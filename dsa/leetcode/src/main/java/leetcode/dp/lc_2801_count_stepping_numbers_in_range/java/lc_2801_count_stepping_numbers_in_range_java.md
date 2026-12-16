<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2801 — Count Stepping Numbers in Range

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2801** | 🔴 Hard | String, Dynamic Programming | [`Solution2801_CountSteppingNumbersInRange_Approach1.java`](./Solution2801_CountSteppingNumbersInRange_Approach1.java) · [`Solution2801_CountSteppingNumbersInRange_Approach2.java`](./Solution2801_CountSteppingNumbersInRange_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-stepping-numbers-in-range/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two positive integers `low` and `high` represented as strings, find the count of **stepping numbers** in the inclusive range `[low, high]`.

A **stepping number** is an integer such that all of its adjacent digits have an absolute difference of **exactly** `1`.

Return _an integer denoting the count of stepping numbers in the inclusive range_ `[low, high]`_._

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Note:** A stepping number should not have a leading zero.

**Example 1:**
    
    
    **Input:** low = "1", high = "11"
    **Output:** 10
    **Explanation:** The stepping numbers in the range [1,11] are 1, 2, 3, 4, 5, 6, 7, 8, 9 and 10. There are a total of 10 stepping numbers in the range. Hence, the output is 10.

**Example 2:**
    
    
    **Input:** low = "90", high = "101"
    **Output:** 2
    **Explanation:** The stepping numbers in the range [90,101] are 98 and 101. There are a total of 2 stepping numbers in the range. Hence, the output is 2. 

**Constraints:**

  * `1 <= int(low) <= int(high) < 10^100`
  * `1 <= low.length, high.length <= 100`
  * `low` and `high` consist of only digits.
  * `low` and `high` don't have any leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: Digit DP | Java | Beginner-friendly — [`Solution2801_CountSteppingNumbersInRange_Approach1.java`](./Solution2801_CountSteppingNumbersInRange_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A stepping number is a number where every pair of adjacent digits differs by exactly 1.
Since the range can be extremely large, generating all numbers directly is impossible.
Instead, we use Digit DP to construct numbers digit by digit while ensuring:
the constructed number never exceeds the bound
adjacent digits differ by 1
leading zeros are handled correctly

To count numbers in a range [low, high], we compute:
count(high) - count(low - 1)

where count(x) gives the number of valid stepping numbers from 0 to x.

**Approach**

<!-- Describe your approach to solving the problem. -->
We use digit DP with memoization.

The DP state consists of:

(index, prevDigit, tight, leadingZero)

Where:

index → current digit position
prevDigit → previous chosen digit
tight → whether current prefix is equal to the bound
leadingZero → whether the number has started yet

At each position:

We try all possible digits from 0 to the allowed upper bound.
If the number has not started yet and digit is 0, we continue the leading zero state.
If this is the first non-zero digit, we start the number.
Otherwise, we only place digits satisfying:
abs(prevDigit - currentDigit) == 1

Memoization avoids recomputing states.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(n * 11 * 2 * 2 * 10)= O(n)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
     O(n * 11 * 2 * 2)

_Explanation source: [original post](https://leetcode.com/problems/count-stepping-numbers-in-range/solutions/8295680/)_

```java
import java.util.*;

public class Solution2801_CountSteppingNumbersInRange_Approach1 {
    static int [][][][] dp;
    static int mod = 1000000007;
    static int solve(String t , int index , boolean tight,int prev,boolean lz){
        if(index==t.length()) return lz?0:1;
        if( dp[index][tight?1:0][prev][lz?1:0]!=-1) return  dp[index][tight?1:0][prev][lz?1:0];
        int lb=0;
        int ub= tight?t.charAt(index)-'0':9;
        int ans=0;
        for(int i=0;i<=ub;i++){
            boolean ntight = tight && i==ub;
            if(lz & i==0) ans=(ans+solve(t,index+1,ntight,i,lz))%mod;
            else if(lz)ans=(ans+solve(t,index+1,ntight,i,false))%mod;
            else{
                if(Math.abs(prev-i)==1){
                    ans=(ans+solve(t,index+1,ntight,i,false))%mod;
                }
            }

        }
        return dp[index][tight?1:0][prev][lz?1:0]=ans;
    }
    static String minusOne(String s){

    char[] arr = s.toCharArray();

    int i = arr.length - 1;

    while(i >= 0){

        if(arr[i] > '0'){
            arr[i]--;
            break;
        }

        arr[i] = '9';
        i--;
    }

  
    int start = 0;

    while(start < arr.length - 1 && arr[start] == '0'){
        start++;
    }

    return new String(arr, start, arr.length - start);
}
    public int countSteppingNumbers(String low, String high) {
      
        dp= new int[101][2][10][2];
        for(int [][][] one : dp){
            for(int [][] two: one){
                for(int [] three : two) Arrays.fill(three,-1);
            }
        }
       int a = solve(high,0,true,0,true);
       for(int [][][] one : dp){
            for(int [][] two: one){
                for(int [] three : two) Arrays.fill(three,-1);
            }
        }
       int b= solve( minusOne(low),0,true,0,true);
       return (a - b + mod) % mod;
    }
}
```

### 💡 Approach 2: If you still don't Understand | Quit Leetcode |  — [`Solution2801_CountSteppingNumbersInRange_Approach2.java`](./Solution2801_CountSteppingNumbersInRange_Approach2.java)

#### 📝 Explanation

**Counting Stepping Numbers with Digit DP**

A **stepping number** has adjacent digits that differ by exactly 1.
Example: `1210`, `8987` are stepping; `1203`, `133` are not.

We want:

$$
\#\{x \in [\text{low},\text{high}] \mid \forall i\ge 1,\ |d_i-d_{i-1}|=1\} \pmod{10^9+7}.
$$

Because `low`/`high` can be long strings, we count by **digits** rather than enumerating numbers.

---

**1) High-level strategy (Digit DP over the bound)**

We compute:

* $F(N)$ = number of stepping numbers in $[0, N]$.
* Then the answer for $[low, high]$ is

  $$
  F(\text{high}) - F(\text{low}) + [\text{low is stepping}],
  $$

  and we take modulo $10^9+7$.

* `countSteppingNumbers(N)` returns $F(N)$.
* subtract $F(\text{low})$ (this counts numbers ≤ low but **excluding** low if tight is exact)
* add 1 if `low` itself is stepping (`check`).

---

**2) What the digit DP is counting**

Let `N` be a decimal string with length $\ell$.
We build numbers **from left to right** (most-significant to least) under two constraints:

1. **tight**: whether the prefix we’ve chosen is **still equal** to `N`’s prefix.

   * If `tight = 1`, the next digit can’t exceed `N[idx]`.
   * If `tight = 0`, we can use any digit `0..9`.

2. **leading zeros**: whether we haven’t started the real number yet (still placing `0`s on the left).

   * While `leadingZero = 1`, we may keep placing `0`s (not starting), or place a nonzero to start the number.
   * Once started (`leadingZero = 0`), the **stepping rule** applies:
     if last digit is `d`, the next digit must be `d-1` or `d+1`.

We define a DP state:

$$
f(\text{idx}, \text{tight}, \text{leadingZero}, \text{lastDigit})
$$

\= number of valid completions from position `idx` to the end of `N`, under the above rules.
For “no last digit yet” we use a sentinel `lastDigit = 10`.

---

**3) Base case**

At `idx == len`, we finished choosing all digits.
Return `1` **iff** we have already started the number (i.e., not all leading zeros).
Returning `0` when still leading zeros prevents counting the empty/zero-length number.

Mathematically:

$$
f(\ell,\,\_,\,\text{lead},\,\_) =
\begin{cases}
0 & \text{if lead} = 1,\\
1 & \text{if lead} = 0.
\end{cases}
$$

---

**4) Transition (how do we choose the next digit?)**

Let

$$
\text{limit} = \begin{cases}
\text{digit } N[\text{idx}] & \text{if tight}=1,\\
9 & \text{if tight}=0.
\end{cases}
$$

We enumerate the next digit $d \in \{0,\dots,\text{limit}\}$.
Then

$$
\text{nextTight} = ( \text{tight}=1 \ \wedge\ d = \text{limit} ) ? 1 : 0.
$$

Two branches:

**A) Still leading zeros (not started yet):**

* If $d=0$: we **stay** in leading zeros, last digit stays sentinel (10).
* If $d>0$: we **start** the number; last digit becomes $d$.

**B) Already started:**

* We can only place $d$ if $|d - \text{lastDigit}| = 1$.
* Then continue with `leadingZero=0`, `lastDigit=d`.

The memoization guard at the top ensures each state is computed once:

---

**5) The recurrence (compact math form)**

For brevity, write $F = f(idx, tight, lead, last)$. Then:

* If $idx = \ell$: $F = [\text{lead}=0]$.
* Else:

  $$
  F = \sum_{d=0}^{\text{limit}}
      \begin{cases}
        f(idx+1, \text{nextTight}, 1, 10) & \text{if lead=1 and } d=0,\\[4pt]
        f(idx+1, \text{nextTight}, 0, d) & \text{if lead=1 and } d>0,\\[4pt]
        f(idx+1, \text{nextTight}, 0, d) & \text{if lead=0 and } |d-last|=1,\\[4pt]
        0 & \text{otherwise.}
      \end{cases}
  $$

All additions are mod $10^9+7$.

---

**6) Why the range formula works**

Let

$$
F(N) = \#\{x \in [0,N] \mid x \text{ stepping}\}.
$$

Then

$$
\#\{x \in [\text{low},\text{high}]\} = F(\text{high}) - F(\text{low}) + [\text{low is stepping}].
$$

* $F(\text{high})$ counts everything up to `high`.
* $F(\text{low})$ counts everything up to `low` (excluding `low` itself in the DP path unless it’s added explicitly).
* If `low` is stepping, we add it back once.

The check is a simple linear pass:

---

**7) Dry run**

Let’s compute $F(N)$ for `N = "210"` (so length $\ell=3$) to show the mechanics.

* Start: `idx=0`, `tight=1`, `lead=1`, `last=10`.
  `limit = N[0] = 2`. We try `d=0,1,2`.

1. **d=0** (still leading zeros):

   * `nextTight = 0` (since 0 < limit 2),
   * recurse with `idx=1, tight=0, lead=1, last=10`.

2. **d=1** (start number):

   * `nextTight = 0` (1 < 2),
   * recurse with `idx=1, tight=0, lead=0, last=1`.

3. **d=2** (start number at the bound):

   * `nextTight = 1` (2 == 2),
   * recurse with `idx=1, tight=1, lead=0, last=2`.

Let’s expand branch (2), which is common and shows the stepping rule:

* State: `idx=1, tight=0, lead=0, last=1`.
  Now `limit = 9` (not tight). Valid next digits satisfy $|d-1|=1$ → `d ∈ {0,2}`.

  a) Choose `d=0`: `nextTight=0`, go to `idx=2, tight=0, lead=0, last=0`.
  At `idx=2`, valid next digits must satisfy $|d-0|=1$ → `d=1` only (since `tight=0`, limit 9).
  Then `idx=3` base case returns 1. So this yields the number `1 0 1` (= 101), which is stepping.

  b) Choose `d=2`: `nextTight=0`, go to `idx=2, tight=0, lead=0, last=2`.
  Now valid next digits satisfy $|d-2|=1$ → `d ∈ {1,3}`.

  * `d=1` gives `1 2 1` (=121), stepping.
  * `d=3` gives `1 2 3` (=123), stepping.

You can similarly expand the other branches. The DP will memoize repeated subcalls (e.g., many `idx=2, tight=0, lead=0, last=1` instances).

**Key observation:** the DP never enumerates more than $O(\ell \cdot 2 \cdot 2 \cdot 11)$ states, even though the numeric range up to `N` may be huge.

---

**8) Correctness (why this counts exactly the intended numbers)**

* **Stepping condition enforcement:** After the first nonzero digit, we **only** transition to digits whose absolute difference from the previous is 1. No other paths contribute.
* **Boundedness:** The `tight` flag guarantees we never exceed `N` at any prefix; once we go smaller, we’re free for the remaining digits.
* **No spurious “empty” number:** The base case returns 0 if we never left leading zeros.
* **All lengths covered:** Leading zeros allow numbers shorter than $\ell$ to be represented (e.g., `00057` means `57`). Once we start (nonzero), all subsequent positions are real digits.

Thus the DP is both **sound** (counts only valid numbers) and **complete** (counts all valid numbers ≤ `N`).

---

**9) Complexity**

Let $\ell = \text{number of digits of } N$.

* **States:** $(\ell+1) \times 2 \times 2 \times 11 \approx 44\ell$.
* **Per state work:** iterate `d = 0..limit`, at most 10 iterations.

So

$$
\text{Time} = O(10 \cdot 44\ell) = O(\ell), \quad
\text{Space} = O(44\ell) = O(\ell).
$$

This is why digit DP scales effortlessly to very large `N`.

---

**10) Full code**

---

**11) Common pitfalls**

* **Counting the empty number (all zeros)** — avoided by the base case returning 0 if `leadingZero=1`.
* **Dropping shorter lengths** — handled naturally by leading zeros.
* **Double counting `low`** — avoided by the `F(high) - F(low) + [low stepping]` pattern.
* **Overflow** — every addition is modulo $10^9 + 7$.
* **State explosion** — only 44·len states; memoization prevents recomputation.

---

_Explanation source: [original post](https://leetcode.com/problems/count-stepping-numbers-in-range/solutions/7109257/)_

```java
import java.util.*;

public class Solution2801_CountSteppingNumbersInRange_Approach2 {
    public int countSteppingNumbers(String low, String high) {
        int ans = 0;
        if (check(low.toCharArray())) ans++;  // add back 'low' if it is stepping
        return ((ans + countSteppingNumbers(high)) % mod 
               + (mod - countSteppingNumbers(low))) % mod;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2801_CountSteppingNumbersInRange_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2801_count_stepping_numbers_in_range/java/Solution2801_CountSteppingNumbersInRange_Approach1Test.java)
- [`Solution2801_CountSteppingNumbersInRange_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2801_count_stepping_numbers_in_range/java/Solution2801_CountSteppingNumbersInRange_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
