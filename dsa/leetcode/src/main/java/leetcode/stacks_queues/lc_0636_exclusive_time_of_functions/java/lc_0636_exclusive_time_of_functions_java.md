<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #636 — Exclusive Time of Functions

### *Stacks & Queues · Array, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#636** | 🟡 Medium | Array, Stack | [`Solution0636_ExclusiveTimeOfFunctions_Approach1.java`](./Solution0636_ExclusiveTimeOfFunctions_Approach1.java) · [`Solution0636_ExclusiveTimeOfFunctions_Approach2.java`](./Solution0636_ExclusiveTimeOfFunctions_Approach2.java) · [`Solution0636_ExclusiveTimeOfFunctions_Approach3.java`](./Solution0636_ExclusiveTimeOfFunctions_Approach3.java) | [Open Problem](https://leetcode.com/problems/exclusive-time-of-functions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

On a **single-threaded** CPU, we execute a program containing `n` functions. Each function has a unique ID between 0 and `n - 1`.

Function calls are **stored in a[call stack](https://en.wikipedia.org/wiki/Call_stack)**: when a function call starts, its ID is pushed onto the stack, and when a function call ends, its ID is popped off the stack. The function whose ID is at the top of the stack is **the current function being executed**. Each time a function starts or ends, we write a log with the ID, whether it started or ended, and the timestamp.

You are given a list `logs`, where `logs[i]` represents the `i^th` log message formatted as a string `"{function_id}:{"start" | "end"}:{timestamp}"`. For example, `"0:start:3"` means a function call with function ID 0 **started at the beginning** of timestamp 3, and `"1:end:2"` means a function call with function ID 1 **ended at the end** of timestamp 2. Note that a function can be called **multiple times, possibly recursively**.

A function's **exclusive time** is the sum of execution times for all function calls in the program. For example, if a function is called twice, one call executing for 2 time units and another call executing for 1 time unit, the **exclusive time** is `2 + 1 = 3`.

Return _the**exclusive time** of each function in an array, where the value at the _`i^th` _index represents the exclusive time for the function with ID_`i`.

**Example 1:**

![](./images/lc_0636_exclusive_time_of_functions_img1.png)
    
    
    **Input:** n = 2, logs = ["0:start:0","1:start:2","1:end:5","0:end:6"]
    **Output:** [3,4]
    **Explanation:**
    Function 0 starts at the beginning of time 0, then it executes 2 for units of time and reaches the end of time 1.
    Function 1 starts at the beginning of time 2, executes for 4 units of time, and ends at the end of time 5.
    Function 0 resumes execution at the beginning of time 6 and executes for 1 unit of time.
    So function 0 spends 2 + 1 = 3 units of total time executing, and function 1 spends 4 units of total time executing.
    

**Example 2:**
    
    
    **Input:** n = 1, logs = ["0:start:0","0:start:2","0:end:5","0:start:6","0:end:6","0:end:7"]
    **Output:** [8]
    **Explanation:**
    Function 0 starts at the beginning of time 0, executes for 2 units of time, and recursively calls itself.
    Function 0 (recursive call) starts at the beginning of time 2 and executes for 4 units of time.
    Function 0 (initial call) resumes execution then immediately calls itself again.
    Function 0 (2nd recursive call) starts at the beginning of time 6 and executes for 1 unit of time.
    Function 0 (initial call) resumes execution at the beginning of time 7 and executes for 1 unit of time.
    So function 0 spends 2 + 4 + 1 + 1 = 8 units of total time executing.
    

**Example 3:**
    
    
    **Input:** n = 2, logs = ["0:start:0","0:start:2","0:end:5","1:start:6","1:end:6","0:end:7"]
    **Output:** [7,1]
    **Explanation:**
    Function 0 starts at the beginning of time 0, executes for 2 units of time, and recursively calls itself.
    Function 0 (recursive call) starts at the beginning of time 2 and executes for 4 units of time.
    Function 0 (initial call) resumes execution then immediately calls function 1.
    Function 1 starts at the beginning of time 6, executes 1 unit of time, and ends at the end of time 6.
    Function 0 resumes execution at the beginning of time 7 and executes for 1 unit of time.
    So function 0 spends 2 + 4 + 1 = 7 units of total time executing, and function 1 spends 1 unit of total time executing.
    

**Constraints:**

  * `1 <= n <= 100`
  * `2 <= logs.length <= 500`
  * `0 <= function_id < n`
  * `0 <= timestamp <= 10^9`
  * No two start events will happen at the same timestamp.
  * No two end events will happen at the same timestamp.
  * Each function has an `"end"` log for each `"start"` log.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Solution with Diagrams in Short Video - JavaScript, C++, Java, Python — [`Solution0636_ExclusiveTimeOfFunctions_Approach1.java`](./Solution0636_ExclusiveTimeOfFunctions_Approach1.java)

```java
import java.util.*;

public class Solution0636_ExclusiveTimeOfFunctions_Approach1 {
    public int[] exclusiveTime(int n, List<String> logs) {
        Deque<Event> stack = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>(Collections.nCopies(n, 0));
        
        for (String content : logs) {
            // Extract the log details from the content(string)
            Event event = new Event(content);
            if (event.getIsStart()) {
                // Push the event details to the stack
                stack.push(event);
            } else {
                // Pop the log details from the stack
                Event top = stack.pop();
                // Add the execution time of the current function to the actual result
                result.set(top.getId(), result.get(top.getId()) + (event.getTime() - top.getTime() + 1));
                // If the stack is not empty, subtract the current child //
// function execution time
                // from the parent function
                if (!stack.isEmpty()) {
                    result.set(stack.peek().getId(),
                            result.get(stack.peek().getId()) - (event.getTime() - top.getTime() + 1));
                }
            }
        }
        
        // Convert List<Integer> to int[]
        int[] resultArray = new int[n];
        for (int i = 0; i < n; i++) {
            resultArray[i] = result.get(i);
        }
        
        return resultArray;
    }
}

public class Event {
    private int id;
    private boolean isStart;
    private int time;

    public Event(String content) {
        String[] strs = content.split(":");
        this.id = Integer.parseInt(strs[0]);
        this.isStart = strs[1].equals("start");
        this.time = Integer.parseInt(strs[2]);
    }

    public int getId() {
        return this.id;
    }

    public boolean getIsStart() {
        return this.isStart;
    }

    public int getTime() {
        return this.time;
    }
}
```

### 💡 Approach 2: 🚀(Beats 98.63%)🔥 | Stack + Timestamp Trick | Exclusive Time of Functions — [`Solution0636_ExclusiveTimeOfFunctions_Approach2.java`](./Solution0636_ExclusiveTimeOfFunctions_Approach2.java)

#### 📝 Explanation

**🌟 Intuition**

Each log tells you whether a function **starts** or **ends**. When a function runs, all others pause.
So we use a **stack** to track the currently running function and **update exclusive time** using timestamps.

---

**Approches :-**

---

**🔥 **Approach 1 — Split + Full Timestamp Simulation**

**Idea:**

* Parse logs using `split(":")`.
* Maintain a stack of `{functionId, startTime}`.
* When a new function starts → pause current function and add elapsed time.
* When ending → close the function, add 1 (because end time is inclusive), and resume parent by updating start pointer.

**Why slower?**

* Uses `String.split()` inside loop → expensive.
* Stack stores arrays → more overhead.

**Dry Run Example**

Logs:

* 0 starts → push(0,0)
* 1 starts → add time to 0 (2−0) = 2, push(1,2)
* 1 ends → add (5−2+1)=4
* Resume 0 from time 6
* 0 ends → add (6−6+1)=1

Final = [3,4]

---

**⭐ **Approach 2 — Optimized Parsing + prevTime Trick (⚡ 98% beats)**

**Idea:**

* Instead of splitting, use `indexOf(':')` → much faster.
* Maintain:

  * `prevTime`: when previous event was processed.
  * Stack stores only function IDs.
* On start:

  * Add elapsed time to the function on top.
  * Push new function.
* On end:

  * Add `(time - prevTime + 1)` to top function.
  * Pop.
* Move prevTime = time + 1

**Why fast?**

* No use of `split()`
* Stack stores only integers
* Minimal parsing overhead

**Dry Run Example**

Same logs:

---

**📊 Complexity Comparison Table**

| Approach            | Operations      | Speed     | Space |
| ------------------- | --------------- | --------- | ----- |
| Split + array stack | More parsing    | Slower    | O(n)  |
| indexOf + int stack | Minimal parsing | ⚡ Fastest | O(n)  |

---

**💻 Code**

---

**⭐ **Approach 1**

---

**⭐ **Approach 2**

---

❤️ Please consider **upvoting** — it motivates me to bring more top-tier solutions!
---

_Explanation source: [original post](https://leetcode.com/problems/exclusive-time-of-functions/solutions/7397832/)_

```java
import java.util.*;

public class Solution0636_ExclusiveTimeOfFunctions_Approach2 {
    public int[] exclusiveTime(int n, List<String> logs) {
        int result[] = new int[n];
        Stack<int[]> stk = new Stack<>();

        for (int i = 0; i < logs.size(); i++) {
            String[] str = logs.get(i).split(":");
            int time = Integer.parseInt(str[2]);
            
            if (!stk.isEmpty()) {
                int[] top = stk.peek();

                if (str[1].equals("start")) {
                    result[top[0]] += time - top[1];
                    stk.push(new int[]{Integer.parseInt(str[0]), time});
                } 
                else {
                    time += 1;
                    result[top[0]] += time - top[1];
                    stk.pop();
                    if (!stk.isEmpty()) stk.peek()[1] = time;
                }
            } 
            else {
                stk.push(new int[]{Integer.parseInt(str[0]), time});
            }
        }
        return result;
    }
}
```

### 💡 Approach 3: Exclusive Time of Functions - c0dewithd — [`Solution0636_ExclusiveTimeOfFunctions_Approach3.java`](./Solution0636_ExclusiveTimeOfFunctions_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This is a classic stack simulation problem because:

- When a function starts, it becomes the “current active function”.

- When another function starts inside it, the parent function is paused.

- When an inner function ends, the parent continues.

**🎯 Key idea**

Use a stack to track active functions.

For each log:

**If it's "start":**

- Pause the previous function

- Push the new function on stack

- Record the time

**If it's "end":**

- Pop the function

- Add its exclusive runtime

- Resume the previous function

We also need to track previous timestamp to compute elapsed time correctly.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create a result array res[n].
2. Create a stack.
3. Track prev_time = 0.
4. For each log:
- Parse (id, type, time)
- If "start":
   - If stack not empty:
→ add time - prev_time to the current top of stack
   - Push this function id
   - Update prev_time = time

- If "end":
   - Pop the function
   - Add (time - prev_time + 1) to its exclusive time
   - Update prev_time = time + 1
(because end time is inclusive)

**📊 Visual Representation**

**Example:**

**Timeline:**

**Calculate time:**

Function 0:

- Runs from 0 → 2 = 2 units

- Runs from 6 → 6 = 1 unit
Total = 3

Function 1:

- Runs from 2 → 5 = 4

Output:

[3, 4]
**Complexity**

- Time complexity: O(m) where m = number of logs
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n) stack + result array
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/exclusive-time-of-functions/solutions/7349283/)_

