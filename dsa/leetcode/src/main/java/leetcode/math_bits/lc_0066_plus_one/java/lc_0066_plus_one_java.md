<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #66 — Plus One

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#66** | 🟢 Easy | Array, Math | [`Solution0066_PlusOne_Approach1.java`](./Solution0066_PlusOne_Approach1.java) · [`Solution0066_PlusOne_Approach2.java`](./Solution0066_PlusOne_Approach2.java) · [`Solution0066_PlusOne_Approach3.java`](./Solution0066_PlusOne_Approach3.java) | [Open Problem](https://leetcode.com/problems/plus-one/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **large integer** represented as an integer array `digits`, where each `digits[i]` is the `i^th` digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading `0`'s.

Increment the large integer by one and return _the resulting array of digits_.

**Example 1:**

**Input:** digits = [1,2,3]

**Output:** [1,2,4]

**Explanation:**

The array represents the integer 123. Incrementing by one gives 123 + 1 = 124. The last digit is less than 9, so only it changes.

**Example 2:**

**Input:** digits = [4,3,2,1]

**Output:** [4,3,2,2]

**Explanation:**

The array represents the integer 4321. Incrementing by one gives 4321 + 1 = 4322. The leading digits are untouched.

**Example 3:**

**Input:** digits = [9,9,9,9]

**Output:** [1,0,0,0,0]

**Explanation:**

The array represents the integer 9999. Incrementing by one gives 9999 + 1 = 10000. Every 9 becomes 0 and carries one to the left, and the final carry adds a new leading 1, so the result is one digit longer.

**Example 4:**

**Input:** digits = [9]

**Output:** [1,0]

**Explanation:**

**​​​​​​​** The array represents the integer 9. Incrementing by one gives 9 + 1 = 10. This is the smallest case where the result is longer than the input.

**Constraints:**

  * `1 <= digits.length <= 100`
  * `0 <= digits[i] <= 9`
  * `digits` does not contain any leading `0`'s.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Iterate through the array from the end — [`Solution0066_PlusOne_Approach1.java`](./Solution0066_PlusOne_Approach1.java)

#### 📝 Explanation

**Intuition**

Iterate through the array from the end

---

**Solution Video Link**

