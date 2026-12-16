<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3272 — Find the Count of Good Integers

### *Bit Manipulation & Math · Hash Table, Math, Combinatorics, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3272** | 🔴 Hard | Hash Table, Math, Combinatorics, Enumeration | [`Solution3272_FindTheCountOfGoodIntegers_Approach1.java`](./Solution3272_FindTheCountOfGoodIntegers_Approach1.java) · [`Solution3272_FindTheCountOfGoodIntegers_Approach2.java`](./Solution3272_FindTheCountOfGoodIntegers_Approach2.java) · [`Solution3272_FindTheCountOfGoodIntegers_Approach3.java`](./Solution3272_FindTheCountOfGoodIntegers_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-count-of-good-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **positive** integers `n` and `k`.

An integer `x` is called **k-palindromic** if:

  * `x` is a palindrome.
  * `x` is divisible by `k`.



An integer is called **good** if its digits can be _rearranged_ to form a **k-palindromic** integer. For example, for `k = 2`, 2020 can be rearranged to form the _k-palindromic_ integer 2002, whereas 1010 cannot be rearranged to form a _k-palindromic_ integer.

Return the count of **good** integers containing `n` digits.

**Note** that _any_ integer must **not** have leading zeros, **neither** before **nor** after rearrangement. For example, 1010 _cannot_ be rearranged to form 101.

**Example 1:**

**Input:** n = 3, k = 5

**Output:** 27

**Explanation:**

_Some_ of the good integers are:

  * 551 because it can be rearranged to form 515.
  * 525 because it is already k-palindromic.



**Example 2:**

**Input:** n = 1, k = 4

**Output:** 2

**Explanation:**

The two good integers are 4 and 8.

**Example 3:**

**Input:** n = 5, k = 6

**Output:** 2468

**Constraints:**

  * `1 <= n <= 10`
  * `1 <= k <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3272_FindTheCountOfGoodIntegers_Approach1.java`](./Solution3272_FindTheCountOfGoodIntegers_Approach1.java)

```java
import java.util.*;

public class Solution3272_FindTheCountOfGoodIntegers_Approach1 {

    public long countGoodIntegers(int n, int k) {
        Set<String> dict = new HashSet<>();
        int base = (int) Math.pow(10, (n - 1) / 2);
        int skip = n & 1;
        /* Enumerate the number of palindrome numbers of n digits */
        for (int i = base; i < base * 10; i++) {
            String s = Integer.toString(i);
            s += new StringBuilder(s).reverse().substring(skip);
            long palindromicInteger = Long.parseLong(s);
            /* If the current palindrome number is a k-palindromic integer */
            if (palindromicInteger % k == 0) {
                char[] chars = s.toCharArray();
                Arrays.sort(chars);
                dict.add(new String(chars));
            }
        }

        long[] factorial = new long[n + 1];
        factorial[0] = 1;
        for (int i = 1; i <= n; i++) {
            factorial[i] = factorial[i - 1] * i;
        }
        long ans = 0;
        for (String s : dict) {
            int[] cnt = new int[10];
            for (char c : s.toCharArray()) {
                cnt[c - '0']++;
            }
            /* Calculate permutations and combinations */
            long tot = (n - cnt[0]) * factorial[n - 1];
            for (int x : cnt) {
                tot /= factorial[x];
            }
            ans += tot;
        }

        return ans;
    }
}
```

### 💡 Approach 2: Combinatorics |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution3272_FindTheCountOfGoodIntegers_Approach2.java`](./Solution3272_FindTheCountOfGoodIntegers_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- You're given two integers `n` and `k` and a number is **k-palindromic** if →
    - It's a **palindrome**
    - It's **divisible by** `k`
- A number is **good** if →
    - Its **digits can be rearranged to form a k-palindromic number**
- So count how many **n-digit** good integers exist?
---
**💡 Approach**

**1️⃣ Step 1 → Count Good Integers/Parent Function**

