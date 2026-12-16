[← Back to Trees & Tries](../../README.md)

# 🧩 #341 — Flatten Nested List Iterator (Python)

## 📖 Problem Statement

You are given a nested list of integers `nestedList`. Each element is either an integer or a list whose elements may also be integers or other lists. Implement an iterator to flatten it.

Implement the `NestedIterator` class:

  * `NestedIterator(List<NestedInteger> nestedList)` Initializes the iterator with the nested list `nestedList`.
  * `int next()` Returns the next integer in the nested list.
  * `boolean hasNext()` Returns `true` if there are still some integers in the nested list and `false` otherwise.



Your code will be tested with the following pseudocode:
    
    
    initialize iterator with nestedList
    res = []
    while iterator.hasNext()
        append iterator.next() to the end of res
    return res
    

If `res` matches the expected flattened list, then your code will be judged as correct.

**Example 1:**
    
    
    **Input:** nestedList = [[1,1],2,[1,1]]
    **Output:** [1,1,2,1,1]
    **Explanation:** By calling next repeatedly until hasNext returns false, the order of elements returned by next should be: [1,1,2,1,1].
    

**Example 2:**
    
    
    **Input:** nestedList = [1,[4,[6]]]
    **Output:** [1,4,6]
    **Explanation:** By calling next repeatedly until hasNext returns false, the order of elements returned by next should be: [1,4,6].
    

**Constraints:**

  * `1 <= nestedList.length <= 500`
  * The values of the integers in the nested list is in the range `[-10^6, 10^6]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0341_FlattenNestedListIterator_test.py`](../../../../../../test/python/trees/lc_0341_flatten_nested_list_iterator/Solution0341_FlattenNestedListIterator_test.py)

### 🐍 Python 1: 【Video】Give me 10 minutes - How we think about a solution - Python, Javascript, Java, C++ — [`Solution0341_FlattenNestedListIterator.py`](./Solution0341_FlattenNestedListIterator.py)

#### 📝 Explanation

**Intuition**

Using stack

---

**Solution Video**

■ Timeline of the video
`0:04` 2 Keys to solve this question
`0:18` Explain the first key point
`0:45` Explain the first key point
`1:27` Explain the second key point
`5:44` Coding
`9:39` Time Complexity and Space Complexity

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

Examples in the description is a little bit easy to understand because they use the same numbers like `[1,1]`, so let's see this example.

In this case output should be `[3,2,4,5,1,6]`.

---

※ Caution

I will explain how we can sort input list. Real data is not just number, they have more completed structure.

For example,

I want to focus on how we can sort data, so that's why I use simple numbers instead of NestedInteger

---

We have two difficulties for this quesition

---
- How can we deal with eariler indices first?
- How can we deal with nested list?
---

**How can we deal with eariler indices first?**

The first thing I came up with in my mind is to use `stack` because it is `Last In First Out` data structure, so it doesn't affect order of the other elements if we deal with only the last element in `stack`.

In that case, point is

---

⭐️ Points

We should put input list into `stack` with reverse order in the same level.

---

That's because we want to deal with `3` at first, seems like it's easy if we have reverse order of input list in `stack`.

**How can we deal with nested list? What is the same level?**

First of all, ignore the most outside open and close square bracket, so

In that case, single list is the same as a single integer.

We can deal with this single list like `1` or `6`, because just iterating thorugh reversed list one by one then done.

When we put the `[3,2,[4,5]],1,6` into `stack`, we should reverse them. In the end,

Let's focus on only `[3,2,[4,5]]`. Ignore the most outside open and close square bracket.

This is the same story. we can deal with `[4,5]` as the same level list `3` or `2`, so when we put the `3,2,[4,5]` into `stack`, we should reverse them.

In that case, we put like this.

But we have still list `[4,5]`, so when we find list, just reverse them before we put the list into stack.

In the end, If we have all input numbers in `stack`, the order of the numbers should be

That is completely opposite of output `[3,2,4,5,1,6]`. All we have to do is to pop numbers from the end by prepared function `getInteger() `.

---

⭐️ Points

