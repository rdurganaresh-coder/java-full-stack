<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1441 — Build an Array With Stack Operations

### *Stacks & Queues · Array, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1441** | 🟡 Medium | Array, Stack, Simulation | [`Solution1441_BuildAnArrayWithStackOperations_Approach1.java`](./Solution1441_BuildAnArrayWithStackOperations_Approach1.java) · [`Solution1441_BuildAnArrayWithStackOperations_Approach2.java`](./Solution1441_BuildAnArrayWithStackOperations_Approach2.java) | [Open Problem](https://leetcode.com/problems/build-an-array-with-stack-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `target` and an integer `n`.

You have an empty stack with the two following operations:

  * **`"Push"`** : pushes an integer to the top of the stack.
  * **`"Pop"`** : removes the integer on the top of the stack.



You also have a stream of the integers in the range `[1, n]`.

Use the two stack operations to make the numbers in the stack (from the bottom to the top) equal to `target`. You should follow the following rules:

  * If the stream of the integers is not empty, pick the next integer from the stream and push it to the top of the stack.
  * If the stack is not empty, pop the integer at the top of the stack.
  * If, at any moment, the elements in the stack (from the bottom to the top) are equal to `target`, do not read new integers from the stream and do not do more operations on the stack.



Return _the stack operations needed to build_`target` following the mentioned rules. If there are multiple valid answers, return **any of them**.

**Example 1:**
    
    
    **Input:** target = [1,3], n = 3
    **Output:** ["Push","Push","Pop","Push"]
    **Explanation:** Initially the stack s is empty. The last element is the top of the stack.
    Read 1 from the stream and push it to the stack. s = [1].
    Read 2 from the stream and push it to the stack. s = [1,2].
    Pop the integer on the top of the stack. s = [1].
    Read 3 from the stream and push it to the stack. s = [1,3].
    

**Example 2:**
    
    
    **Input:** target = [1,2,3], n = 3
    **Output:** ["Push","Push","Push"]
    **Explanation:** Initially the stack s is empty. The last element is the top of the stack.
    Read 1 from the stream and push it to the stack. s = [1].
    Read 2 from the stream and push it to the stack. s = [1,2].
    Read 3 from the stream and push it to the stack. s = [1,2,3].
    

**Example 3:**
    
    
    **Input:** target = [1,2], n = 4
    **Output:** ["Push","Push"]
    **Explanation:** Initially the stack s is empty. The last element is the top of the stack.
    Read 1 from the stream and push it to the stack. s = [1].
    Read 2 from the stream and push it to the stack. s = [1,2].
    Since the stack (from the bottom to the top) is equal to target, we stop the stack operations.
    The answers that read integer 3 from the stream are not accepted.
    

