<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3483 — Unique 3-Digit Even Numbers

### *Arrays, Hashing & Greedy · Array, Hash Table, Recursion, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3483** | 🟢 Easy | Array, Hash Table, Recursion, Enumeration | [`Solution3483_Unique3DigitEvenNumbers_Approach1.java`](./Solution3483_Unique3DigitEvenNumbers_Approach1.java) · [`Solution3483_Unique3DigitEvenNumbers_Approach2.java`](./Solution3483_Unique3DigitEvenNumbers_Approach2.java) · [`Solution3483_Unique3DigitEvenNumbers_Approach3.java`](./Solution3483_Unique3DigitEvenNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/unique-3-digit-even-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of digits called `digits`. Your task is to determine the number of **distinct** three-digit even numbers that can be formed using these digits.

**Note** : Each _copy_ of a digit can only be used **once per number** , and there may **not** be leading zeros.

**Example 1:**

**Input:** digits = [1,2,3,4]

**Output:** 12

**Explanation:** The 12 distinct 3-digit even numbers that can be formed are 124, 132, 134, 142, 214, 234, 312, 314, 324, 342, 412, and 432. Note that 222 cannot be formed because there is only 1 copy of the digit 2.

**Example 2:**

**Input:** digits = [0,2,2]

**Output:** 2

**Explanation:** The only 3-digit even numbers that can be formed are 202 and 220. Note that the digit 2 can be used twice because it appears twice in the array.

**Example 3:**

**Input:** digits = [6,6,6]

**Output:** 1

**Explanation:** Only 666 can be formed.

**Example 4:**

**Input:** digits = [1,3,5]

**Output:** 0

**Explanation:** No even 3-digit numbers can be formed.

**Constraints:**

  * `3 <= digits.length <= 10`
  * `0 <= digits[i] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3483_Unique3DigitEvenNumbers_Approach1.java`](./Solution3483_Unique3DigitEvenNumbers_Approach1.java)

```java
import java.util.*;

public class Solution3483_Unique3DigitEvenNumbers_Approach1 {

    public int totalNumbers(int[] digits) {
        int n = digits.length;
        boolean[] vis = new boolean[1000];
        int ans = 0;

        for (int i = 0; i < n; ++i) {
            if (digits[i] == 0) {
                continue;
            }
            for (int j = 0; j < n; ++j) {
                if (j == i) {
                    continue;
                }
                for (int k = 0; k < n; ++k) {
                    if (k == i || k == j || digits[k] % 2 != 0) {
                        continue;
                    }
                    int x = digits[i] * 100 + digits[j] * 10 + digits[k];
                    if (!vis[x]) {
                        vis[x] = true;
                        ++ans;
                    }
                }
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: ᯓ★ 100% Beats ⚡︎ O(1) Space • 2 Approach with Visuals ★ Less Theory • Pookie POTD! ✈︎ — [`Solution3483_Unique3DigitEvenNumbers_Approach2.java`](./Solution3483_Unique3DigitEvenNumbers_Approach2.java)

#### 📝 Explanation

***The best preparation for tomorrow is doing your best today!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

We need to form a **three-digit even number**.

So every valid number must follow these rules:

Also, **every digit copy can only be used once**.

Since `digits.length <= 10`, trying all possible choices is completely fine  we don't need anything clever to stay fast.

**⧉ Approach With Visualization!**

**Approach 1 : Try Every Index Combination**

**Step 1 : The Idea**

Choose three **positions** in the array:

We must ensure all three indexes are different:

This guarantees each copy of a digit is used at most once.

**Step 2 : Build the Number**

We only accept the number if:

**Step 3 : Why We Need a Set**

Because different index combinations may create the **same number**, we store every valid number in a set so duplicates are automatically removed.

---

**Approach 2 : Frequency Array**

**Step 1 : The Main Idea**

Instead of selecting *indexes*, count how many **copies** of every digit are available.

Now we build the number digit by digit hundreds, then tens, then units (only trying even values: 0, 2, 4, 6, 8) directly from this frequency table.

**Step 2 : Use and Restore**

Whenever we use a digit, decrease its count:

After we finish exploring that choice, restore it before moving to the next candidate:

This "use then restore" pattern (backtracking) allows a digit to be reused across different combinations, but never lets us use **more copies than actually exist** at the same time.

**Why We Don't Need a Set Here**

In this approach, we choose actual **digit values**  hundreds digit, tens digit, units digit  directly, and the frequency array prevents us from ever using a copy that isn't actually available.

Therefore, every valid three-digit number is counted **exactly once**, with no duplicates possible, and no set needed.

---
**Approach 1: Try Every Index Combination**

**Approach 2: Frequency Array**

---

**ᯓ★ Complexity**

**Approach 1 : Try Every Index Combination**

Since `n <= 10`, this is easily fast enough.

**Approach 2 : Frequency Array**

**Approach 2 is cleaner and more efficient!**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/unique-3-digit-even-numbers/solutions/8514863/)_

```java
import java.util.*;