- Reverse input list and put them into stack
- When we find the nested list, reverse them and put into stack

---

**Algorithm Overview:**

The code implements a nested list iterator using the provided `NestedInteger` class. The iterator is initialized with a nested list, and it provides two methods: `next` to retrieve the next integer in the flattened list, and `hasNext` to check if there are more integers to retrieve.

The code uses a stack to manage the elements in the nested list in a flattened order. The stack stores `NestedInteger` objects, and it follows a depth-first traversal of the nested structure.

**Detailed Explanation:**

1. Initialize an empty stack to hold `NestedInteger` objects.

2. In the `__init__` constructor:
   - Iterate over the elements of the input `nestedList` in reverse order (from the last element to the first element).
   - For each element in `nestedList`:
     - Append the element to the `stack`. This order ensures that the first element in `nestedList` will be at the top of the stack.

3. In the `next` method:
   - Pop the last `NestedInteger` object from the `stack`.
   - Call the `getInteger` method on the popped object to retrieve the integer value.
   - Return the integer value.

4. In the `hasNext` method:
   - While the `stack` is not empty:
     - Get the last `NestedInteger` object from the `stack` (without removing it) and store it in the `current` variable.
     - Check if `current` is an integer using the `isInteger` method. If it is, return `True` because there is an integer to retrieve.
     - If `current` is not an integer, it's a nested list:
       - Pop `current` from the `stack`.
       - Get the nested list using the `getList` method on `current`.
       - Iterate over the elements of the nested list in reverse order and push them onto the `stack`. This ensures that the elements from the nested list will be processed before other elements.
   - If the `stack` becomes empty and no integer is found, return `False`.

5. When you create a `NestedIterator` object and call its methods to retrieve elements, it will follow the logic above to flatten the nested list and return the elements in the correct order.

The key idea is to use a stack to manage the traversal of the nested list, pushing nested lists onto the stack and popping them when they are fully processed to ensure that elements are processed in the correct order during iteration.

---

**Complexity**

- Time complexity:
    - init: $$O(N)$$
        - initializes the iterator by adding all elements from the nestedList to the stack in reverse order. This operation takes $$O(N)$$ time, where N is the total number of elements in the nested list.
    - next: $$O(1)$$
    - hasNext: $$O(N)$$
        - The hasNext method involves a while loop that pops elements from the stack until an integer is found or the stack becomes empty. In the worst case, this could take $$O(N)$$ time, where N is the number of elements in the nested list.

- Space complexity: $$O(N)$$
In the worst case, we have all numbers in `stack`

---

Thank you for reading my post.

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/constrained-subsequence-sum/solutions/4191844/video-give-me-10-minutes-how-we-think-about-a-solution-python-javascript-java-c/

video

■ Timeline of the video
`0:04` Explain a few basic idea
`3:21` What data we should put in deque?
`5:10` Demonstrate how it works
`13:27` Coding
`16:03` Time Complexity and Space Complexity

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/backspace-string-compare/solutions/4184137/video-give-me-10-minutes-how-we-think-about-a-solution-python-javascript-java-c/

video

■ Timeline of the video
`0:04` Stack solution code
`0:23` Explain key point with O(1) space
`1:12` Consider 4 cases
`3:14` Coding
`7:20` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/flatten-nested-list-iterator/solutions/6732118/)_

```python
class NestedIterator:
    def __init__(self, nestedList: [NestedInteger]):
        self.stack = []
        # Add the nestedList to the stack in reverse order
        for i in range(len(nestedList) - 1, -1, -1):
            self.stack.append(nestedList[i])        

    def next(self) -> int:
        return self.stack.pop().getInteger()        

    def hasNext(self) -> bool:
        # Flatten the list by popping elements from the stack until we find an integer
        while self.stack:
            current = self.stack[-1]
            if current.isInteger():
                return True

            # If it's a list, pop it and push its elements in reverse order
            self.stack.pop()
            nested_list = current.getList()
            for i in range(len(nested_list) - 1, -1, -1):
                self.stack.append(nested_list[i])

        return False
```