**Constraints:**

  * `1 <= target.length <= 100`
  * `1 <= n <= 100`
  * `1 <= target[i] <= n`
  * `target` is strictly increasing.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1441_BuildAnArrayWithStackOperations_Approach1.java`](./Solution1441_BuildAnArrayWithStackOperations_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1st Method :- Brute force\uD83D\uDD25**

**Intuition \uD83D\uDE80**

The problem is to build an array `target` using stack operations. To do this, we can start with an empty stack and iterate through the `target` array. For each element in the `target` array, we need to determine whether we should push or pop to match the element in `target`. The intuition is that if the current element in `target` does not match the current element we want to push (denoted by the `current` variable), we can push and pop until they match, and then push the current element. We repeat this process for all elements in the `target` array.

**Approach \uD83D\uDE80**

1. Initialize an empty list `result` to store the stack operations.
2. Initialize a variable `current` to 1. This variable represents the current number that we want to push onto the stack.
3. Iterate through the `target` array.
4. For each element in the `target` array, compare it with the `current` variable:
   - If the current element in `target` is greater than the `current` variable, it means we need to push and pop until they match:
     - While the `current` is less than the current element in `target`, push the current number onto the stack and generate a "Push" operation, then immediately pop to match the current element. Increment the `current` variable.
   - If the current element in `target` matches the `current` variable, simply push the current element onto the stack and increment the `current` variable.
5. Continue this process for all elements in the `target` array.
6. Return the `result` list, which contains the stack operations needed to build the `target` array.

The approach essentially simulates the stack operations required to match the elements in the `target` array and builds the `result` list accordingly. The "Push" and "Pop" operations are generated based on the comparison between the current element in `target` and the `current` variable. This approach is simple and straightforward, but it may not be the most efficient, as it involves multiple "Push" and "Pop" operations in some cases.

**\u2712\uFE0FCode**

**Complexity \uD83D\uDE81**

**\uD83C\uDFF9Time complexity: O(n)**

The time complexity of the code is O(n), where \'n\' is the value of the parameter n. This is because the code iterates through the numbers from 1 to n once, and for each number, it performs constant-time operations to push and pop elements or add elements to the result list. The key loop is based on the length of the target array, which can be at most \'n\' in size. Therefore, the overall time complexity is linear in terms of \'n\'.

**\uD83C\uDFF9Space complexity: O(n)**

The space complexity of the code is O(n), where \'n\' is the size of the `target` array. The space complexity is determined by the size of the `result` list, which stores the operations. In the worst case, the `result` list may contain one operation per element in the `target` array.

---

**2nd Method :- Optimized Approach Using Two Pointers\uD83D\uDD25**

**Intuition \uD83D\uDE80**

The problem asks us to build an array with a given target sequence using a set of allowed operations. The operations include "Push" (add an element to the stack) and "Pop" (remove the element from the stack). To achieve this, we want to simulate the process of building the target sequence.

**Approach \uD83D\uDE80**

1. Initialize two pointers: `targetIndex` and `currentNumber`. `targetIndex` keeps track of the current position in the `target` array, and `currentNumber` represents the numbers from 1 to `n`, where `n` is the input parameter.

2. While `targetIndex` is less than the length of the `target` array (i.e., there are more elements to process in the target array), we continue iterating.

3. Inside the loop, we check if the current element in the `target` array (at index `targetIndex`) matches the `currentNumber`. If they match, it means we want to add the current number to the stack, so we add "Push" to the `operations` list and increment both `targetIndex` and `currentNumber`.

4. If the elements don\'t match, we still want to add the current number to the stack (hence, "Push"), but we also need to remove it immediately (hence, "Pop"). So, we add "Push" followed by "Pop" to the `operations` list to simulate this sequence of operations. We increment only the `currentNumber` pointer in this case.

5. We continue this process until we\'ve processed all elements in the `target` array.

6. Finally, we return the `operations` list, which contains the sequence of operations needed to build the target sequence.

The key idea here is to compare the current element in the `target` array with the `currentNumber`. If they match, we add "Push" and move both pointers. If they don\'t match, we add "Push" and "Pop" to simulate adding the number and immediately removing it from the stack. This approach ensures that we construct the target sequence efficiently.

**\u2712\uFE0FCode**

**Complexity \uD83D\uDE81**

**\uD83C\uDFF9Time complexity: O(n)**

- The code iterates through the `target` array, which has a length of `n`, exactly once.
- For each element in the `target` array, it performs a constant number of operations (push and/or pop).
- Therefore, the time complexity of this code is O(n), where n is the length of the `target` array.

**\uD83C\uDFF9Space complexity: O(n)**

- The space complexity of this code is determined by the space used for the `operations` list.
- The size of the `operations` list can be at most 2n, where n is the length of the `target` array. This is because, in the worst case, for each element in the `target` array, you might have to push and pop, resulting in two operations.
- Therefore, the space complexity is O(n), where n is the length of the `target` array.

---

**3rd Method :- Efficient Method=> Stack\uD83D\uDD25**

**Intuition \uD83D\uDE80**

The problem requires us to construct the `target` array by simulating a series of operations. We have two sequences: `target` and a unique permutation `arr` of `target`. We need to determine the operations required to transform an empty stack into the `target` array using the following operations: "Push" (to insert a new element at the top of the stack) and "Pop" (to remove the element on the top of the stack).

**Approach \uD83D\uDE80**

1. Create an empty stack to simulate the operations and initialize an index, `currentIndex`, to track the progress in the `target` array.

2. Iterate through the numbers from 1 to `n` (where `n` is the maximum number given in the problem). During this iteration, we\'ll determine whether to perform a "Push" operation or a "Push" followed by a "Pop" operation based on the matching between the current number and the `target` array.

3. Inside the loop, check if `currentIndex` is greater than or equal to the length of the `target` array. If this is the case, it means we\'ve processed all elements in the `target` array, and we can exit the loop.

4. If the current number being considered matches the element at `target[currentIndex]`, we add a "Push" operation to the `operations` list, indicating that we are adding this number to the stack. Then, we increment `currentIndex` to move to the next element in the `target` array.

5. If the current number does not match the element at `target[currentIndex]`, we add a "Push" operation to indicate that we are adding this number to the stack, and then we add a "Pop" operation to remove it. This simulates the situation where we add an element to the stack but then remove it because it doesn\'t match the `target` array.

6. Continue this process until we have processed all elements in the `target` array.

7. Return the `operations` list, which now contains the sequence of "Push" and "Pop" operations required to build the `target` array.

The approach leverages a stack to efficiently determine when to add elements to the stack and when to remove them based on the matching between the current number and the `target` array. This results in a list of operations that, when executed, will build the `target` array.

**\u2712\uFE0FCode**

**Complexity \uD83D\uDE81**

**\uD83C\uDFF9Time complexity: O(n)**

The code uses a single loop that iterates from 1 to `n`. For each iteration of the loop, it performs some constant-time operations (e.g., comparisons and list additions). Therefore, the time complexity of the code is O(n), where \'n\' is the value of the parameter `n`.

**\uD83C\uDFF9Space complexity: O(n)**

The space complexity of the code primarily depends on the space used for the `operations` list. In the worst case, when every element from 1 to `n` needs to be pushed onto the stack and then popped, the `operations` list will contain 2 * `n` elements. As a result, the space complexity is O(n) because it grows linearly with the input size `n`.

**Up Vote Guys**

_Explanation source: [original post](https://leetcode.com/problems/build-an-array-with-stack-operations/solutions/4241460/)_

```java
import java.util.*;

public class Solution1441_BuildAnArrayWithStackOperations_Approach1 {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans = new ArrayList();
        int i = 0;
        
        for (int num : target) {
            while (i < num - 1) {
                ans.add("Push");
                ans.add("Pop");
                i++;
            }
            
            ans.add("Push");
            i++;
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1441_BuildAnArrayWithStackOperations_Approach2.java`](./Solution1441_BuildAnArrayWithStackOperations_Approach2.java)

```java
import java.util.*;

public class Solution1441_BuildAnArrayWithStackOperations_Approach2 {
    public List<String> buildArray(int[] target, int n) {
        List<String> res = new ArrayList<>();
        int idx = 0;
        for(int i = 1; i <= n && idx < target.length; i++){
            res.add("Push");
            if(target[idx++] != i){
                res.add("Pop");
                idx--;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1441_BuildAnArrayWithStackOperations_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1441_build_an_array_with_stack_operations/java/Solution1441_BuildAnArrayWithStackOperations_Approach1Test.java)
- [`Solution1441_BuildAnArrayWithStackOperations_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1441_build_an_array_with_stack_operations/java/Solution1441_BuildAnArrayWithStackOperations_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
