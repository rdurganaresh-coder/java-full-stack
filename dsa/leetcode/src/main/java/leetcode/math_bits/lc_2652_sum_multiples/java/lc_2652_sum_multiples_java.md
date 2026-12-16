<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2652 — Sum Multiples

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2652** | 🟢 Easy | Math | [`Solution2652_SumMultiples_Approach1.java`](./Solution2652_SumMultiples_Approach1.java) · [`Solution2652_SumMultiples_Approach2.java`](./Solution2652_SumMultiples_Approach2.java) · [`Solution2652_SumMultiples_Approach3.java`](./Solution2652_SumMultiples_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-multiples/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `n`, find the sum of all integers in the range `[1, n]` **inclusive** that are divisible by `3`, `5`, or `7`.

Return _an integer denoting the sum of all numbers in the given range satisfying the constraint._

**Example 1:**
    
    
    **Input:** n = 7
    **Output:** 21
    **Explanation:** Numbers in the range [1, 7] that are divisible by 3, 5, or 7 are 3, 5, 6, 7. The sum of these numbers is 21.
    

**Example 2:**
    
    
    **Input:** n = 10
    **Output:** 40
    **Explanation:** Numbers in the range [1, 10] that are divisible by 3, 5, or 7 are 3, 5, 6, 7, 9, 10. The sum of these numbers is 40.
    

**Example 3:**
    
    
    **Input:** n = 9
    **Output:** 30
    **Explanation:** Numbers in the range [1, 9] that are divisible by 3, 5, or 7 are 3, 5, 6, 7, 9. The sum of these numbers is 30.
    

**Constraints:**

  * `1 <= n <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 O(1) Explained with VENN DIAGRAMS Very Easy to Follow: Full Math Approach; 5 Major Languages — [`Solution2652_SumMultiples_Approach1.java`](./Solution2652_SumMultiples_Approach1.java)

#### 📝 Explanation

**Foreword**

**Problem Rehearsal**

We need to find all nums from `1` to (inclusive) `n` or mathematically $(1 \le x \le n)$ that are divisible by **either** 3, 5 or 7 and take their sum.

With `n=12` this would be

- For 3: `3,6,9,12`
- For 5: `5,10`
- For 7: `7`

Summing all of them gets us the result of 52.

**Intuition**

While it first reminds one of FizzBuzz, we do not actually need simulate by looping through all nums from 1 to n, but can derive a mathematically approach. For the constraints, both work well, however looking at both approaches can still be a valuable thing for other problems and your skillset.

I've already explained the **Gauss sum** numerous times, but here's a short form of it

> The **Gauss sum** is a quick way to find the sum of all integers from $1$ to $n$. Pair the first and last numbers, the second and second-to-last, and so on. Each pair adds up to $n+1$, which gives the formula
>
> $$1+2+\cdots+n=\frac{n(n+1)}{2}$$

We can quickly code it up as a function in our code for later use.

But we can't just use the Gauss function itself, we need to make some observations.

**Mathematical Changes**

Note that our current gauss function only sums up from $1$ to any given $n$ by taking steps of $1$. But for the different multiples we need steps of $3$, $5$ and $7$. If we have

$$
1+2+\cdots+n=\frac{n(n+1)}{2}
$$

and want it for an arbitrary step, in this example for multiples of 3, we can do the following

$$
3 \cdot (1+2+\cdots+n) = 3 \cdot (\frac{n(n+1)}{2})
$$

However this would sum up to $3n$, not $n$. We are summing $3$ three times too often, too often, and too far past $n$ itself, since $3 \cdot n$ overshoots the value we actually want to stop at.

What we actually want is the sum of every multiple of $3$ that is less than or equal to $n$, meaning $3, 6, 9, \dots$ up to the largest multiple of $3$ still $\le n$. The amount of such multiples is exactly floor($\frac{n}{3}$), from now on represented as $\lfloor \frac{n}{3} \rfloor$, so instead of summing $1$ to $n$, we should sum $1$ to $\lfloor \frac{n}{3} \rfloor$ and only then multiply by $3$:

$$
3 \cdot \left(1+2+\cdots+\left\lfloor \frac{n}{3} \right\rfloor\right) = 3 \cdot \frac{\left\lfloor \frac{n}{3} \right\rfloor \cdot \left(\left\lfloor \frac{n}{3} \right\rfloor + 1\right)}{2}
$$

We can update our function to be `gauss(n, step)`: it first divides `n` by `step` to find how many multiples of `step` fit below `n`, applies the plain Gauss formula to that smaller value, and then multiplies the result by `step`.

**DONE!?**

So, we can just add all the function calls for multiples of 3,5 and 7 and return their sum! Nope, we'd have overlapping results. For example we'd sum 15 multiple times, as it appears in the multiples of 3 and 5. Let's visualize it with some Venn Diagrams

| Image | Explanation |
| ----------------------------------------------------------------------- | --- |
|  _Ineedthisforformattinghaha_ | This is our Empty State |
|  | We add `gauss(n, 3)` to our result. The nums inside each cell mean how often each num inside of them has already been used. For now we only have 3, so all cells covered by 3 have been increased by 1 |
|  | We do the same for 5, meaning `gauss(n,5)` is added to result. We now have the first overlap of nums multiples of $3 \cdot 5$ |
|  | Same for `gauss(n,7)`. We now have the first 3-fold overlap |
|  | We start by subtracting the overlap between 3 and 7. Meaning all multiples of the 2: $3 \cdot 7$. As we've learned we get them via our function `gauss(n,3*7)`. We need to subtract the result of the function from our final result |
|  | Same for 5x7: Multiples of $5 \cdot 7$. We subtract our result with `gauss(n, 5*7)` |
|  | Same for 3x5: Multiples of $3 \cdot 5$. We subtract our result with `gauss(n, 3*5)`. Do you notice something about the center? |
|  | BUT attention, with the 3 subtractions we've done, we subtracted one too many times from the center, meaning multiples of 3,5 AND 7. We need to readd this last bit, once again with `gauss(n, 3*5*7)` |

That's it! We have our return value!

---

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/sum-multiples/solutions/8498646/)_

```java
import java.util.*;

public class Solution2652_SumMultiples_Approach1 {
    public int gauss(int n) {
        return (n * (1 + n)) / 2;
    }
}
```

### 💡 Approach 2: Simple ✅ | Clean ✨ | Beats 93% 🔥 | Optimized ⚙️ | Easy to Understand 📘  — [`Solution2652_SumMultiples_Approach2.java`](./Solution2652_SumMultiples_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find the sum of all positive integers up to n that are divisible by at least one of 3, 5, or 7. We need to iterate through the range, check each number for divisibility by any of these three values, and accumulate the sum of qualifying numbers.

**Approach**

We'll use a conditional accumulation strategy:
1. **Range iteration**: Loop through all integers from 1 to n (inclusive)
2. **Multiple divisibility check**: Test if each number is divisible by 3, 5, or 7 using OR logic
3. **Conditional addition**: Add the number to our sum only if it satisfies at least one divisibility condition
4. **Accumulation**: Build up the total sum through successive additions
5. **Final result**: Return the accumulated sum of all qualifying multiples

This approach handles overlapping multiples naturally (like 15, which is divisible by both 3 and 5) since we only add each number once.

**Complexity**

- Time complexity: $$O(n)$$
  We iterate through n numbers once, performing constant-time operations for each.

- Space complexity: $$O(1)$$
  We only use constant extra space for the accumulator variable.

_Explanation source: [original post](https://leetcode.com/problems/sum-multiples/solutions/7235116/)_

```java
import java.util.*;

public class Solution2652_SumMultiples_Approach2 {
    public int sumOfMultiples(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 || i % 5 == 0 || i % 7 == 0) {
                sum += i;
            }
        }
        return sum;
    }
}
```

### 💡 Approach 3: Beats 100%. O(1) in time and space complexity. | JAVA Mathematical solution.  — [`Solution2652_SumMultiples_Approach3.java`](./Solution2652_SumMultiples_Approach3.java)

#### 📝 Explanation

**Intuition**

Uses Gauss's consecutive integer series formula. which is
1 + 2 + 3 + ... n = (n * (n+1))/2, we can extend this for integers with certain gaps like
3 + 6 + 9 + .... + n = 3 * (1 + 2 + 3 + ... + n/3);
if we let the n/3 be the nth num then the sum would be
3 * (n/3 * ((n/3) + 1))/2. and the same goes for the 5 and 7.
i.e sum of 5s = 5 * (n/5 * ((n/5) + 1))/2 and same for 7.
now some numbers might be found in the 3 series and also 5 series so we have to eliminate the repititions. for that we take the multiple of 3 and 5 = 15 and we deduct those numbers that are divisible by 15 from the sum (and i mean all of them) because they would be repeated twice. To do that, we would first need to find the sum of all numbers divisble by 15 and then we subtract that from the sum.
i.e 15 * (n/15 * ((n/15) + 1))/2
And we also have to do this for repitions of 3 and 7 and also repititions of 5 and 7.
i.e 21 * (n/21 * ((n/21) + 1))/2
i.e 35 * (n/35 * ((n/35) + 1))/2

and lastly if there were numbers that are common to all three, and we subtracted them, then we would need to add them again. meaning we would need to sum up all the numbers divisible by (3 * 5 * 7) = 105
and then add them.
i.e 105 * (n/105 * ((n/105) + 1))/2
All this idea can be summed up by this -
n(A ∪ B ∪ C) = n(A) + n(B) + n(C) – n(A ∩ B) - n(B ∩ C) - n(A ∩ C) + n(A ∩ B ∩ C)

Then we're done.

**Approach**

1. Add all the 3's
sum = 3 * ((n/3) * ((n/3) + 1))/2;
2. Add all the 5's
sum += 5 * ((n/5) * ((n/5) + 1))/2;
3. Add all the 7's
sum += 7 * ((n/7) * ((n/7) + 1))/2;
4. Subtract common ones of 3 and 5
sum -= 15 * ((n/15) * ((n/15) + 1))/2; //we're subtracting here
5. Subtract common ones of 3 and 7
sum -= 21 * ((n/21) * ((n/21) + 1))/2; //we're subtracting here
6. Subtract common ones of 5 and 7
sum -= 35 * ((n/35) * ((n/35) + 1))/2; //we're subtracting here
7. Add the all the common ones of all 3, 5 and 7. because we added them in the first three steps and then we subtracted them in the above 3 steps, hence we need to add them again.
sum -= 105 * ((n/105) * ((n/105) + 1))/2; //we're subtracting here

**Complexity**

- Time complexity:
O(1)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/sum-multiples/solutions/6193939/)_

```java
import java.util.*;

public class Solution2652_SumMultiples_Approach3 {
    public int sumOfMultiples(int n) {
        int sum = 0;
        sum += 3 * ((n/3) * ((n/3) + 1))/2;
        sum += 5 * ((n/5) * ((n/5) + 1))/2;
        sum += 7 * ((n/7) * ((n/7) + 1))/2;
        sum -= 15 * ((n/15) * ((n/15) + 1))/2;
        sum -= 21 * ((n/21) * ((n/21) + 1))/2;
        sum -= 35 * ((n/35) * ((n/35) + 1))/2;
        sum += 105 * ((n/105) * ((n/105) + 1))/2;
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2652_SumMultiples_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2652_sum_multiples/java/Solution2652_SumMultiples_Approach1Test.java)
- [`Solution2652_SumMultiples_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2652_sum_multiples/java/Solution2652_SumMultiples_Approach2Test.java)
- [`Solution2652_SumMultiples_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2652_sum_multiples/java/Solution2652_SumMultiples_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