public class Solution3483_Unique3DigitEvenNumbers_Approach2 {
    public int totalNumbers(int[] digits) {
        Set<Integer> seen = new HashSet<>();
        int n = digits.length;

        for (int h = 0; h < n; h++) {
            if (digits[h] == 0) continue;

            for (int t = 0; t < n; t++) {
                if (t == h) continue;

                for (int u = 0; u < n; u++) {
                    if (u == h || u == t) continue;

                    if (digits[u] % 2 != 0) continue;

                    int num = digits[h] * 100 + digits[t] * 10 + digits[u];
                    seen.add(num);
                }
            }
        }

        return seen.size();
    }
}
```

### 💡 Approach 3: Mathematical Solution | Permutation | Detailed Explanation | C++ | Java | 100% beat Runtime & Memory — [`Solution3483_Unique3DigitEvenNumbers_Approach3.java`](./Solution3483_Unique3DigitEvenNumbers_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to count the number of distinct three-digit even numbers that can be formed from a given array of digits, taking into account that each copy of a digit is used at most once per number.
The idea is to break down the counting into cases based on how many digits in the three-digit number are identical:

- **Case 1:** All digits are unique.
- **Case 2:** Two digits are the same and one is different.
- **Case 3:** All three digits are the same (only possible when the chosen digit appears at least 3 times).

Because the number must be even, the last digit must be even (including zero). Additionally, no number can have a leading zero. By applying basics of permutations in these distinct cases, we can count total number of three-digit numbers and can handle the restrictions due to digit frequencies.

**Approach**

<!-- Describe your approach to solving the problem. -->
**1. Variables Used**

- Create an array `freq` to store the frequency of each digit (0–9) in the input array.
- Calculate helper values:
  - `zero`: whether zero exists (affecting the leading digit constraint).
  - `even`: the number of distinct even digits available including zero as well.
  - `all`: the number of distinct digits available.
**2. Algorithm Used**

- ### Case 1 – All Digits Are Unique:
  **Goal:** Choose 3 different digits such that the final number is even and the first digit is non-zero.
**1. Units (Last) Digit Selection**

  - Must be an even digit.
  - There are `even` choices for the units digit.
**2. Tens (Second) Digit Selection**

  - Can be any digit.
  - There are `all-1`(1 space is occupied by units place) choices for the tens digit.
**3. Hundreds (First) Digit Selection assuming 0 can be used**

  - Can be any digit.
  - There are `all-2`(2 spaces are occupied by units and tens place) choices for the hundreds digit.

**Total three-digit even numbers that can be started with 0**

      count += even * (all-1) * (all-2)
**4. Subtracting even numbers if they start with 0**

  - Check if 0 exists in input.
  - If yes, then `count` also includes even numbers starting with zero which must be eliminated.
  - Fixing 0 at hundreds place we can use
    - `even-1`(0 is used at hundreds place) digits at unit place.
    - `all-2`(2 spaces are occupied by units and tens place) digits at tens place.
**Subtracting even numbers if starting with 0**

      count -= (even-1) * (all-2)

- ### Case 2 – Two Digits Are the Same, One is Different:
  **Goal:** Form numbers where one digit is repeated exactly twice and the other digit is distinct.
For each digit i with frequency at least 2 can be repeated twice:
**1. When the repeated digit is 0**

    - 0 cannot be appeared at hundreds place.
    - Thus, it has to be palced at ones and tens palce, creating `all-1` (Excluding 0 itself) choices for hundreds place.
    - Ex - 100, 200, 300, 400, 500, 600, 700, 800, 900

          count += (all-1)

**2. When the repeated digit is odd**

    - Odd digit cannot be appeared at units place.
    - Thus, it has to be palced at tens and hundreds palce, creating `even` choices for units place.
    - Ex - 112, 114, 116, 118

          count += even
**3. When the repeated digit is even except 0**

    - Even digits can be appeared at any place.
    - Thus we have 2 more cases for distinct numbers:
      - **Distinct number is even:** It can appear at any position except 0 (not allowed at hundreds palce)

            count += 3*(even-1)-zero
      - **Distinct number is odd:** It can appear at 2 positions (not allowed at units palce)

            count += 2*(all-even)

- ### Case 3 – All Three Digits Are the Same:
  **Goal:** Count numbers where all three digits are the same.
  - This is only possible for **even** digits i that appear at least three times.
  - For each even digit i with frequency ≥3, add 1 to the count.
  - Ex - 222, 444, 666, 888

This breakdown allows you to count each valid number while correctly handling the restrictions from digit frequency, no leading zero, and the requirement for the number to be even.

**Complexity**

Let D be the number of digits (with $$3<=D<=10$$).
  - ### Time complexity:
    - Counting frequencies takes O(10) since we process each of the 10 possible digits.
    - The loops over digits (0–9) are constant-time loops (10 iterations each) because the domain of digits is fixed.
    - Therefore, the overall time complexity is O(1) (constant time), given the constraints.

  - ### Auxiliary Space complexity:
    - The extra space used includes the frequency array of size 10 and a few helper variables.
    - This is O(1) auxiliary space as well (excluding the input array).

_Explanation source: [original post](https://leetcode.com/problems/unique-3-digit-even-numbers/solutions/6540826/)_

```java
import java.util.*;