- We generate all n-digit palindromes from the `countGoodIntegers` function by calling/using the `genPal` function.

**2️⃣ Step 2 → Generate Palindromes**

- This function is a **backtracking function** and it **fills digit symmetrically** towards the `left` and `right` inorder to build a palindrome.
- We keep looping from digits `0` to `9` here and get all the possible **valid palindromes**.
- It **skips leading zeroes**.
- Once a valid palindrome is formed then it converts the palindrome from a vector to a number using the `vectorToNumber` function.
- It then checks whether the number is divisible by `k`.
- After generating a **valid palindrome** (Step 3) which is divisible by `k`, Step 4 calculates all possible digit rearrangements, Step 5 subtracts those arrangements that would result in an **invalid number** (i.e., starting with zero), and Step 6 supports these calculations by efficiently computing factorials required for the permutation formulas.
- If it is not present in the **digit map** then we count how many **permutations of valid numbers** can be formed from that **digit set**.

**3️⃣ Step 3 → Convert Vector to Number**

- This is a simple function where we keep building the number from the `left` to `right`.
- For Example : `nums = [1, 3, 4]`
    - So `res = 0` initally and
- **res** = $res * 10 \ + \ nums[i]$, is the general formula
    - At `i = 0`, **res** = $0 * 10 + 1$ → **1**
    - At `i = 1`, **res** = $1 * 10 + 3$ → **13**
    - At `i = 2`, **res** = $13 * 10 + 4$ → **134**

**4️⃣ Step 4 → Count Permutations**

- We count valid permutations in the `genPal` function by subtracting the count of **permutations that start with 0** using the `permsWithZero` function.
- This helps us get the **valid permutations** only by using :
$Valid \ Permutations = Total \ Permutations - Permutations \ with \ Leading \ 0's$.

**5️⃣ Step 5 → Permutations with Zero**

- It **handles invalid permutations** with **leading 0's** and reduces the frequency of `0` by 1.
- **Subtracts all such invalid permutations from the total** to get valid permutations only

**6️⃣ Step 6 → Factorial Function**

- It helps in **counting the number of possible permutations**.

**7️⃣ Step 7 → Visited Array**

- It's **used to mark the numbers/digits** that we've built in the past in order to **avoid** having **duplicate** good numbers.
---
**Visualizing the Flow**

- This is how the general flow of our approach looks like →

---
**🚶‍♂️ Example Walkthrough**

- **For example →** For the Given **Test Case 1**,
    - `n = 3, k = 5` this is how our approach looks step-wise.
**1️⃣ Step 1 →**

- `countGoodIntegers` calls `genPal` to generate Palindromes after initialising `palin` array.

**2️⃣ Step 2 →**

- Now we loop over all digits from `0` to `9` in the `genPal` function.

**3️⃣ Step 3 →**

- Convert the `palin` vector into a number.
    - At `i = 0`, **res** = $0 * 10 + 1$ → **1**
    - At `i = 1`, **res** = $1 * 10 + 0$ → **10**
    - At `i = 2`, **res** = $10 * 10 + 1$ → **101**
- Check whether the number which is a valid palindrome is divisible by `k` or not. In this case no (as `101 % 5 == 1`).
- As the number is not divisible we continue looping through the possible digits and generating new combinations.
**4️⃣ Step 4 →**

- When we come across numbers such as `505` which are palindromes and divisible by `k` then the next task is to determine how many good integers (i.e. valid rearrangements of its digits) can be formed.
- This process takes place in **Step 5 & 6**.
**5️⃣ Step 5 →**

- **Total Permutations Calculation →**
- You use the digit frequency map (often stored as digMpp or freqMap) which counts how many times each digit appears in the palindrome.
**6️⃣ Step 6 →**

