<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3186 — Maximum Total Damage With Spell Casting

### *Dynamic Programming · Array, Hash Table, Two Pointers, Binary Search, Dynamic Programming, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3186** | 🟡 Medium | Array, Hash Table, Two Pointers, Binary Search, Dynamic Programming, Sorting, Counting | [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach1.java`](./Solution3186_MaximumTotalDamageWithSpellCasting_Approach1.java) · [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach2.java`](./Solution3186_MaximumTotalDamageWithSpellCasting_Approach2.java) · [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach3.java`](./Solution3186_MaximumTotalDamageWithSpellCasting_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-total-damage-with-spell-casting/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A magician has various spells.

You are given an array `power`, where each element represents the damage of a spell. Multiple spells can have the same damage value.

It is a known fact that if a magician decides to cast a spell with a damage of `power[i]`, they **cannot** cast any spell with a damage of `power[i] - 2`, `power[i] - 1`, `power[i] + 1`, or `power[i] + 2`.

Each spell can be cast **only once**.

Return the **maximum** possible _total damage_ that a magician can cast.

**Example 1:**

**Input:** power = [1,1,3,4]

**Output:** 6

**Explanation:**

The maximum possible damage of 6 is produced by casting spells 0, 1, 3 with damage 1, 1, 4.

**Example 2:**

**Input:** power = [7,1,6,6]

**Output:** 13

**Explanation:**

The maximum possible damage of 13 is produced by casting spells 1, 2, 3 with damage 1, 6, 6.

**Constraints:**

  * `1 <= power.length <= 10^5`
  * `1 <= power[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach1.java`](./Solution3186_MaximumTotalDamageWithSpellCasting_Approach1.java)

