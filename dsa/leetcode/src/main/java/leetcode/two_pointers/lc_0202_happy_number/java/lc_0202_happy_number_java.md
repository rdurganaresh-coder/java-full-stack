<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #202 — Happy Number

### *Sliding Window & Two Pointers · Hash Table, Math, Two Pointers, Floyd's Cycle Finding Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#202** | 🟢 Easy | Hash Table, Math, Two Pointers, Floyd's Cycle Finding Algorithm | [`Solution0202_HappyNumber_Approach1.java`](./Solution0202_HappyNumber_Approach1.java) · [`Solution0202_HappyNumber_Approach2.java`](./Solution0202_HappyNumber_Approach2.java) · [`Solution0202_HappyNumber_Approach3.java`](./Solution0202_HappyNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/happy-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Write an algorithm to determine if a number `n` is happy.

A **happy number** is a number defined by the following process:

  * Starting with any positive integer, replace the number by the sum of the squares of its digits.
  * Repeat the process until the number equals 1 (where it will stay), or it **loops endlessly in a cycle** which does not include 1.
  * Those numbers for which this process **ends in 1** are happy.



Return `true` _if_ `n` _is a happy number, and_ `false` _if not_.

**Example 1:**
    
    
    **Input:** n = 19
    **Output:** true
    **Explanation:**
    1^2 + 9^2 = 82
    8^2 + 2^2 = 68
    6^2 + 8^2 = 100
    1^2 + 0^2 + 0^2 = 1
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** false
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】2 solutions - Using remainder and two pointers — [`Solution0202_HappyNumber_Approach1.java`](./Solution0202_HappyNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

Using remainder.

---

**Solution Video Link**

**[⭐️ 202. Happy Number video is available from here](https://youtu.be/1x2XPCR2YHI)**

Thank you for your support!

---

**Solution 1 - remainder**

I think there two points to solve this question.

---

1. How do you obtain the digit in the ones place?
2. How do you move from the ones place to the tens place?

---

**How do you obtain the digit in the ones place?**

My strategy is to use the remainder after dividing by 10.

For example,

**How do you move from the ones place to the tens place?**

It's similar to the first question but for this question, we use an answer by dividing 10.

For example,

We use those two idea to calculate a happy number.

Let's see one by one.

Current output is `82`. It's not `1`. Let's continue.

Current output is `68`. It's not `1`. Let's continue.

Current output is `100`. It's not `1`. Let's continue.

Current output is `1`.

One more thing, we use `set` to prevent revisiting the same number. If we find the same number in `set`, that means we are in the infinity cycle. In that case, we should return `False`.

Easy!😄
Let's see solution codes!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(log n)$$

In the isHappy function, the sum of the squares of each digit is calculated to generate the next number. Repeating this operation will eventually cause the sequence to converge within a certain range. Specifically, no matter how large the starting number is, continuously calculating the sum of the squares will always cause the sequence to converge to a single-digit or two-digit number.

Due to this convergence, the number of iterations in the while loop is bounded within a certain range. Specifically, the number of iterations until the sequence converges to a single-digit or two-digit number is limited, and this is the constant $$k$$. Therefore, the number of iterations is bounded by a constant, making the time complexity $$O(k)$$.

Since $$O(k)$$ is a small constant, the time complexity can be simplified from $$O(k * log n)$$ to $$O(log n)$$. Here, $$O(log n)$$ represents the time to calculate the sum of the squares of each digit.

- Space complexity: $$O(k)$$

`k` is the number of unique numbers encountered and stored in the visit set before a cycle is detected or the number `1` is found.

**Step by Step Algorithm**

**1. Initialize a Set to Track Visited Numbers**

- **Explanation:** Creates an empty set called `visit` to keep track of numbers that have already been seen during the process. This helps in detecting cycles. By storing previously encountered numbers, the algorithm can identify if it revisits a number, which indicates the presence of a cycle in the sequence. Without this set, the algorithm might enter an infinite loop if the number is part of a cycle.

**2. Define the Helper Function to Get the Next Number**

- **Explanation:** Defines a helper function `get_next_number` that computes the sum of the squares of the digits of `n`. Initializes `output` to 0 to accumulate the result.

**3. Process Each Digit to Calculate the Sum of Squares**

- **Explanation:** This `while` loop processes each digit of `n`:
  - `digit = n % 10` extracts the last digit of `n`.
  - `output += digit ** 2` adds the square of the digit to `output`.
  - `n = n // 10` removes the last digit from `n` by performing integer division by 10.
- This continues until all digits of `n` have been processed.

**4. Return the Calculated Next Number**

- **Explanation:** Returns the computed `output`, which is the sum of the squares of the digits.

**5. Loop Until a Cycle is Detected or the Number is 1**

- **Explanation:**
  - `while n not in visit:` Continues the loop as long as `n` has not been seen before.
  - `visit.add(n)` Adds the current number `n` to the `visit` set.
  - `n = get_next_number(n)` Updates `n` to the next number in the sequence by calling the `get_next_number` function.
  - `if n == 1:` Checks if the updated `n` is 1. If it is, the number is a happy number, so it returns `True`.

**6. Return False if a Cycle is Detected**

- **Explanation:** If the loop exits (which means `n` was found in the `visit` set), it indicates a cycle has been detected and the number is not a happy number, so it returns `False`.

---

**Solution 2 - two pointers**

Solution 2 is based on almost the same idea as Solution 1. How can we quickly find the number 1?

My answer is to use two pointers.

$$1^2$$ + $$9^2$$ = $$82$$
$$8^2$$ + $$2^2$$ = $$68$$
$$6^2$$ + $$8^2$$ = $$100$$
$$1^2$$ + $$0^2$$ + $$0^2$$ = $$1$$

Let's say we have a `slow` pointer and a `fast` pointer.

`slow` pointer move once.
`fast` pointer move twice.

If input is `19`, we will have

Let's move the two pointers. Every time `slow` move once and `fast` move twice.  We stop if both pointers are the same number.

Now `slow` and `fast` pointer are both `1`, that means `19` is a happy number.

Moreover, if `fast` pointer is `1`, we can immediately return `True` **because `1` produces `1`. We know that in the end `slow` pointer will become `1` at some point, because `slow` pointer will touch each number one by one.**

**But why do you use two pointers?**

In solution 1, I use `set` to prevent revisiting the same number. In other word, I try to prevent an infinity looping. I'm trying to achieve the same thing using two pointers.

To prove that, let's see `false` case.

The `fast` pointer touched all numbers and we didn't find `1`.

Now the `slow` pointer and the `fast` pointer are both `20`, **that means the `fast` pointer has calculated all the numbers and looped back around because the `fast` pointer caught up with the `slow` pointer from behind.** That's why we can return `false`.

Easy!😄
Let's see solution codes!

---

**Complexity**

- Time complexity: $$O(log n)$$

- Space complexity: $$O(1)$$

**Step by Step Algorithm**

**Step 1: Define the `get_next_number` Function**

- **Purpose**: This function calculates the next number in the sequence by summing the squares of the digits of the input number `n`.
- **Process**:
  - Initialize `output` to `0`.
  - While `n` is not zero, extract the last digit of `n` using `n % 10`.
  - Square the extracted digit and add it to `output`.
  - Remove the last digit from `n` by performing integer division `n // 10`.
  - Repeat the process until `n` becomes zero.
  - Finally, return `output`, which is the next number in the sequence.

**Step 2: Initialize `slow` and `fast` Pointers**

- **Purpose**: Initialize two pointers, `slow` and `fast`, using the `get_next_number` function.
- **Process**:
  - `slow` is set to the next number of the original input `n`.
  - `fast` is set to the next number of the next number of `n`, meaning it moves twice as fast as `slow`.

**Step 3: Loop Until `slow` Meets `fast`**

- **Purpose**: Use the fast and slow pointer technique (Floyd’s Cycle-Finding Algorithm) to detect if a cycle exists.
- **Process**:
  - As long as `slow` and `fast` are not equal, continue the loop.
  - Check if `fast` has reached `1`. If it has, return `True`, indicating that the number is happy.
  - Move `slow` to the next number.
  - Move `fast` two steps forward by applying `get_next_number` twice.
  - If `slow` and `fast` meet, a cycle is detected, and the loop terminates.

**Step 4: Return the Result**

- **Purpose**: Determine if the input number `n` is a happy number.
- **Process**:
  - After the loop, if `slow` equals `1`, return `True`, indicating that the number is happy.
  - If `slow` is not `1`, return `False`, indicating that the number is not happy.

---

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ 141. Linked List Cycle video is available from here](https://youtu.be/cBs5ko1ye4Q)**

_Explanation source: [original post](https://leetcode.com/problems/happy-number/solutions/6750358/)_

```java
import java.util.*;

public class Solution0202_HappyNumber_Approach1 {
    public boolean isHappy(int n) {
        Set<Integer> visit = new HashSet<>();
        
        while (!visit.contains(n)) {
            visit.add(n);
            n = getNextNumber(n);
            if (n == 1) {
                return true;
            }
        }
        
        return false;
    }

    private int getNextNumber(int n) {
        int output = 0;
        
        while (n > 0) {
            int digit = n % 10;
            output += digit * digit;
            n = n / 10;
        }
        
        return output;
    }
}
```

### 💡 Approach 2: ✅Beats 100% ✅ EASIER THAN YOU THINK😎 — [`Solution0202_HappyNumber_Approach2.java`](./Solution0202_HappyNumber_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
*The problem is based on repeatedly summing the squares of the digits of a number until it either converges to `1` (indicating it is a happy number) or enters a loop. For single-digit numbers less than `10`, only `1 `and `7` can eventually lead to `1`. This serves as the base case for the recursion. For other numbers, the process involves:*

1. *Extracting the digits of the number.*
2. *Squaring each digit and summing them up.*
3. *Repeating the process recursively with the new sum.*

---

**Approach**

<!-- Describe your approach to solving the problem. -->
1. ***Base Case:** If the number is `1` or `7`, return true (happy number).*
2. *If the number is less than `10` and not `1` or `7`, return false (not a happy number).*
3. *Otherwise:*
    - *Calculate the sum of the squares of the digits.*
    - *Recursively call the function with the new sum.*
4. *The recursion will either terminate when `1` or `7` is reached or loop indefinitely for unhappy numbers.*

---

---

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
 $$O(log n)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$ O(log n)$$ *due to the recursion stack*

---

_Explanation source: [original post](https://leetcode.com/problems/happy-number/solutions/6258861/)_

```java
import java.util.*;

public class Solution0202_HappyNumber_Approach2 {
    public boolean isHappy(int n) {
        if(n==1 || n==7) return true;
        else if(n<10) return false;
        else{
            int sum=0;
            while(n>0){
                int temp=n%10;
                sum+= temp*temp;
                n=n/10;
            }
            return isHappy(sum);
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0202_HappyNumber_Approach3.java`](./Solution0202_HappyNumber_Approach3.java)

```java
import java.util.*;

public class Solution0202_HappyNumber_Approach3 {

    public boolean isHappy(int n) {
        if (n == 1 || n == -1) {
            return true;
        }

        Set<Integer> visit = new HashSet<Integer>();

        // compute square until getting duplicate value
        while (!visit.contains(n)) {
            visit.add(n);
            // using helper function to compute the sum of squares
            n = sumOfSquare(n);

            if (n == 1) return true;
        }

        return false;
    }

    public int sumOfSquare(int n) {
        int output = 0;

        while (n != 0) {
            int digit = n % 10;
            digit = digit * digit;
            output += digit;
            n = n / 10;
        }

        return output;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0202_HappyNumber_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0202_happy_number/java/Solution0202_HappyNumber_Approach1Test.java)
- [`Solution0202_HappyNumber_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0202_happy_number/java/Solution0202_HappyNumber_Approach2Test.java)
- [`Solution0202_HappyNumber_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0202_happy_number/java/Solution0202_HappyNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