**[⭐️ 66. Plus One video is available from here](https://youtu.be/9Ea9RH7Dm-g)**

**I have +450 videos including System Design. Chekc it out!!**

Thank you for your support!

---

**Approach**

Let's think about this.

The description says "Increment the large integer by one and return the resulting array of digits", so we should add `1` to the last index then return the array.

But what if we have

If we add `1` to the last index, the number at the last index will be `0` then we have `carry`. Again if we add the carry to the index `0`, the number at index `0` will be `0`, then we will get `another carry`.

Finally, add `1` and `1` will be the first index and return the array.

---

⭐️ Points

When we add `1` then the number is not `10`, just add `1` to the last index and return the array.

If `10`, add `0` to the current index, add `0` to the current index then continue to loop until `we find a number except 10` or `reach index 0`.

If we reach index `0`, then add `1` to the first index and other all numbers should be `0`, **because we have `10` in each digit and have `carry` for the next digit.**

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**⭐️ Subscribe URL**

---

**[⭐️ 67. Add Binary video is available from here](https://youtu.be/OtZSR_Ab-tQ)**

_Explanation source: [original post](https://leetcode.com/problems/plus-one/solutions/5564037/)_

```java
import java.util.*;

public class Solution0066_PlusOne_Approach1 {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] + 1 != 10) {
                digits[i] += 1;
                return digits;
            }
            digits[i] = 0;
        }
        
        int[] newDigits = new int[digits.length + 1];
        newDigits[0] = 1;
        return newDigits;        
    }
}
```

### 💡 Approach 2: B K's Solution ("Happy New Year❤️",  Plus One Year to achieve something bigger🙌) — [`Solution0066_PlusOne_Approach2.java`](./Solution0066_PlusOne_Approach2.java)

#### 📝 Explanation

**Image for better understanding**

**Intuition**

1. The number is stored as an array of digits, where:
    * The last element is the least significant digit
    * Adding 1 behaves exactly like manual addition
2. Key observations:
    * If the last digit is not 9, we can simply increment the last digit alone and that's the answer.
    * If a digit is 9, adding 1 makes it 0 and produces a carry.
    * The carry may continue moving left.
    * If all digits are 9, we need one extra digit at the front
(e.g., 999 → 1000).
3. So, the idea is to:
    * Start adding from the rightmost digit and stop as soon as no carry is needed.

**Approach**

1. Traverse the array from right to left.
2. For each digit:
    * If the digit is not 9:
        * Increment it by 1
        * Return the array immediately (no carry left)
    * If the digit is 9:
        * Set it to 0 and continue to the next digit (carry forward)
3. If the loop finishes:
    * It means all digits were 9
    * Create a new array of size n + 1
    * Set the first digit to 1
    * Return the new array

**Complexity**

- Time complexity:
**O(1) - Best Case
O(n) - Worst case (When all elements are nine in array)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/plus-one/solutions/7454157/)_

```java
import java.util.*;

public class Solution0066_PlusOne_Approach2 {
    public int[] plusOne(int[] digits) {
        for(int i = digits.length - 1; i >= 0; i--) {
            if(digits[i] != 9) {
                digits[i] += 1;
                return digits;
            }
            digits[i] = 0;
        }   
        digits = new int[digits.length + 1];
        digits[0] = 1;
        return digits;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0066_PlusOne_Approach3.java`](./Solution0066_PlusOne_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

You have an array of digits representing a large number, and you need to add 1 to it. The challenge is that the number can be extremely large and can't fit into standard integer types, so you must work directly with the array of digits.

**Key Insight:** The entire solution boils down to understanding how addition works from right to left, just like you'd do it on paper. But instead of paper, we're working with an array.

---

What if all digits are 9's? Then you'd get a carry that propagates all the way to the front, and you need to create a new array with an extra digit at the beginning. That's really the only tricky part of this problem.

You just work backwards through the array, handle the carry, and if you finish the loop without returning, you know you need a new array with a 1 at the beginning and all zeros after.
> The algorithm works from the least significant digit (the last one) to the most significant (the first one). If after adding 1, the digit is less than 10, you're done. If it becomes 10, you set it to 0 and continue. If you process all digits and still have a carry, you create a new array starting with 1.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Start from last digit: `3 + 1 = 4` → `[1, 2, 4]`
- No carry, return immediately
- **Result:** `[1, 2, 4]` (which is 123 + 1 = 124)

**💠 **Example 2**

**Analysis:**
- Last digit: `9 + 1 = 10`, set to 0, carry over
- Middle digit: `2 + 1 = 3` → `[1, 3, 0]`
- **Result:** `[1, 3, 0]` (which is 129 + 1 = 130)

**💠 **Example 3**

**Analysis:**
- Last digit: `9 + 1 = 10`, set to 0, carry over
- Middle digit: `9 + 1 = 10`, set to 0, carry over
- First digit: `9 + 1 = 10`, set to 0
- All digits processed with carry remaining → create new array `[1, 0, 0, 0]`
- **Result:** `[1, 0, 0, 0]` (which is 999 + 1 = 1000)

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: GETTING THE LENGTH</span>**

**What this means:**
- `n` now contains how many digits we're working with
- For example, if `digits = [1, 2, 3]`, then `n = 3`
- This is important because we need to know how many times to iterate

---

**<span style="color:#1E90FF">STEP 2: ITERATING FROM RIGHT TO LEFT</span>**

**Why we go backwards:**
- In decimal addition, you always start from the least significant digit (the rightmost one)
- This is because carries propagate from right to left
- `i = n - 1` means we start at the last element
- `i >= 0` means we continue until we reach the first element
- `i--` decreases `i` by 1 each time, moving leftwards

**Example:** For `digits = [1, 2, 3, 4]` (n=4):
- First iteration: `i = 3` (digit 4)
- Second: `i = 2` (digit 3)
- Third: `i = 1` (digit 2)
- Fourth: `i = 0` (digit 1)

---

**<span style="color:#1E90FF">STEP 3: ADDING 1 TO THE CURRENT DIGIT</span>**

**What happens here:**
- We increment the digit at position `i` by 1
- If the digit was 3, it becomes 4
- If the digit was 9, it becomes 10 (which is problematic)
- This is exactly what we want: add 1 to the current place value

---

**<span style="color:#1E90FF">STEP 4: HANDLING THE CARRY</span>**

**The logic explained:**
- After adding 1, we check: did the digit become 10?
- If YES (digit == 10):
  - This means we have a carry to propagate
  - Set the digit to 0 (because 10 in a single digit position is actually 0 with carry 1)
  - The loop continues to the next digit (leftwards), which will get the carry
- If NO (digit < 10):
  - No carry needed, the addition is complete
  - Return the modified array immediately

**Example with [1, 2, 9]:**
- Start with last digit (9): `9 + 1 = 10` → becomes 0, continue
- Next digit (2): `2 + 1 = 3` → less than 10, return [1, 3, 0]

**The beauty:** We return as soon as possible. If we don't have a carry at any digit, we're done!

---

**<span style="color:#1E90FF">STEP 5: HANDLING ALL 9'S CASE</span>**

**When we get here:**
- This code only executes if the entire loop finished
- That means we processed ALL digits and EVERY one of them became 10
- In other words, the original number was all 9's (like 99, 999, etc.)

**What we do:**
1. `new int[n + 1]` creates a new array with one more digit
   - Example: if original was `[9, 9, 9]` (n=3), new array has size 4
2. `newDigits[0] = 1` sets the first digit to 1
   - The rest of the array elements are automatically 0 in Java
   - So we get `[1, 0, 0, 0]`
3. Return this new array

**Why this works:**
- 999 + 1 = 1000 (needs 4 digits, not 3)
- The new array has the correct value: 1 followed by n zeros
- All other positions in `newDigits` are 0 by default in Java

---

**<span style="color:#1E90FF">COMPLETE EXAMPLE</span>**

Let's trace through `digits = [9, 9, 9]`:

1. `n = 3`
2. Start loop with `i = 2` (last digit):
   - `digits[2]++`: 9 → 10
   - `digits[2] == 10` is true → set to 0, continue loop
3. `i = 1` (middle digit):
   - `digits[1]++`: 9 → 10
   - `digits[1] == 10` is true → set to 0, continue loop
4. `i = 0` (first digit):
   - `digits[0]++`: 9 → 10
   - `digits[0] == 10` is true → set to 0
   - Loop ends (i becomes -1)
5. Create new array of size 4: `[0, 0, 0, 0]`
6. Set first element to 1: `[1, 0, 0, 0]`
7. Return `[1, 0, 0, 0]` ✓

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

_Explanation source: [original post](https://leetcode.com/problems/plus-one/solutions/7454919/)_

```java
import java.util.*;

public class Solution0066_PlusOne_Approach3 {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        for (int i = n - 1; i >= 0; i--) {
            digits[i]++;

            if (digits[i] == 10) {
                digits[i] = 0;
            } else {
                return digits;
            }
        }

        int[] newDigits = new int[n + 1];

        newDigits[0] = 1;

        return newDigits;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0066_PlusOne_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0066_plus_one/java/Solution0066_PlusOne_Approach1Test.java)
- [`Solution0066_PlusOne_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0066_plus_one/java/Solution0066_PlusOne_Approach2Test.java)
- [`Solution0066_PlusOne_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0066_plus_one/java/Solution0066_PlusOne_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
