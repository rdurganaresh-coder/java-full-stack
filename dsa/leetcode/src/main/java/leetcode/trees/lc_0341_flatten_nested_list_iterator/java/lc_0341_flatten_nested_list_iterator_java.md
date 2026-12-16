<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #341 — Flatten Nested List Iterator

### *Trees & Tries · Stack, Tree, Depth-First Search, Design, Queue, Iterator*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#341** | 🟡 Medium | Stack, Tree, Depth-First Search, Design, Queue, Iterator | [`Solution0341_FlattenNestedListIterator.java`](./Solution0341_FlattenNestedListIterator.java) | [Open Problem](https://leetcode.com/problems/flatten-nested-list-iterator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0341_FlattenNestedListIterator.java`](./Solution0341_FlattenNestedListIterator.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

In my opinion an iterator shouldn't copy the entire data (which some solutions have done) but just iterate over the original data structure.

I keep the current progress in a stack. My `hasNext` tries to find an integer. My `next` returns it and moves on. I call `hasNext` in `next` because `hasNext` is optional. Some user of the iterator might call only `next` and never `hasNext`, e.g., if they know how many integers are in the structure or if they want to handle the ending with exception handling.

---

**Python**

Using a stack of [list, index] pairs.

    class NestedIterator(object):

        def __init__(self, nestedList):
            self.stack = [[nestedList, 0]]

        def next(self):
            self.hasNext()
            nestedList, i = self.stack[-1]
            self.stack[-1][1] += 1
            return nestedList[i].getInteger()

        def hasNext(self):
            s = self.stack
            while s:
                nestedList, i = s[-1]
                if i == len(nestedList):
                    s.pop()
                else:
                    x = nestedList[i]
                    if x.isInteger():
                        return True
                    s[-1][1] += 1
                    s.append([x.getList(), 0])
            return False

---

**Java**

Using a stack of ListIterators.

    public class NestedIterator implements Iterator<Integer> {

        public NestedIterator(List<NestedInteger> nestedList) {
            lists = new Stack<>();
            lists.push(nestedList.listIterator());
        }

        public Integer next() {
            hasNext();
            return lists.peek().next().getInteger();
        }

        public boolean hasNext() {
            while (!lists.empty()) {
                if (!lists.peek().hasNext()) {
                    lists.pop();
                } else {
                    NestedInteger x = lists.peek().next();
                    if (x.isInteger())
                        return lists.peek().previous() == x;
                    lists.push(x.getList().listIterator());
                }
            }
            return false;
        }

        private Stack<ListIterator<NestedInteger>> lists;
    }

---

**C++**

Using stacks of begin and end iterators.

    class NestedIterator {
    public:
        NestedIterator(vector<NestedInteger> &nestedList) {
            begins.push(nestedList.begin());
            ends.push(nestedList.end());
        }

        int next() {
            hasNext();
            return (begins.top()++)->getInteger();
        }

        bool hasNext() {
            while (begins.size()) {
                if (begins.top() == ends.top()) {
                    begins.pop();
                    ends.pop();
                } else {
                    auto x = begins.top();
                    if (x->isInteger())
                        return true;
                    begins.top()++;
                    begins.push(x->getList().begin());
                    ends.push(x->getList().end());
                }
            }
            return false;
        }

    private:
        stack<vector<NestedInteger>::iterator> begins, ends;
    };

_Explanation source: [original post](https://leetcode.com/problems/flatten-nested-list-iterator/solutions/80146/)_

```java
import java.util.*;

public class Solution0341_FlattenNestedListIterator {
    public class NestedIterator implements Iterator<Integer> {
        Queue<NestedInteger> q; // here we use Queue in place of revesed stack
    
        public NestedIterator(List<NestedInteger> nestedList) {
            q = new LinkedList<>();
            dfs(nestedList);
        }
    
        @Override
        public Integer next() {
            return q.poll().getInteger();
        }
    
        @Override
        public boolean hasNext() {
            return !q.isEmpty();
        }
    
        private void dfs(List<NestedInteger> nestedList){
            for(NestedInteger n : nestedList){
                if(n.isInteger())
                    q.add(n);
                else
                    dfs(n.getList());    
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0341_FlattenNestedListIteratorTest.java`](../../../../../../test/java/leetcode/trees/lc_0341_flatten_nested_list_iterator/java/Solution0341_FlattenNestedListIteratorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
