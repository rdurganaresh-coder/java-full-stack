[← Back to Dynamic Programming](../../README.md)

# 🧩 #119 — Pascal's Triangle II (Python)

## 📖 Problem Statement

Given an integer `rowIndex`, return the `rowIndex^th` (**0-indexed**) row of the **Pascal's triangle**.

In **Pascal's triangle** , each number is the sum of the two numbers directly above it as shown:

![](../java/images/lc_0119_pascal_s_triangle_ii_img1.gif)

**Example 1:**
    
    
    **Input:** rowIndex = 3
    **Output:** [1,3,3,1]
    

**Example 2:**
    
    
    **Input:** rowIndex = 0
    **Output:** [1]
    

**Example 3:**
    
    
    **Input:** rowIndex = 1
    **Output:** [1,1]
    

**Constraints:**

  * `0 <= rowIndex <= 33`



**Follow up:** Could you optimize your algorithm to use only `O(rowIndex)` extra space?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0119_PascalSTriangleIi_test.py`](../../../../../../test/python/dp/lc_0119_pascal_s_triangle_ii/Solution0119_PascalSTriangleIi_test.py)

### 🐍 Python 1: 【Video】Give me 10 minutes - How we think about a solution - Python JavaScript, Java, C++ — [`Solution0119_PascalSTriangleIi.py`](./Solution0119_PascalSTriangleIi.py)

#### 📝 Explanation

Welcome to my post! This post starts with "How we think about a solution". In other words, that is my thought process to solve the question. This post explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope it is helpful for someone.

**Intuition**

add left number and right number in a previous row

---

**Solution Video**

■ Timeline of the video
`0:04` Key point to solve this question
`0:05` Two key points to solve this question
`0:16` Actually there is a formula for Pascal's Triangle
`0:32` Explain basic idea and the key point
`2:38` Demonstrate real algorithms
`6:39` Coding
`7:43` Time Complexity and Space Complexity

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution.**

First of all there is formula for Pascal's Triangle Recurrence Relation.

Based on the formula, you can implement solution code like this.

But in real interview, it's hard to come up with the formula, so I don't use this solution.

We know that we add left and right numbers in above row, then create a current row.
​
so we iterate the same two rows at the same time but add `[0]` to the first position for one row and add `[0]` to the last position for the other row.

This idea comes from Pascal Tringle Ⅰ. I have a video here.

---

⭐️ Points

Add `[0]` to the first position for one row and add `[0]` to the last position for the other row, because we can prevent out of bounds when we iterate thorugh each row and we can create order of left number and order of right number.

What I'm trying to do is for example, when we create the second row, we need to add left and right number in the first row `[1]`. But how?

When we create the `index 0` number in the second row, left number in the first row is out of bounds.

That's why we add `0` to the first and the last position of the first row.

`[0,1,0]`

so we can calulcate 0 + 1 for `index 0` in the second row.
we can calulcate 1 + 0 for `index 1` in the second row.

in the end, we have `[1,1]`

`0` doesn't afffect result of calculation.

We use this basic idea to this problem.

---

Let's see an example.

First of all, we initialize `row = [1]`, because the frist row in the triangle row is `1`.

After that, we add `[0]` to the first position and the last position respectively.

Now we have

Add each position. In the end we have

Next, add `[0]` to the first and the last.

Add each position. In the end we have

Next, add `[0]` to the first and the last.

Add each position. In the end we have

Let's see real algorithm!

**Algorithm Overview**

1. Initialize a list `row` with a single element, which is 1.
2. Iterate `rowIndex` times, each time calculating the next row using the binomial coefficient recurrence relation and updating the `row`.
3. Return the generated row.

**Detailed Explanation**

1. Start with an initial row containing a single element: [1]. This is the 0th row (rowIndex = 0).

2. For each iteration from 0 to `rowIndex` (exclusive):
   a. Calculate each element of the new row using binomial coefficients.
   b. The element at index `i` in the new row is the sum of the element at index `i` and the element at index `i-1` in the previous row.
   c. Update `row` with the new row for the next iteration.

3. After all iterations, return the `row` which represents the `rowIndex`-th row of Pascal's Triangle.

**Complexity**

- Time complexity: $$O(rowIndex^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(rowIndex)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

---

Thank you for reading my post.

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/parallel-courses-iii/solutions/4180474/video-give-me-10-minutes-how-we-think-about-a-solution/

video

■ Timeline of the video
`0:04` Key point to solve this question
`0:23` Explain the first key point
`1:12` Explain the second key point
`1:39` Demonstrate real algorithms
`6:36` Coding
`10:33` Time Complexity and Space Complexity

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/solutions/4169623/video-give-me-10-minutes-how-we-think-abou-a-solution-python-javascript-java-c/

video

■ Timeline of the video
`0:04` How we think about a solution
`0:05` Two key points to solve this question
`0:21` Explain the first key point
`1:28` Explain the second key point
`2:36` Break down and explain real algorithms
`6:09` Demonstrate how it works
`10:17` Coding
`12:58` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/pascals-triangle-ii/solutions/6750701/)_

```python
class Solution0119_PascalSTriangleIi:
    def getRow(self, rowIndex: int) -> List[int]:
        row = [1]

        for i in range(1, rowIndex + 1):
            next_element = row[i - 1] * (rowIndex - i + 1) // i
            row.append(next_element)

        return row
```