-  **Subtract Invalid Permutations (Those with Leading Zero) →**
- Since any permutation that starts with 0 is not considered a valid n-digit number (leading zero problem), you call the `permsWithZero` function.
- This function works by **reducing the frequency count** of `0` by 1 (to “reserve” the zero in the first position) and then calculating how many ways the remaining digits can be arranged.
- Using our formula I mentioned earlier,
$Valid \ Permutations = Total \ Permutations - Permutations \ with \ Leading \ 0's$.
- For `505` total permutations = $3! / 2!$ = $3$.
- So the total permutations out of `505`, `550`, and `055` with leading 0's are $2! / 2!$ = 1.
- **Valid Permutations** = $3 - 1 = 2$.
- Similarly we do this for all the valid palindromes that we find and get the answer as **27**.
---
**🕰️ Complexity Analysis**

- For small inputs as given here,
- **Time Complexity →** $$O(1)$$.
- In worst case,
- **Time Complexity →** $$O(10^{n/2} \cdot n)$$
- **Space Complexity →** $$O(n)$$.

---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/find-the-count-of-good-integers/solutions/6641394/)_

```java
import java.util.*;

public class Solution3272_FindTheCountOfGoodIntegers_Approach2 {
    long res = 0;
    Set<String> visited = new HashSet<>();

    long vectorToNumber(int[] digits) {
        long num = 0;
        for (int d : digits) num = num * 10 + d;
        return num;
    }

    long fact(int n) {
        long res = 1;
        for (int i = 2; i <= n; i++) res *= i;
        return res;
    }

    long totalPermutations(Map<Integer, Integer> freq, int total) {
        long res = fact(total);
        for (int count : freq.values()) res /= fact(count);
        return res;
    }

    long permsWithZero(Map<Integer, Integer> freq, int total) {
        if (!freq.containsKey(0) || freq.get(0) == 0) return 0;
        freq.put(0, freq.get(0) - 1);
        long res = fact(total - 1);
        for (int count : freq.values()) res /= fact(count);
        return res;
    }

    void genPal(int[] palin, int left, int right, int divisor, int total) {
        if (left > right) {
            long val = vectorToNumber(palin);
            if (val % divisor == 0) {
                Map<Integer, Integer> freq = new HashMap<>();
                for (int d : palin) freq.put(d, freq.getOrDefault(d, 0) + 1);
                String key = freq.toString();
                if (!visited.contains(key)) {
                    res += totalPermutations(freq, total) - permsWithZero(new HashMap<>(freq), total);
                    visited.add(key);
                }
            }
            return;
        }

        for (int d = (left == 0 ? 1 : 0); d <= 9; d++) {
            palin[left] = palin[right] = d;
            genPal(palin, left + 1, right - 1, divisor, total);
        }
    }

    public long countGoodIntegers(int total, int divisor) {
        res = 0;
        visited.clear();
        genPal(new int[total], 0, total - 1, divisor, total);
        return res;
    }
}
```

### 💡 Approach 3: 🔥🌀 NARUTO  VIDEO - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠 — [`Solution3272_FindTheCountOfGoodIntegers_Approach3.java`](./Solution3272_FindTheCountOfGoodIntegers_Approach3.java)

#### 📝 Explanation

> ⏳ A lot of time and effort were carefully spent to ensure this solution is clean, detailed, and easy for all to follow! 💡✨ I hope you find it helpful! 🙌😊

**📌 Watch Full Solution on YouTube**

**🎯 This video is beginner-friendly and explains everything step-by-step with full clarity.**

---
**📝 Written Solution on LeetCode**

**👤 Assigned to: You, rookie genin of the Hidden Leaf 🌿**

📜 **Mission Brief by Kakashi-sensei**:

"Keh... I hope you're ready for today’s challenge.
This isn’t just another D-rank mission picking up trash."

👉 **You're up against:** `LeetCode 3272 – Count of Good Integers`

🎯 Given:
- `n` = number of digits
- `k` = number must be divisible by

👀 You must find how many `n`-digit numbers:
1. Can **rearrange into a palindrome**
2. Are **divisible by `k`**

---