```java
import java.util.*;

public class Solution3186_MaximumTotalDamageWithSpellCasting_Approach1 {

    public long maximumTotalDamage(int[] power) {
        TreeMap<Integer, Integer> count = new TreeMap<>();
        for (int p : power) {
            count.put(p, count.getOrDefault(p, 0) + 1);
        }
        List<int[]> vec = new ArrayList<>();
        vec.add(new int[] { -1000000000, 0 });
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            vec.add(new int[] { e.getKey(), e.getValue() });
        }
        int n = vec.size();
        long[] f = new long[n];
        long mx = 0;
        long ans = 0;
        int j = 1;
        for (int i = 1; i < n; i++) {
            while (j < i && vec.get(j)[0] < vec.get(i)[0] - 2) {
                mx = Math.max(mx, f[j]);
                j++;
            }
            f[i] = mx + 1L * vec.get(i)[0] * vec.get(i)[1];
            ans = Math.max(ans, f[i]);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Maximum Total Damage W Spell Casting | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach2.java`](./Solution3186_MaximumTotalDamageWithSpellCasting_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- If we cast a spell with damage `power[i]`, we cannot cast spells with damage values `power[i] - 2`, `power[i] - 1`, `power[i] + 1`, or `power[i] + 2`.
- Hence, for each unique damage value, we must decide whether to **take** it (and skip nearby ones) or **skip** it — while maximizing the total damage.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Count frequencies:**
   Use a map to count how many times each damage value occurs.

2. **Sort the unique damages:**
   Store all unique damage values in a sorted list.

3. **Dynamic Programming setup:**
   Let `dp[i]` be the maximum total damage we can get considering damage values up to index `i`.
   When taking `keys[i]`, we add `keys[i] * freq[keys[i]]` and skip nearby damages (`keys[i]-2`, `keys[i]-1`, `keys[i]+1`, `keys[i]+2`).

4. **Find the previous valid index:**
   Use binary search to find the rightmost damage value that’s ≤ `keys[i] - 3`, since any damage within 2 difference is invalid.

5. **Transition:**
dp[i] = max(dp[i - 1], dp[prev] + freq[keys[i]] * keys[i])
- `dp[i - 1]`: skip current damage
- `dp[prev] + ...`: take current damage and add best result before the conflict zone

6. **Answer:**
`dp[n - 1]` gives the maximum possible total damage.

**Complexity**

- Time complexity: $$O(N log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-damage-with-spell-casting/solutions/7265510/)_

```java
import java.util.*;

public class Solution3186_MaximumTotalDamageWithSpellCasting_Approach2 {
    public long maximumTotalDamage(int[] power) {
        Map<Integer, Long> freq = new HashMap<>();
        for (int p : power) freq.put(p, freq.getOrDefault(p, 0L) + 1);

        List<Integer> keys = new ArrayList<>(freq.keySet());
        Collections.sort(keys);

        int n = keys.size();
        long[] dp = new long[n];
        dp[0] = freq.get(keys.get(0)) * keys.get(0);

        for (int i = 1; i < n; i++) {
            long take = freq.get(keys.get(i)) * keys.get(i);
            int prev = binarySearch(keys, i - 1, keys.get(i) - 3);
            if (prev >= 0) take += dp[prev];
            dp[i] = Math.max(dp[i - 1], take);
        }

        return dp[n - 1];
    }

    private int binarySearch(List<Integer> keys, int end, int value) {
        int l = 0, r = end, ans = -1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (keys.get(mid) <= value) {
                ans = mid;
                l = mid + 1;
            } else r = mid - 1;
        }
        return ans;
    }
}
```

### 💡 Approach 3: ❌ You don't understand? You'll understand NOW! ✅ 90% Beats — [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach3.java`](./Solution3186_MaximumTotalDamageWithSpellCasting_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**The Concept**

We have a list of spells with different damage values. The challenge is to select spells to maximize total damage while respecting the restriction: **if we cast a spell with damage X, we cannot cast spells with damage X-2, X-1, X+1, or X+2**.
**Key points to understand**

1. **"Restricted area"**: Selecting the number `X` blocks not only adjacent numbers ('X-1` and `X+1`), but also numbers after one (`X-2` and `X+2`). This means that there must be a "buffer" of at least 2 units between the selected numbers.
    * *You can choose:* ... 1, **4**, 7 ...
* * You can't choose:* ... 1, **3**, 5 ... ( the difference between 1 and 3 is 2, which is forbidden)
* *You cannot select:* ... 2, **3**, 4 ... ( the difference between 3 and 2 is 1, which is forbidden)

2. **Compromise**: The main difficulty of the task is to choose between:
    * Take a large, "valuable" number (for example, 100), but at the same time lose the opportunity to take all the numbers in the range [98, 99, 101, 102].
    * Or discard this large number in order to be able to take several smaller, but not conflicting numbers, the sum of which may be greater.

---

**Analysis of examples**

**Example 1: `power = [1, 1, 3, 4]`**

* We have two spells with damage 1, one with damage 3 and one with damage 4.
*   **Why is the answer 6?**
* If we take both spells with damage of 1 (sum=2) and a spell with damage of 4 (sum=4), then the total damage will be 6.
    * Check the constraints: the selected numbers are 1, 1, 4.
        * For the number 1: -1, 0, 2, 3 are prohibited. These numbers are not in our set.
        * For the number 4: 2, 3, 5, 6 are prohibited. These numbers are not in our set.
    * Other combinations give less results.:
        * It is impossible to take 1, 1, 3, because 3 is forbidden for 1.
        * It is impossible to take 3 and 4, because 4 is forbidden for 3, and 3 is forbidden for 4.
        * You can take 1 and 4, but the sum (5) is less.

**Analogy**

Imagine that you are standing in a queue of people with different amounts of money in your pocket. You can ask for money from a person, but if you ask from one, you can't ask from two people on his left and two people on his right. Your task is to collect as much money as possible by following this rule.
---
---

**Step-by-Step Algorithm**

**Step 1: Grouping and Summation**

**What's going on here:**
- We sort the spells by their damage value
- We group identical damage values together
- For each unique damage value, we calculate the **total damage** from all spells with that value

**Example:** `[1, 1, 3, 4]` becomes:
- Unique powers: `[1, 3, 4]`
- Total damages: `[2, 3, 4]` (because 1+1=2, single 3=3, single 4=4)

**Why 2 lists?**

**Why not HashMap**

`HashMap` stores data in **arbitrary order**, and we need:
- Go by values from less to more
- It's easy to find the next element (`j + 1`)
- Just iterate through the loop from the end

**Why two lists are better**

Two lists = **sorting + quick index access** for DP algorithm! 🚀
---
---

**Step 2: The main grouping cycle**

**Example:** For `power = [1, 1, 3, 4]` in the first iteration:
- `currentPower = 1`
- `sum = 1`

**Why not `long sum = power[i]` ?**

Because this is a cosmetic improvement for code clarity, not a functional necessity.
---
---

**Step 3: Summing the same values**

**What's going on:**
- Check if there is another spell with the same damage.
- If so, go to him and add his damage.
- Continue until you run out of identical spells.

`i + 1 < n` - **This is checking the boundaries of the array so as not to exceed the limits**

**Example for two units:**

---
**Step 4: Saving the results**

**Result for two units:**
- `uniquePowers.add(1)`
- `totalDamages.add(2)`
---
**Step 5: Dynamic Programming Setup**

**What is `dp[i]`?**
- `dp[i]` represents the **maximum total damage achievable** starting from position `i` in our sorted list of unique powers
- We use `+1` to handle the base case where we've processed all elements
---
**Step 6: Backward Processing**

**The idea**

We go **from the end to the beginning** and for each spell we decide: **take it or skip it**.

**Line by line**

**1. Start of the loop**

**Why from the end?** Because when we process position `j`, we already know the optimal solutions for all positions **after ** `j`.

**2. The "Skip" option**

**"I'm not taking the current spell"** → just taking the maximum damage from all remaining spells (starting with `j+1`).

**3. The "Take" option**

**"I take the current spell"** → add all damage from all identical spells with this value.

**4. Search for the next allowed spell**

**What's going on here:** If I took a spell with damage of `X`, then I cannot take spells with damage of:
- `X+1` (difference = 1) ❌
- `X+2` (difference = 2) ❌

Skip all conflicting spells until we find the first one **safe** (difference ≥ 3).

**Why `<= 2` ?**

**BRIEFLY:** Because the rule says: if you take `X`, then you can't take `X-2, X-1, X+1, X+2'.

**Difference in damage:**
- `X+1` → difference = 1 ❌ prohibited
- `X+2` → difference = 2 ❌ prohibited
- `X+3` → difference = 3 ✅ allowed

**`<= 2`** means "we skip everything that differs by 2 or less" - that is, all prohibited values.

We stop when we find the first value with a difference of ≥ 3.

**5. Adding future damage**

**"I take the current one + the maximum possible from what is left after skipping the conflicting ones"**

**6. Choosing the optimal option**

**Save the best score:** the maximum of "skip" and "take".

---

**Example on `[1, 3, 4, 6]`**

For `j=3` (value 6):
- `skip` = 0 (there is nothing after 6)
- `take` = 12 (damage from all sixes)
- Conflict: 7,8 (but there are none) → `nextIndex` = 4
- `take` = 12 + 0 = 12
- `dp[3]` = max(0, 12) = 12

For `j=2` (value 4):
- `skip` = `dp[3]` = 12
- `take` = 4
- Conflict: 5,6 → skip to 7 (none) → `nextIndex` = 4
- `take` = 4 + 0 = 4
- `dp[2]` = max(12, 4) = 12

**And so on...** As a result, `dp[0]` will contain the maximum possible damage!

**The Final Answer**

**Why `dp[0]`?**
- `dp[0]` contains the maximum damage achievable starting from the **first position**
- Since we process backwards, the final result accumulates in the first cell
- This represents the optimal solution considering **all spells** from the beginning

**Key Insight**

The algorithm works because it breaks the problem into smaller subproblems:
- For each position, we calculate: "What's the best I can do from here onward?"
- We build the solution **backwards** so that when we process position `j`, we already know the optimal solutions for all positions after `j`
- The conflict skipping ensures we never violate the damage proximity restriction

💡 *Want to go deeper?*
In my LinkedIn, I cover:
• System architecture and low-level concepts
• Principles of security and cryptography
• How to apply algorithms in real-world projects
• Documenting the journey of creating a social network from scratch

♦️ I am writing DETAILED guides on various topics.

🔗 [LinkedIn](https://linkedin.com/in/dima853) | 🔗 [Telegram](https://t.me/dima853_code) |

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-damage-with-spell-casting/solutions/7266123/)_

```java
import java.util.*;

public class Solution3186_MaximumTotalDamageWithSpellCasting_Approach3 {
    Arrays.sort(power);
    
    List<Integer> uniquePowers = new ArrayList<>();
    List<Long> totalDamages = new ArrayList<>();
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3186_maximum_total_damage_with_spell_casting/java/Solution3186_MaximumTotalDamageWithSpellCasting_Approach1Test.java)
- [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3186_maximum_total_damage_with_spell_casting/java/Solution3186_MaximumTotalDamageWithSpellCasting_Approach2Test.java)
- [`Solution3186_MaximumTotalDamageWithSpellCasting_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3186_maximum_total_damage_with_spell_casting/java/Solution3186_MaximumTotalDamageWithSpellCasting_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