public class Solution3483_Unique3DigitEvenNumbers_Approach3 {
    public int totalNumbers(int[] digits) {
        int[] freq = new int[10];
        for(int digit:digits) freq[digit]++;
        int zero=0;
        int even=0;
        int all=0;
        for(int i=0; i<10; i++){
            if (freq[i]>0){
                if (i==0) zero++;
                if (i%2==0) even++;
                all++;
            }
        }
        // For unique digits
        int count = even*(all-1)*(all-2);
        if (zero==1) count-=(even-1)*(all-2);

        // For 2 same digit and 1 different
        for(int i=0; i<10; i++){
            if (freq[i]>=2){
                if (i==0) count+=all-1;
                else if (i%2==1) count+=even;
                else{
                    count+=3*(even-1)-zero;
                    count+=2*(all-even);
                }           
            }
        }

        // For all 3 digits same 
        for(int i=2; i<10; i+=2){
            if (freq[i]>=3){
                count++;
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3483_Unique3DigitEvenNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3483_unique_3_digit_even_numbers/java/Solution3483_Unique3DigitEvenNumbers_Approach1Test.java)
- [`Solution3483_Unique3DigitEvenNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3483_unique_3_digit_even_numbers/java/Solution3483_Unique3DigitEvenNumbers_Approach2Test.java)
- [`Solution3483_Unique3DigitEvenNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3483_unique_3_digit_even_numbers/java/Solution3483_Unique3DigitEvenNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
