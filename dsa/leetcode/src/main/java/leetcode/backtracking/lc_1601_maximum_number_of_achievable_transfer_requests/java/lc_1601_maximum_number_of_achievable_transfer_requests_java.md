<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1601 — Maximum Number of Achievable Transfer Requests

### *Backtracking · Array, Backtracking, Bit Manipulation, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1601** | 🔴 Hard | Array, Backtracking, Bit Manipulation, Enumeration | [`Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1.java`](./Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1.java) · [`Solution1601_MaximumNumberOfAchievableTransferRequests_Approach2.java`](./Solution1601_MaximumNumberOfAchievableTransferRequests_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-achievable-transfer-requests/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We have `n` buildings numbered from `0` to `n - 1`. Each building has a number of employees. It's transfer season, and some employees want to change the building they reside in.

You are given an array `requests` where `requests[i] = [from_i, to_i]` represents an employee's request to transfer from building `from_i` to building `to_i`.

**All buildings are full** , so a list of requests is achievable only if for each building, the **net change in employee transfers is zero**. This means the number of employees **leaving** is **equal** to the number of employees **moving in**. For example if `n = 3` and two employees are leaving building `0`, one is leaving building `1`, and one is leaving building `2`, there should be two employees moving to building `0`, one employee moving to building `1`, and one employee moving to building `2`.

Return _the maximum number of achievable requests_.

**Example 1:**

![](./images/lc_1601_maximum_number_of_achievable_transfer_requests_img1.jpg)
    
    
    **Input:** n = 5, requests = [[0,1],[1,0],[0,1],[1,2],[2,0],[3,4]]
    **Output:** 5
    **Explantion:** Let's see the requests:
    From building 0 we have employees x and y and both want to move to building 1.
    From building 1 we have employees a and b and they want to move to buildings 2 and 0 respectively.
    From building 2 we have employee z and they want to move to building 0.
    From building 3 we have employee c and they want to move to building 4.
    From building 4 we don't have any requests.
    We can achieve the requests of users x and b by swapping their places.
    We can achieve the requests of users y, a and z by swapping the places in the 3 buildings.
    

**Example 2:**

![](./images/lc_1601_maximum_number_of_achievable_transfer_requests_img2.jpg)
    
    
    **Input:** n = 3, requests = [[0,0],[1,2],[2,1]]
    **Output:** 3
    **Explantion:** Let's see the requests:
    From building 0 we have employee x and they want to stay in the same building 0.
    From building 1 we have employee y and they want to move to building 2.
    From building 2 we have employee z and they want to move to building 1.
    We can achieve all the requests. 

**Example 3:**
    
    
    **Input:** n = 4, requests = [[0,3],[3,1],[1,2],[2,0]]
    **Output:** 4
    

