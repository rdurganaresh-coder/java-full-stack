<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3300 — Minimum Element After Replacement With Digit Sum

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3300** | 🟢 Easy | Array, Math | [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1.java`](./Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1.java) · [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2.java`](./Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2.java) · [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3.java`](./Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

You replace each element in `nums` with the **sum** of its digits.

Return the **minimum** element in `nums` after all replacements.

**Example 1:**

**Input:** nums = [10,12,13,14]

**Output:** 1

**Explanation:**

`nums` becomes `[1, 3, 4, 5]` after all replacements, with minimum element 1.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 1

**Explanation:**

`nums` becomes `[1, 2, 3, 4]` after all replacements, with minimum element 1.

**Example 3:**

**Input:** nums = [999,19,199]

**Output:** 10

**Explanation:**

`nums` becomes `[27, 10, 19]` after all replacements, with minimum element 10.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1.java`](./Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1.java)

```java
import java.util.*;

public class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1 {

    public int minElement(int[] nums) {
        int ans = 37;
        for (int num : nums) {
            int dig = 0;
            while (num > 0) {
                dig += num % 10;
                num /= 10;
            }
            ans = Math.min(ans, dig);
        }
        return ans;
    }
}
```

### 💡 Approach 2: 🔥 NARUTO BEATS 100% VIDEO | SEE IT IN ACTION 🔥 — [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2.java`](./Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2.java)

#### 📝 Explanation

> Hope this visual explanation made the intuition easier to grasp ❤️
> Wishing you success in your coding journey🤞

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum) 🔗

[](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)

---

**⚔️ [Naruto Analogy](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)**

> Skip if not interested‼️

[](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)

**[Naruto's Chakra Number Training](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum) 🔥**

<details>
<summary> 👈 Tap to open </summary>

<br>

Tsunade gives Naruto a strange training challenge.

Every ninja scroll has a huge number written on it:

Naruto asks:

> “What am I supposed to do with these numbers? 😭”

Tsunade replies:

> “Break every number into individual digits.”
>
> “Then combine the digits.”

Example:

Naruto:

> “OHHHH so like chakra pieces!”

Then:

And:

Now Kakashi asks:

> “Among all transformed values…”
>
> “Which one is the SMALLEST?”

Naruto checks:

Smallest:

Naruto proudly screams:

> “THE TINY NUMBER WINS DATTEBAYO 🔥”

</details>

---

**[What Are We Actually Doing?](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

For every number:

Then:

Goal:

---

**[Key Insight](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

To extract digits:

To remove the last digit:

This lets us process numbers like:

while collecting:

---

**[Pattern](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

| Signal                         | Technique             |
| ------------------------------ | --------------------- |
| Transform every element        | Element Processing    |
| Repeated digit extraction      | Math Simulation       |
| Need smallest final value      | Running Minimum       |
| Independent element operations | Single Pass Traversal |

Pattern →

---

**[Visual Walkthrough](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)**

> [SEE IT IN ACTION‼️](https://code-crusaders-leetcode.vercel.app/potd/3300-minimum-element-after-replacement-with-digit-sum)

Processing:

Current minimum:

---

New minimum:

---

Minimum stays:

Final answer:

---

**[Why Running Minimum?](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

Instead of storing all digit sums:

we immediately compare while scanning.

Using:

saves memory and keeps the solution clean.

---

**[Code](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

---

**[Complexity](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

| Metric | Value               |
| ------ | ------------------- |
| Time   | **O(n × log₁₀(M))** |
| Space  | **O(1)**            |

---

**[Recap](https://youtu.be/2NC0-NfbwjE?si=M1oYdu0A26opVsTZ)**

Core idea:

Then:

Digit extraction trick:

Pattern:

---

| ------------------------------------------------------------------------------------------------------------------------------------- |                                                                                                                           |

_Explanation source: [original post](https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/solutions/8299815/)_

```java
import java.util.*;

public class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2 {
    public int minElement(int[] nums) {
        int minVal = Integer.MAX_VALUE;
        
        for (int num : nums) {
            int currentSum = 0;
            
            while (num > 0) {
                currentSum += num % 10;
                num /= 10;
            }
            
            minVal = Math.min(minVal, currentSum);
        }
        
        return minVal;
    }
}
```

### 💡 Approach 3: digit sum traversal | video solution available — [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3.java`](./Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. find the sum of the digit
2. use %10 for taking the last digit, add the last digit to sum and then remove the last digit by /10
3. track the minimum digit sum

_Explanation source: [original post](https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/solutions/8299832/)_

```java
import java.util.*;

public class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3 {
    public int minElement(int[] nums) {
        int ans = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int sum = 0;

            while(num > 0) {
                sum += (num % 10);
                num /= 10;
            }

            ans = Math.min(ans, sum);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3300_minimum_element_after_replacement_with_digit_sum/java/Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1Test.java)
- [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3300_minimum_element_after_replacement_with_digit_sum/java/Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2Test.java)
- [`Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3300_minimum_element_after_replacement_with_digit_sum/java/Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
