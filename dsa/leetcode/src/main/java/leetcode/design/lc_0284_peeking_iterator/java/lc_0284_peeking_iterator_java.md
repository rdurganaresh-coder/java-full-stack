<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #284 — Peeking Iterator

### *Design & Data Structures · Array, Design, Iterator*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#284** | 🟡 Medium | Array, Design, Iterator | [`Solution0284_PeekingIterator.java`](./Solution0284_PeekingIterator.java) | [Open Problem](https://leetcode.com/problems/peeking-iterator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design an iterator that supports the `peek` operation on an existing iterator in addition to the `hasNext` and the `next` operations.

Implement the `PeekingIterator` class:

  * `PeekingIterator(Iterator<int> nums)` Initializes the object with the given integer iterator `iterator`.
  * `int next()` Returns the next element in the array and moves the pointer to the next element.
  * `boolean hasNext()` Returns `true` if there are still elements in the array.
  * `int peek()` Returns the next element in the array **without** moving the pointer.



**Note:** Each language may have a different implementation of the constructor and `Iterator`, but they all support the `int next()` and `boolean hasNext()` functions.

**Example 1:**
    
    
    **Input**
    ["PeekingIterator", "next", "peek", "next", "next", "hasNext"]
    [[[1, 2, 3]], [], [], [], [], []]
    **Output**
    [null, 1, 2, 2, 3, false]
    
    **Explanation**
    PeekingIterator peekingIterator = new PeekingIterator([1, 2, 3]); // [_**1**_ ,2,3]
    peekingIterator.next();    // return 1, the pointer moves to the next element [1,_**2**_ ,3].
    peekingIterator.peek();    // return 2, the pointer does not move [1,_**2**_ ,3].
    peekingIterator.next();    // return 2, the pointer moves to the next element [1,2,_**3**_]
    peekingIterator.next();    // return 3, the pointer moves to the next element [1,2,3]
    peekingIterator.hasNext(); // return False
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * All the calls to `next` and `peek` are valid.
  * At most `1000` calls will be made to `next`, `hasNext`, and `peek`.



**Follow up:** How would you extend your design to be generic and work with all types, not just integer?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0284_PeekingIterator.java`](./Solution0284_PeekingIterator.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

class PeekingIterator implements Iterator<Integer> {
        private Integer next = null;
        private Iterator<Integer> iter;

        public PeekingIterator(Iterator<Integer> iterator) {
            // initialize any member here.
            iter = iterator;
            if (iter.hasNext())
                next = iter.next();
        }

        // Returns the next element in the iteration without advancing the iterator.
        public Integer peek() {
            return next;
        }

        // hasNext() and next() should behave the same as in the Iterator interface.
        // Override them if needed.
        @Override
        public Integer next() {
            Integer res = next;
            next = iter.hasNext() ? iter.next() : null;
            return res;
        }

        @Override
        public boolean hasNext() {
            return next != null;
        }
    }

cache the next element. If next is null, there is no more elements in iterator.

Edit: check AlexTheGreat's answer. It's better.

Edit after 2 years: the old solution didn't consider null values and @AlexTheGreat already posted the correct solution but looks like no one is checking his/her answer. So I took his/her answer as a reference:

_Explanation source: [original post](https://leetcode.com/problems/peeking-iterator/solutions/72558/)_

```java
import java.util.*;

public class Solution0284_PeekingIterator {
    // Java Iterator interface reference:
    // https://docs.oracle.com/javase/8/docs/api/java/util/Iterator.html
    
    class PeekingIterator implements Iterator<Integer> {
    	public PeekingIterator(Iterator<Integer> iterator) {
    	    // initialize any member here.
    	    
    	}
    	
        // Returns the next element in the iteration without advancing the iterator.
    	public Integer peek() {
            
    	}
    	
    	// hasNext() and next() should behave the same as in the Iterator interface.
    	// Override them if needed.
    	@Override
    	public Integer next() {
    	    
    	}
    	
    	@Override
    	public boolean hasNext() {
    	    
    	}
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0284_PeekingIteratorTest.java`](../../../../../../test/java/leetcode/design/lc_0284_peeking_iterator/java/Solution0284_PeekingIteratorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