**Constraints:**

  * `1 <= n <= 20`
  * `1 <= requests.length <= 16`
  * `requests[i].length == 2`
  * `0 <= from_i, to_i < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1.java`](./Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The Intuition is to use backtracking approach to explore all possible combinations of taking or not taking transfer requests. It maintains a count of transfer requests and checks if the requests are balanced for each building. The maximum count of transfer requests that satisfies the balanced request condition is returned as the result.

**Explanation**

1. The `maximumRequests` function takes an integer `n` representing the number of buildings and a 2D vector `requests` containing the transfer requests.
2. The function initializes a vector `indegree` of size `n` to keep track of the difference between incoming and outgoing requests for each building. Initially, all values are set to 0.
3. The function then calls the `helper` function with the starting index as 0, the `requests` vector, the `indegree` vector, `n`, and a count variable set to 0.
4. The `helper` function is the main backtracking function. It takes the current `start` index, the `requests` vector, the `indegree` vector, `n`, and the current `count` of transfer requests.
5. If the `start` index is equal to the size of the `requests` vector, it means we have processed all transfer requests. In this case, the function checks if all buildings have balanced requests (i.e., `indegree` values are all 0). If so, it updates the `ans` variable with the maximum count of transfer requests.
6. If the `start` index is not equal to the size of the `requests` vector, the function has two choices: take or not take the current transfer request.
7. If we take the current transfer request, we reduce the `indegree` value of the source building (`requests[start][0]`) by 1 and increase the `indegree` value of the destination building (`requests[start][1]`) by 1. Then, we recursively call the `helper` function with the updated `start` index, `requests`, `indegree`, `n`, and the incremented `count` by 1.
8. After the recursive call, we revert the changes made in step 7 by increasing the `indegree` value of the source building and decreasing the `indegree` value of the destination building. This step represents the "not-take" choice. We then recursively call the `helper` function with the updated `start` index, `requests`, `indegree`, `n`, and the same `count` value.
9. The `helper` function explores all possible combinations of taking or not taking transfer requests, tracking the maximum count of transfer requests (`ans`) that satisfies the balanced request condition.
10. Finally, the `maximumRequests` function returns the maximum count of transfer requests stored in the `ans` variable.

**Complexity**

**Time complexity:** $$ O(2^M * N) $$
**Space complexity:** $$ O(N + M) $$
N is the number of buildings, and M is the number of requests.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-achievable-transfer-requests/solutions/3706092/)_

```java
import java.util.*;

public class Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1 {
    int answer = 0;

    void maxRequest(int[][] requests, int[] indegree, int n, int index, int count) {
        if (index == requests.length) {
            // Check if all buildings have an in-degree of 0.
            for (int i = 0; i < n; i++) {
                if (indegree[i] != 0) {
                    return;
                }
            }
            
            answer = Math.max(answer, count);
            return;
        }
        
        // Consider this request, increment and decrement for the buildings involved.
        indegree[requests[index][0]]--;
        indegree[requests[index][1]]++;
        // Move on to the next request and also increment the count of requests.
        maxRequest(requests, indegree, n, index + 1, count + 1);
        // Backtrack to the previous values to move back to the original state before the second recursion.
        indegree[requests[index][0]]++;
        indegree[requests[index][1]]--;
        
        // Ignore this request and move on to the next request without incrementing the count.
        maxRequest(requests, indegree, n, index + 1, count);
    }
    
    public int maximumRequests(int n, int[][] requests) {
        int[] indegree = new int[n];
        maxRequest(requests, indegree, n, 0, 0);
        
        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1601_MaximumNumberOfAchievableTransferRequests_Approach2.java`](./Solution1601_MaximumNumberOfAchievableTransferRequests_Approach2.java)

```java
import java.util.*;

public class Solution1601_MaximumNumberOfAchievableTransferRequests_Approach2 {
    public int maximumRequests(int n, int[][] requests) {
        int answer = 0;

        for (int mask = 0; mask < (1 << requests.length); mask++) {
            int[] indegree = new int[n];
            int pos = requests.length - 1;
            // Number of set bits representing the requests we will consider.
            int bitCount = Integer.bitCount(mask);

            // If the request count we're going to consider is less than the maximum request 
            // We have considered without violating the constraints; then we can return it cannot be the answer.
            if (bitCount <= answer) {
                continue;
            }

            // For all the 1's in the number, update the array indegree for the building it involves.
            for (int curr = mask; curr > 0; curr >>= 1, pos--) {
                if ((curr & 1) == 1) {
                    indegree[requests[pos][0]]--;
                    indegree[requests[pos][1]]++;
                }
            }

            boolean flag = true;
            // Check if it doesn;t violates the constraints
            for (int i = 0; i < n; i++) {
                if (indegree[i] != 0) {
                    flag = false;
                    break;
                }
            }

            if (flag)  {
                answer = bitCount;
            }
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1601_maximum_number_of_achievable_transfer_requests/java/Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1Test.java)
- [`Solution1601_MaximumNumberOfAchievableTransferRequests_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1601_maximum_number_of_achievable_transfer_requests/java/Solution1601_MaximumNumberOfAchievableTransferRequests_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