```java
import java.util.*;

public class Solution0636_ExclusiveTimeOfFunctions_Approach3 {
  public int[] exclusiveTime(int n, List<String> logs) {
    int[] ans = new int[n];
    Deque<Integer> stack = new ArrayDeque<>(); // [oldest_id, ..., latest_id]
    int prevTime = -1;

    for (final String log : logs) {
      final String[] splits = log.split(":");
      // Get the function_id, the label, and the timestamp.
      final int id = Integer.parseInt(splits[0]);        // {function_id}
      final char label = splits[1].charAt(0);            // {"s" ("start") | "e" ("end") }
      final int timestamp = Integer.parseInt(splits[2]); // {timestamp}
      if (label == 's') {
        if (!stack.isEmpty())
          ans[stack.peek()] += timestamp - prevTime;
        stack.push(id);
        prevTime = timestamp;
      } else {
        ans[stack.pop()] += timestamp - prevTime + 1;
        prevTime = timestamp + 1;
      }
    }

    return ans;
  }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0636_ExclusiveTimeOfFunctions_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0636_exclusive_time_of_functions/java/Solution0636_ExclusiveTimeOfFunctions_Approach1Test.java)
- [`Solution0636_ExclusiveTimeOfFunctions_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0636_exclusive_time_of_functions/java/Solution0636_ExclusiveTimeOfFunctions_Approach2Test.java)
- [`Solution0636_ExclusiveTimeOfFunctions_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0636_exclusive_time_of_functions/java/Solution0636_ExclusiveTimeOfFunctions_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
