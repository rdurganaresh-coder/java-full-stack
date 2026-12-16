[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2652 — Sum Multiples (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2652_SumMultiples_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2652_sum_multiples/Solution2652_SumMultiples_Approach1_test.py) · [`Solution2652_SumMultiples_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2652_sum_multiples/Solution2652_SumMultiples_Approach2_test.py) · [`Solution2652_SumMultiples_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2652_sum_multiples/Solution2652_SumMultiples_Approach3_test.py)

### 🐍 Python 1: 😼 O(1) Explained with VENN DIAGRAMS Very Easy to Follow: Full Math Approach; 5 Major Languages — [`Solution2652_SumMultiples_Approach1.py`](./Solution2652_SumMultiples_Approach1.py)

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

```python
class Solution2652_SumMultiples_Approach1:
    def sumOfMultiples(self, n):
        r = self.gauss(n, 3) + self.gauss(n, 5) + self.gauss(n, 7)
        r -= self.gauss(n, 15) + self.gauss(n, 21) + self.gauss(n, 35)
        r += self.gauss(n, 105)
        return r

    def gauss(self, n, step):
        if step == 1:
            return (n * (n + 1)) // 2
        return step * self.gauss(n // step, 1)
```

### 🐍 Python 2: 🔥 Beats 100% |O(1) solution|Basic Maths| Python3 | Ultra-Fast ⚡ & Crystal Clear Solution 🧠💎 — [`Solution2652_SumMultiples_Approach2.py`](./Solution2652_SumMultiples_Approach2.py)

#### 📝 Explanation

**Approach**

For Solving in O(1), we just need to find sum of all multiples of 3 till number n, sum of all multiples of 5 till number n and sum of all multiples of 7. till number n.

*e.g if **n = 26***
the desired numbers in our sampleset are -
3 6 9 12 15 18 21 24
5 10 15 20 25
7 14 21

We just need to find the sum of these.

Now the question is how will we know that how many multiple of 3, 5 and 7 are there till number n.

We can just get it by -

But you can observe that 15 and 21 are counted twice in this example so we need to remove it once.

See the diagram below, we only want multiples or 3,5 and 7 so in order to make sure that we don't count them twice, we need to remove extra count
- e.g multiple of 3*5 both i.e 15
- e.g multiple of 5*7 both i.e 35
- e.g multiple of 3*7 both i.e 21
- e.g multiple all 3**7* both i.e 105

**We can easily find it imagining a U b U c and use this concept -**

`n(A U B U C) = n(A) + n(B) + n(C) - n(A ∩ B) - n(B ∩ C) - n(A ∩ C) + n(A ∩ B ∩ C).`

And we can find the desired result in just O(1)

**Complexity**

- Time complexity:
$$O(1)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/sum-multiples/solutions/6206751/)_

```python
class Solution2652_SumMultiples_Approach2:
    def sum_of_k_consecutive_multiples_of_x(self, x, k):
        return x * k * (k+1) // 2

    def sumOfMultiples(self, n: int) -> int:
        no_div_by_3 = n // 3
        no_div_by_5 = n // 5
        no_div_by_7 = n // 7

        no_div_by_15 = n // 15
        no_div_by_35 = n // 35
        no_div_by_21 = n // 21

        no_div_by_105 = n // 105

        sum = self.sum_of_k_consecutive_multiples_of_x(3, no_div_by_3) + self.sum_of_k_consecutive_multiples_of_x(5, no_div_by_5) + self.sum_of_k_consecutive_multiples_of_x(7, no_div_by_7) - self.sum_of_k_consecutive_multiples_of_x(15, no_div_by_15) - self.sum_of_k_consecutive_multiples_of_x(35, no_div_by_35) - self.sum_of_k_consecutive_multiples_of_x(21, no_div_by_21) + self.sum_of_k_consecutive_multiples_of_x(105, no_div_by_105)

        return int(sum)
```

### 🐍 Python 3: Simple ✅ | Clean ✨ | Beats 93% 🔥 | Optimized ⚙️ | Easy to Understand 📘  — [`Solution2652_SumMultiples_Approach3.py`](./Solution2652_SumMultiples_Approach3.py)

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

```python
class Solution2652_SumMultiples_Approach3:
    def sumOfMultiples(self, n):
        count = 0
        for i in range(1, n+1):
            if i % 3 == 0 or i % 5 == 0 or i % 7 == 0:
                count += i
        return count
```
