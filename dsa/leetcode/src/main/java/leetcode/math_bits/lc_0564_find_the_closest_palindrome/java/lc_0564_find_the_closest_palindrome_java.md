<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #564 — Find the Closest Palindrome

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#564** | 🔴 Hard | Math, String | [`Solution0564_FindTheClosestPalindrome_Approach1.java`](./Solution0564_FindTheClosestPalindrome_Approach1.java) · [`Solution0564_FindTheClosestPalindrome_Approach2.java`](./Solution0564_FindTheClosestPalindrome_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-closest-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `n` representing an integer, return _the closest integer (not including itself), which is a palindrome_. If there is a tie, return _**the smaller one**_.

The closest is defined as the absolute difference minimized between two integers.

**Example 1:**
    
    
    **Input:** n = "123"
    **Output:** "121"
    

**Example 2:**
    
    
    **Input:** n = "1"
    **Output:** "0"
    **Explanation:** 0 and 2 are the closest palindromes but we return the smallest which is 0.
    

**Constraints:**

  * `1 <= n.length <= 18`
  * `n` consists of only digits.
  * `n` does not have leading zeros.
  * `n` is representing an integer in the range `[1, 10^18 - 1]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0564_FindTheClosestPalindrome_Approach1.java`](./Solution0564_FindTheClosestPalindrome_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

First, we need to understand what the problem is asking. Lets say we are Given a string representation of a number, we\'re asked to find the closest palindrome to that number, excluding the number itself. If there\'s a tie (two palindromes equally close), we should return the smaller one. The "closest" is defined by the smallest absolute difference between the given number and the palindrome.

>The constraints are very important to consider:
    1. The input string length is between 1 and 18 characters.
    2. The input consists only of digits.
    3. There are no leading zeros.
    4. The number represented is between 1 and  $10 ^{18}$ - 1

By just looking at these constraints  we can tell that we\'re dealing with potentially very large numbers, which also explains why the input is given as a string. We\'ll use long integers in our calculations since we need to be careful about integer overflow.

Now, let\'s think about palindromes. What makes a number a palindrome? It reads the same forwards and backwards. For example, 12321 is a palindrome.

 This structure tell us that we can focus on the left half of the number (which we\'ll call the "palindrome root") and use it to generate the full palindrome.

 for a palindrome like 12321, the next larger palindrome is 12421, and the next smaller is 12221. This pattern holds for both odd and even-length palindromes. This means that we can generate candidate palindromes by using left half of the number

My First approach had some limitations it was failing a lot of edge cases. It was handling several special cases separately, which made my code more complex plus It also wasn\'t considering all possible nearest palindromes in some cases for ex consider that we\'re dealing with numbers up to 18 digits long. That\'s a range from 1 to 999,999,999,999,999,999! We can\'t simply generate all palindromes and check which one is closest. That would take far too long. We need to be think about this. So in this approach, I\'ll consider five candidate palindromes:

>1. The palindrome formed by the left half of the number as is.
>2. The palindrome formed by decrementing the left half of the number.
>3. The palindrome formed by incrementing the left half of the number.
>4. The number with all 9\'s that has one digit less than the input.
>5. The number with all 0\'s and 1\'s at the ends that has one digit more than the input.

Why these five candidates? Let\'s think about it:

1-3: These cover the cases where the nearest palindrome is close to the original number. By considering the current left half and its incremented and decremented versions, we cover a range of nearby palindromes. So in simple terms the closest palindrome is likely to be very near our original number. By considering these three options, we\'re exploring the immediate neighborhood of our number in the world of palindromes.

4: This covers cases where the nearest palindrome might be a "9" palindrome just below our number. For example, if our number is 1000, the nearest smaller palindrome is 999.

5: This covers cases where the nearest palindrome might be just above our number with an additional digit. For example, if our number is 999, the nearest larger palindrome is 1001.

These cases (4 and 5) occur when we\'re near a "boundary" where the number of digits changes. To handle these, we need to consider two more special cases:
>  The number with all 9\'s that has one digit less than our original number
> The number with all 0\'s (and 1\'s at the ends) that has one more digit than our original number

Since we are considering these five candidates, we are making sure that we don\'t miss any potential nearest palindromes, regardless of  what the input number\'s structure is.

Another thing to note here is that we can generate palindromes by manipulating just the left half of the number. This is because the right half is always a mirror of the left half (with a possible middle digit for odd-length palindromes).

Now we need to generate these palindromes, compare them to find the closest one, and handle all the edge cases correctly. We need to be careful about numbers at the boundaries (like 1, 10, 11, etc.) and make sure our solution works for all possible inputs within the given constraints. This approach is better because it works for any number in our range, whether it\'s small like 11 or massive like 999,999,999,999,999,999. We\'re not generating all palindromes; we\'re smartly picking just a few candidates that are most likely to be the answer.

**Approach**

**1. Handle special cases for small numbers:**

   -  If the number is 1-10, the closest palindrome is always the previous number. For example, for 6, it\'s 5; for 10, it\'s 9.
-  If the number is 11, the closest palindrome is 9.

>We handle these separately because they don\'t follow the general pattern we\'ll use for larger numbers.

**2. Calculate the length of the input number and extract the left half:**

   For our main algorithm, we start by extracting the left half of our number. If the number has an odd number of digits, we include the middle digit in this left half.

For example:
- For "12345", the left half would be "123"
- For "1234", the left half would be "12"
>We use (length + 1) / 2 to handle both odd and even length numbers correctly.

**3. Generate the five candidate palindromes:**

1. The palindrome formed by the left half as is
2. The palindrome formed by decrementing the left half
3. The palindrome formed by incrementing the left half
4. The number with all 9\'s that has one digit less than our input
5. The number with 1 followed by 0\'s and ending with 1, with one more digit than our input

>To generate palindromes from the left half, we use a helper function. This function takes the left half, creates a palindrome from it, and handles both odd and even-length numbers correctly.
   The generatePalindrome function (which we\'ll define later) creates a palindrome from the left half.

**4. Find the nearest palindrome:**

>Once we have our candidates, we compare each of them to our original number. We\'re looking for the one with the smallest absolute difference from our original number.
If two palindromes have the same difference, we choose the smaller one, as per the problem requirements.

**5. Return the result:**

Now, let\'s define the generatePalindrome function:

This function works as follows:
- It starts with the left half of the palindrome.
- If the length is odd, it removes the last digit of the left half (which will be the middle digit of the palindrome).

    >while leftHalf > 0:
       palindrome = palindrome * 10 + leftHalf % 10
       leftHalf = leftHalf / 10

-  It then mirrors the remaining digits to create the right half of the palindrome.
    -  `leftHalf % 10`: This extracts the last digit of `leftHalf`.
    - `palindrome * 10 + leftHalf % 10`: We\u2019re shifting the current digits in `palindrome` to the left This  mirrors the digit to the other side of the palindrome.
    - `leftHalf = leftHalf / 10`: This removes the last digit from `leftHalf`, preparing it for the next iteration.
    This process repeats until all digits of leftHalf have been mirrored. The result is a full palindrome formed by reflecting leftHalf

The key to this approach is considering all possible nearest palindromes efficiently. By generating just five candidates, we cover all cases:

1. The palindrome formed by decrementing the left half covers cases where the nearest palindrome is slightly smaller.
2. The palindrome formed by the left half as-is covers cases where the nearest palindrome is very close to the original number.
3. The palindrome formed by incrementing the left half covers cases where the nearest palindrome is slightly larger.
4. The all-9s number with one less digit covers cases like 1000, where 999 is the nearest palindrome.
5. The number with 1 and trailing 0s with one more digit covers cases like 999, where 1001 is the nearest palindrome.

It works for both odd and even length numbers and correctly handles edge cases at the boundaries of the input range.

**Complexity**

- **Time complexity: O(1)**
>Well TBH its O(log n) where n is the input number. This is because we\'re primarily working with the digits of the number, and the number of digits is logarithmic in the value of the number. The generatePalindrome function runs in O(log n) time, and we call it a constant number of times.

- **Space complexity: O(1)**.
>We\'re using a constant amount of extra space (the candidates array is always size 5), but we need O(log n) space to store the string representation of the number and the result.

In a general context (without these input constraints), both the TC and SC  would be O(log n), But here Problem\'s constraints create an effective "ceiling" on the input size So dont get confused when the leetcode engine show it as O(1).

**Better to skip this.**

**1. Palindrome Structure and Reflection**

For any positive integer $n$ (where $1 \\leq n \\leq 10^{18} - 1$), the nearest palindromic number (excluding $n$ itself if it\'s already a palindrome) is one of the following five candidates:

1. $P_1$: The palindrome formed by decrementing the left half of $n$ by 1 and mirroring it.
2. $P_2$: The palindrome formed by the left half of $n$ as is and mirroring it.
3. $P_3$: The palindrome formed by incrementing the left half of $n$ by 1 and mirroring it.
4. $P_4$: The smallest palindrome larger than $10^{\\text{len}(n)}$.
5. $P_5$: The largest palindrome smaller than $10^{\\text{len}(n)-1}$.

Where $\\text{len}(n)$ is the number of digits in $n$.

A palindrome is a number that reads the same forward and backward. For any given number `n` with `d` digits, we can divide `n` into two halves:
- **Left Half (`L`)**: The first ${\\lceil\\frac{d}{2} \\rceil}$ digits.
- **Right Half (`R`)**: The remaining $\\lfloor\\frac{d}{2} \\rfloor$ digits, which are the mirror image of the left half.

Mathematically, if `n` is a palindrome, then:
$n = L \\times 10^{\\lfloor \\frac{d}{2} \\rfloor} + \\text{reverse}(L)$
where `reverse(L)` is the reverse of the left half.

**2. Key Observations About Palindromes**

1. **Generation of Palindromes from Left Half**:
   - The closest palindrome to any given number `n` can be derived by altering the left half `L` slightly and reflecting it.
   - For a given `L`, we consider three key palindromes:
     - **Equal Palindrome**: Reflect `L` as it is.
     - **Higher Palindrome**: Increment `L` by 1, then reflect.
     - **Lower Palindrome**: Decrement `L` by 1, then reflect.

2. **Boundary Conditions**:
   - For numbers like `999`, the closest palindromes can jump to a different order of magnitude (e.g., `1001`).
   - Similarly, numbers like `1000` may have their closest palindrome in the lower order (e.g., `999`).
   - To handle these cases, we include two additional candidates:
     - The largest palindrome with one less digit: $10^{d-1} - 1$
     - The smallest palindrome with one more digit: $10^d + 1$

**3. Proof of Optimality in Candidate Selection**

**Generating Five Palindrome Candidates**

1. **Lower Palindrome** ($P_1$):
   $P_1 = (L - 1) \\times 10^{\\lfloor \\frac{d}{2} \\rfloor} + \\text{reverse}(L - 1)$
   This palindrome is slightly smaller than `n`, and it might be the closest if `n` is just above a midpoint between two palindromes.

2. **Equal Palindrome** ($P_2$):
   $P_2 = L \\times 10^{\\lfloor \\frac{d}{2} \\rfloor} + \\text{reverse}(L)$
   This palindrome has the same order of magnitude as `n` and is typically close to `n`.

3. **Higher Palindrome** ($P_3$):
   $P_3 = (L + 1) \\times 10^{\\lfloor \\frac{d}{2} \\rfloor} + \\text{reverse}(L + 1)$
   This palindrome is slightly larger than `n`, and it might be the closest if `n` is just below a midpoint between two palindromes.

4. **Smallest Palindrome with One More Digit** ($P_5$):
   $P_4 = 10^d + 1$
   This handles cases where `n` is just below a palindrome that has one more digit (e.g., 999, where 1001 is the closest palindrome).

5. **Largest Palindrome with One Less Digit** ($P_4$):
   $P_5 = 10^{d-1} - 1$
   This handles cases where `n` is just above a power of 10 (e.g., 1000, where 999 is the closest palindrome).

**4. Proving Minimum Distance**

Given the five palindrome candidates $P_1$, $P_2$, $P_3$, $P_4$, and $P_5$, we need to show that the closest palindrome to `n` is always among these.

Mathematically, the closest palindrome $P_{min}$ is defined as:

$P_{min} = \\min_{all P} |n - P|$

where `P` is any possible palindrome.

**Proof**

1. **Exhaustive Coverage**: Our five candidates cover all possible cases:
   - $P_1$, $P_2$, and $P_3$ cover all palindromes with the same number of digits as `n`.
   - $P_4$ covers the case where the closest palindrome has one less digit.
   - $P_5$ covers the case where the closest palindrome has one more digit.

2. **Optimality within Same Digit Count**:
    Any palindrome $P$ with $d$ digits must have a left half that is either $L-1$, $L$, or $L+1$:

    - If the left half were $L-2$ or smaller, $|n - P| > |n - P_1|$
    - If the left half were $L+2$ or larger, $|n - P| > |n - P_3|$

    Therefore, $P_1$, $P_2$, and $P_3$ cover all optimal possibilities within the same digit count.

3. **Optimality across Digit Boundaries**:
    - $P_4$ is the smallest possible palindrome with $d+1$ digits
    - $P_5$ is the largest possible palindrome with $d-1$ digits
    - Any palindrome with $d-2$ or fewer digits would be further from $n$ than $P_5$
    - Any palindrome with $d+2$ or more digits would be further from $n$ than $P_4$
4. **Distance Calculation and Comparison**:
   - For each candidate palindrome $P_i$, we calculate $|n - P_i|$.
        The nearest palindrome $P_{min}$ is defined as:

        $P_{min} = \\arg\\min_{P \\in \\{P_1, P_2, P_3, P_4, P_5\\}} |n - P|$

        In case of a tie (i.e., two palindromes at equal distance), we choose the smaller one.
   - If $| n - P_{low}|$ $<=$ $| n - P_{high}|$ and  $| n - P_{low}|$ $<=$  $| n - P_{equal}|$, then $P_{low}$ is the closest.
   -  The palindrome with the smallest difference is the closest.

This approach guarantees finding the closest palindrome for any given number within the specified range $(1 \u2264 n \u2264 10^{18} - 1)$. We are considering a carefully chosen set of five candidates that cover all possible cases, including edge cases at digit boundaries. The mathematical structure of palindromes allows us to generate these candidates by manipulating only the left half of the number, resulting in an algorithm with O(log n) time complexity.

_Explanation source: [original post](https://leetcode.com/problems/find-the-closest-palindrome/solutions/5675172/)_

```java
import java.util.*;

public class Solution0564_FindTheClosestPalindrome_Approach1 {

    public String nearestPalindromic(String n) {
        int len = n.length();
        int i = len % 2 == 0 ? len / 2 - 1 : len / 2;
        long firstHalf = Long.parseLong(n.substring(0, i + 1));
        /* 
        Generate possible palindromic candidates:
        1. Create a palindrome by mirroring the first half.
        2. Create a palindrome by mirroring the first half incremented by 1.
        3. Create a palindrome by mirroring the first half decremented by 1.
        4. Handle edge cases by considering palindromes of the form 999... 
           and 100...001 (smallest and largest n-digit palindromes).
        */
        List<Long> possibilities = new ArrayList<>();

        possibilities.add(halfToPalindrome(firstHalf, len % 2 == 0));
        possibilities.add(halfToPalindrome(firstHalf + 1, len % 2 == 0));
        possibilities.add(halfToPalindrome(firstHalf - 1, len % 2 == 0));
        possibilities.add((long) Math.pow(10, len - 1) - 1);
        possibilities.add((long) Math.pow(10, len) + 1);

        // Find the palindrome with minimum difference, and minimum value.
        long diff = Long.MAX_VALUE, res = 0, nl = Long.parseLong(n);
        for (long cand : possibilities) {
            if (cand == nl) continue;
            if (Math.abs(cand - nl) < diff) {
                diff = Math.abs(cand - nl);
                res = cand;
            } else if (Math.abs(cand - nl) == diff) {
                res = Math.min(res, cand);
            }
        }

        return String.valueOf(res);
    }

    private long halfToPalindrome(long left, boolean even) {
        // Convert the given half to palindrome.
        long res = left;
        if (!even) left = left / 10;
        while (left > 0) {
            res = res * 10 + (left % 10);
            left /= 10;
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0564_FindTheClosestPalindrome_Approach2.java`](./Solution0564_FindTheClosestPalindrome_Approach2.java)

```java
import java.util.*;

public class Solution0564_FindTheClosestPalindrome_Approach2 {

    // Convert to palindrome keeping first half constant.
    private long convert(long num) {
        String s = Long.toString(num);
        int n = s.length();
        int l = (n - 1) / 2, r = n / 2;
        char[] sArray = s.toCharArray();
        while (l >= 0) {
            sArray[r++] = sArray[l--];
        }
        return Long.parseLong(new String(sArray));
    }

    // Find the previous palindrome, just smaller than n.
    private long previousPalindrome(long num) {
        long left = 0, right = num;
        long ans = Long.MIN_VALUE;
        while (left <= right) {
            long mid = (right - left) / 2 + left;
            long palin = convert(mid);
            if (palin < num) {
                ans = palin;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    // Find the next palindrome, just greater than n.
    private long nextPalindrome(long num) {
        long left = num, right = (long) 1e18;
        long ans = Long.MIN_VALUE;
        while (left <= right) {
            long mid = (right - left) / 2 + left;
            long palin = convert(mid);
            if (palin > num) {
                ans = palin;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }

    public String nearestPalindromic(String n) {
        long num = Long.parseLong(n);
        long a = previousPalindrome(num);
        long b = nextPalindrome(num);
        if (Math.abs(a - num) <= Math.abs(b - num)) {
            return Long.toString(a);
        }
        return Long.toString(b);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0564_FindTheClosestPalindrome_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0564_find_the_closest_palindrome/java/Solution0564_FindTheClosestPalindrome_Approach1Test.java)
- [`Solution0564_FindTheClosestPalindrome_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0564_find_the_closest_palindrome/java/Solution0564_FindTheClosestPalindrome_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