**🧠 Shinobi Squad Plan**

👦 **Naruto:**
"Palindromes are like `121`, `1331`, `505` right?"

🧑‍🏫 **Kakashi:**
"Exactly. But only keep those divisible by `k`."

🧍‍♂️ **Sasuke:**
“You’ll need **backtracking** to form palindromes and **combinatorics** to count valid permutations.”

🧠 **Shikamaru:**
“Troublesome... but we can simplify.”

---

**⚔️ Strategy Using Backtracking + Combinatorics**

**✅ Step 1: Use **backtracking** to generate **only palindromes of length `n`**

- Try digits `0-9` symmetrically
- Avoid starting with `0`

**✅ Step 2: For each palindrome**

- Check divisibility by `k`

**✅ Step 3: Count permutations of its digits using **combinatorics**

- Use `n! / (freq[d1]! * freq[d2]! * ...)`
- Subtract those that start with `0`

**✅ Step 4: Add them to the final answer**

---

**🧪 Example: `n = 3`, `k = 5`**

| Number | Palindrome? | %k==0? | Keep? |
|--------|-------------|--------|-------|
| 121    | ✅           | ❌      | ❌    |
| 151    | ✅           | ✅      | ✅    |
| 505    | ✅           | ✅      | ✅    |

🔁 `505` → Digits: `5`, `0`, `5`
📊 Freq: 5 → 2, 0 → 1
🔢 Perms = `3! / (2! * 1!) = 3`
❌ Remove `055` (starts with 0)
✅ Valid: `505`, `550`

✅ Count = **2**

---

**🧪 Let’s Summon Code🍥🔥**

**🧮 Complexity Analysis Table**

| Metric                   | Value                        | Reason / Description                         | 🧠 Naruto Reaction |
|--------------------------|------------------------------|-----------------------------------------------|--------------------|
| Time Complexity          | `O(9^(n/2) * n)`             | Generating palindromes recursively (half digits) + checking divisibility | 😵 "That’s a LOT of numbers..." |
| Space Complexity         | `O(1)` (excluding output)     | Constant space for freq counts (fixed size 10) | 🧘 "At least memory’s safe..." |
| Frequency Set Size       | ≤ 10^n                       | Based on digit frequency combinations         | 😳 "This grows fast!"         |
| Invalid Perm Removal     | `O(n)` per freq              | Check if first digit is 0 using math          | 😅 "Almost forgot about 0s!"  |

---

**🎬 Summary**

**Kakashi-sensei:** "You’ve learned how to use **strategy over brute force**, how to count **combinations**, and avoid pitfalls like **leading zeros**.
Well done, Genin... but this is just the beginning."

**Naruto:** - “Man, that was tougher than a Rasengan without chakra control… But we did it!”

---

