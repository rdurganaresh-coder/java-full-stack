<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2526 — Find Consecutive Integers from a Data Stream

### *Stacks & Queues · Hash Table, Design, Queue, Counting, Data Stream*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2526** | 🟡 Medium | Hash Table, Design, Queue, Counting, Data Stream | [`Solution2526_FindConsecutiveIntegersFromADataStream.java`](./Solution2526_FindConsecutiveIntegersFromADataStream.java) | [Open Problem](https://leetcode.com/problems/find-consecutive-integers-from-a-data-stream/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

For a stream of integers, implement a data structure that checks if the last `k` integers parsed in the stream are **equal** to `value`.

Implement the **DataStream** class:

  * `DataStream(int value, int k)` Initializes the object with an empty integer stream and the two integers `value` and `k`.
  * `boolean consec(int num)` Adds `num` to the stream of integers. Returns `true` if the last `k` integers are equal to `value`, and `false` otherwise. If there are less than `k` integers, the condition does not hold true, so returns `false`.



**Example 1:**
    
    
    **Input**
    ["DataStream", "consec", "consec", "consec", "consec"]
    [[4, 3], [4], [4], [4], [3]]
    **Output**
    [null, false, false, true, false]
    
    **Explanation**
    DataStream dataStream = new DataStream(4, 3); //value = 4, k = 3 
    dataStream.consec(4); // Only 1 integer is parsed, so returns False. 
    dataStream.consec(4); // Only 2 integers are parsed.
                          // Since 2 is less than k, returns False. 
    dataStream.consec(4); // The 3 integers parsed are all equal to value, so returns True. 
    dataStream.consec(3); // The last k integers parsed in the stream are [4,4,3].
                          // Since 3 is not equal to value, it returns False.
    

**Constraints:**

  * `1 <= value, num <= 10^9`
  * `1 <= k <= 10^5`
  * At most `10^5` calls will be made to `consec`.

---

## ☕ Java Solutions

### 💡 Approach 1: 💡Space: O(1) | ⭐Counting |✅Java Solution — [`Solution2526_FindConsecutiveIntegersFromADataStream.java`](./Solution2526_FindConsecutiveIntegersFromADataStream.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-consecutive-integers-from-a-data-stream/solutions/7099957/)_

```java
import java.util.*;

public class Solution2526_FindConsecutiveIntegersFromADataStream {
    class DataStream {
        int value;
        int k;
        int count;
        public DataStream(int value, int k) {
            this.value = value;
            this.k = k;
            count = 0;
        }
        
        public boolean consec(int num) {
            if(num == value){
                count++;
            }else{
                count = 0;
                return false;
            }
    
            if(count == k){
                count--;
                return true;
            }
    
            return false;
        }
    }
    
    /**
     * Your DataStream object will be instantiated and called as such:
     * DataStream obj = new DataStream(value, k);
     * boolean param_1 = obj.consec(num);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2526_FindConsecutiveIntegersFromADataStreamTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2526_find_consecutive_integers_from_a_data_stream/java/Solution2526_FindConsecutiveIntegersFromADataStreamTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
