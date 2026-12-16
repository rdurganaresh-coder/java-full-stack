<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #1656 — Design an Ordered Stream

### *Design & Data Structures · Array, Hash Table, Design, Data Stream*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1656** | 🟢 Easy | Array, Hash Table, Design, Data Stream | [`Solution1656_DesignAnOrderedStream.java`](./Solution1656_DesignAnOrderedStream.java) | [Open Problem](https://leetcode.com/problems/design-an-ordered-stream/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a stream of `n` `(idKey, value)` pairs arriving in an **arbitrary** order, where `idKey` is an integer between `1` and `n` and `value` is a string. No two pairs have the same `id`.

Design a stream that returns the values in **increasing order of their IDs** by returning a **chunk** (list) of values after each insertion. The concatenation of all the **chunks** should result in a list of the sorted values.

Implement the `OrderedStream` class:

  * `OrderedStream(int n)` Constructs the stream to take `n` values.
  * `String[] insert(int idKey, String value)` Inserts the pair `(idKey, value)` into the stream, then returns the **largest possible chunk** of currently inserted values that appear next in the order.



**Example:**

**![](./images/lc_1656_design_an_ordered_stream_img1.gif)**
    
    
    **Input**
    ["OrderedStream", "insert", "insert", "insert", "insert", "insert"]
    [[5], [3, "ccccc"], [1, "aaaaa"], [2, "bbbbb"], [5, "eeeee"], [4, "ddddd"]]
    **Output**
    [null, [], ["aaaaa"], ["bbbbb", "ccccc"], [], ["ddddd", "eeeee"]]
    
    **Explanation**
    // Note that the values ordered by ID is ["aaaaa", "bbbbb", "ccccc", "ddddd", "eeeee"].
    OrderedStream os = new OrderedStream(5);
    os.insert(3, "ccccc"); // Inserts (3, "ccccc"), returns [].
    os.insert(1, "aaaaa"); // Inserts (1, "aaaaa"), returns ["aaaaa"].
    os.insert(2, "bbbbb"); // Inserts (2, "bbbbb"), returns ["bbbbb", "ccccc"].
    os.insert(5, "eeeee"); // Inserts (5, "eeeee"), returns [].
    os.insert(4, "ddddd"); // Inserts (4, "ddddd"), returns ["ddddd", "eeeee"].
    // Concatentating all the chunks returned:
    // [] + ["aaaaa"] + ["bbbbb", "ccccc"] + [] + ["ddddd", "eeeee"] = ["aaaaa", "bbbbb", "ccccc", "ddddd", "eeeee"]
    // The resulting order is the same as the order above.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `1 <= id <= n`
  * `value.length == 5`
  * `value` consists only of lowercase letters.
  * Each call to `insert` will have a unique `id.`
  * Exactly `n` calls will be made to `insert`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1656_DesignAnOrderedStream.java`](./Solution1656_DesignAnOrderedStream.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Well, the problem statement is not very clear even there is a GIF, although I work it out. The problem statement makes it feel as a medium problem, I guess.

Basically, the idea is that you need to return a longest list that start at index of ptr. if ptr is not pointing an element, you need to return a empty list.

_Explanation source: [original post](https://leetcode.com/problems/design-an-ordered-stream/solutions/935933/)_

```java
import java.util.*;

public class Solution1656_DesignAnOrderedStream {
    class OrderedStream {
    
        public OrderedStream(int n) {
            
        }
        
        public List<String> insert(int idKey, String value) {
            
        }
    }
    
    /**
     * Your OrderedStream object will be instantiated and called as such:
     * OrderedStream obj = new OrderedStream(n);
     * List<String> param_1 = obj.insert(idKey,value);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1656_DesignAnOrderedStreamTest.java`](../../../../../../test/java/leetcode/design/lc_1656_design_an_ordered_stream/java/Solution1656_DesignAnOrderedStreamTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