**[Learning and sharing as I go. If you're into that and trying to stay consistent too — come along 🍜, playlist’s up 🔗](https://www.youtube.com/playlist?list=PL4DTkjaxCA5vSLnrA8N2K_d06m3v3P4Kw)**

**PLEASE UPVOTE 🌀👍🏻🍜**

_Explanation source: [original post](https://leetcode.com/problems/find-the-count-of-good-integers/solutions/6641380/)_

```java
import java.util.*;

public class Solution3272_FindTheCountOfGoodIntegers_Approach3 {
    
    // 🔢 A helper function to calculate factorial of a number (used for permutations)
    public long factorial(int num) {
        long result = 1;
        for (int i = 1; i <= num; i++) {
            result *= i;  // Multiply from 1 to num (like 1 * 2 * 3 * ... * num)
        }
        return result; // Return the final factorial value
    }

    // 🌀 This function recursively generates all palindromic numbers of length 'n'
    public void generatePalindromes(char[] currentNumber, int index, List<String> validPalindromes, int k) {
        // Base case: if we've filled the entire number from both ends
        if (index >= (currentNumber.length + 1) / 2) {
            String palindrome = new String(currentNumber); // Convert char[] to string
            // ✅ Only keep this number if it's divisible by k
            if (Long.parseLong(palindrome) % k == 0) {
                validPalindromes.add(palindrome);
            }
            return;
        }

        // ⚠️ Try placing '0' at this index (but not in the first position)
        if (index != 0) {
            currentNumber[index] = '0';
            currentNumber[currentNumber.length - 1 - index] = '0'; // Mirror placement
            generatePalindromes(currentNumber, index + 1, validPalindromes, k); // Move to next index
        }

        // 🔁 Try placing digits from '1' to '9' at current index (mirrored on both sides)
        for (char c = '1'; c <= '9'; c++) {
            currentNumber[index] = c;
            currentNumber[currentNumber.length - 1 - index] = c; // Mirror the digit
            generatePalindromes(currentNumber, index + 1, validPalindromes, k); // Recurse deeper
        }
    }

    // 🎯 This is the main function that returns the final answer
    public long countGoodIntegers(int n, int k) {
        List<String> validPalindromes = new ArrayList<>(); // Stores all valid palindromes
        char[] basePalindrome = new char[n]; // Initial base: all zero characters
        Arrays.fill(basePalindrome, '0'); // Fill it with '0's
        generatePalindromes(basePalindrome, 0, validPalindromes, k); // Start building palindromes

        Set<String> uniquePatterns = new HashSet<>(); // Store unique frequency patterns

        // 🧮 For each valid palindrome, generate a "frequency pattern" string
        for (String palindrome : validPalindromes) {
            int[] freq = new int[10]; // Array to count digits 0 to 9
            for (char ch : palindrome.toCharArray()) {
                freq[ch - '0']++; // Increase count for digit
            }

            // 🧵 Convert frequency into a pattern string (like a hash)
            StringBuilder pattern = new StringBuilder();
            for (int f : freq) {
                pattern.append((char) ('a' + f)); // Convert frequency number to a letter
            }

            uniquePatterns.add(pattern.toString()); // Add the pattern to the set (no duplicates)
        }

        long totalPermutations = factorial(n); // Total permutations of n digits
        long totalValidPermutations = 0; // We'll accumulate the final answer here

        // 🔍 For each unique digit pattern, calculate how many valid permutations it can make
        for (String pattern : uniquePatterns) {
            long permutations = totalPermutations;

            // 🧩 Divide by factorials of repeated digits to handle duplicates (like permutations with repeated elements)
            for (char ch : pattern.toCharArray()) {
                permutations /= factorial(ch - 'a'); // Convert char back to count (reverse of earlier encoding)
            }

            // ⚠️ Remove permutations that start with 0 — they are not valid integers
            if (pattern.charAt(0) != 'a') { // Means we have leading zeros
                int zeroCount = pattern.charAt(0) - 'a' - 1; // Remove 1 zero from front
                long invalidPerms = factorial(n - 1); // First digit can't be 0, fix it and permute rest

                // 🔄 Again, remove duplicates due to repeated digits (excluding the leading zero)
                for (int j = 1; j < pattern.length(); j++) {
                    invalidPerms /= factorial(pattern.charAt(j) - 'a');
                }

                invalidPerms /= factorial(zeroCount); // Adjust for leading zero count
                permutations -= invalidPerms; // Subtract invalid ones
            }

            totalValidPermutations += permutations; // Add valid permutations to total
        }

        return totalValidPermutations; // Return final answer
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3272_FindTheCountOfGoodIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3272_find_the_count_of_good_integers/java/Solution3272_FindTheCountOfGoodIntegers_Approach1Test.java)
- [`Solution3272_FindTheCountOfGoodIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3272_find_the_count_of_good_integers/java/Solution3272_FindTheCountOfGoodIntegers_Approach2Test.java)
- [`Solution3272_FindTheCountOfGoodIntegers_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3272_find_the_count_of_good_integers/java/Solution3272_FindTheCountOfGoodIntegers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
