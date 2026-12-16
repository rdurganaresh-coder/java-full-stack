<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2569 — Handling Sum Queries After Update

### *Trees & Tries · Array, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2569** | 🔴 Hard | Array, Segment Tree | [`Solution2569_HandlingSumQueriesAfterUpdate_Approach1.java`](./Solution2569_HandlingSumQueriesAfterUpdate_Approach1.java) · [`Solution2569_HandlingSumQueriesAfterUpdate_Approach2.java`](./Solution2569_HandlingSumQueriesAfterUpdate_Approach2.java) | [Open Problem](https://leetcode.com/problems/handling-sum-queries-after-update/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** arrays `nums1` and `nums2` and a 2D array `queries` of queries. There are three types of queries:

  1. For a query of type 1, `queries[i] = [1, l, r]`. Flip the values from `0` to `1` and from `1` to `0` in `nums1` from index `l` to index `r`. Both `l` and `r` are **0-indexed**.
  2. For a query of type 2, `queries[i] = [2, p, 0]`. For every index `0 <= i < n`, set `nums2[i] = nums2[i] + nums1[i] * p`.
  3. For a query of type 3, `queries[i] = [3, 0, 0]`. Find the sum of the elements in `nums2`.



Return _an array containing all the answers to the third type queries._

**Example 1:**
    
    
    **Input:** nums1 = [1,0,1], nums2 = [0,0,0], queries = [[1,1,1],[2,1,0],[3,0,0]]
    **Output:** [3]
    **Explanation:** After the first query nums1 becomes [1,1,1]. After the second query, nums2 becomes [1,1,1], so the answer to the third query is 3. Thus, [3] is returned.
    

**Example 2:**
    
    
    **Input:** nums1 = [1], nums2 = [5], queries = [[2,0,0],[3,0,0]]
    **Output:** [5]
    **Explanation:** After the first query, nums2 remains [5], so the answer to the second query is 5. Thus, [5] is returned.
    

**Constraints:**

  * `1 <= nums1.length,nums2.length <= 10^5`
  * `nums1.length = nums2.length`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length = 3`
  * `0 <= l <= r <= nums1.length - 1`
  * `0 <= p <= 10^6`
  * `0 <= nums1[i] <= 1`
  * `0 <= nums2[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: || Super Easy Solution✅ || Segment Tree + Lazy Propagation 🔥|| — [`Solution2569_HandlingSumQueriesAfterUpdate_Approach1.java`](./Solution2569_HandlingSumQueriesAfterUpdate_Approach1.java)

```java
import java.util.*;

class Node{
    int left,right,result,lazy;
    Node leftNode,rightNode;
    Node(int result,int left,int right){
        this.result = result;
        this.left = left;
        this.right = right;
    }
    Node(){}
}
public class Solution2569_HandlingSumQueriesAfterUpdate_Approach1 {
    public long[] handleQuery(int[] nums1, int[] nums2, int[][] queries){
        long totalSum = 0;
        Node root = null;
        long res[] = new long[queries.length];
        int index = 0;
        root = constructTree(nums1,0,nums1.length - 1);
        for(int ele : nums2){
            totalSum += ele;
        }
        for(int[] querie : queries){
            switch(querie[0]){
                case 1: updateTree(root,querie[1],querie[2]);
                        break;
                case 2: totalSum = totalSum + (root.result * 1L) * querie[1];
                        break;
                case 3: res[index++] = totalSum;
            }
        }
        return Arrays.copyOf(res,index);
    }
    private void updateTree(Node node,int left,int right){
        int l = node.left,h = node.right;
        int mid = (l - h) / 2 + l;
        if(l > right || h < left) return;
        if(l >= left && h <= right){
            node.result = h - l + 1 - node.result;
            node.lazy ^= 1 ;
            return;
        }
        push(node);
        updateTree(node.leftNode,left,right);
        updateTree(node.rightNode,left,right);
        node.result = node.leftNode.result + node.rightNode.result;
    }
    private Node constructTree(int[]nums,int left,int right){
        Node node = new Node(nums[left],left,right);
        if(left == right){ 
            return node;
        } 
        int mid = (right - left) / 2 + left;
        node.leftNode = constructTree(nums,left,mid);
        node.rightNode = constructTree(nums,mid + 1,right);
        node.result = node.leftNode.result + node.rightNode.result;
        return node;
    }
    private void push(Node node){
        if(node.lazy == 0) return;
        int left = node.left,right = node.right;
        int mid = (right - left) / 2 + left;
        node.leftNode.result = mid - left + 1 -node.leftNode.result;
        node.rightNode.result = right - mid - node.rightNode.result;
        node.leftNode.lazy ^= 1;
        node.rightNode.lazy ^= 1;
        node.lazy = 0;
    }
}
```

### 💡 Approach 2: Segment Tree and Lazy Propagation! — [`Solution2569_HandlingSumQueriesAfterUpdate_Approach2.java`](./Solution2569_HandlingSumQueriesAfterUpdate_Approach2.java)

#### 📝 Explanation

**Intuition**

- Type I queries are simple and straightforward which require you to flip the bits in [l, r]. We can use a Segment Tree with lazy propagation to handle those due to range updates. If you do not know what that is, you can always refer to a good source and learn.
- Now coming to Type II queries, they increase all the elements in nums2 by nums[i]*p. So the overall sum of nums[2] increases by p.k where k is the number of 1 bits in nums1.

**Approach**

- We maintain a Segment Tree for nums1 which stores the number of 1s appearing in that segment. So, the total number of 1s in the array nums1 is simply returned by tree[0].
- Handling the flip queries is important and for that, we use a boolean array lazy which tells the current segment whether or not, it has a pending flip operation.
- If it has one, we set tree[node] = (end-start+1) - tree[node]. This is the number of 1s the segment will store after flipping all the bits inside it.
- Now, this segment propagates this information to its children as well as by toggling their lazy information. Toggling and not simply overwriting the information to true is important because the children might have already received an information from some other segment to flip themselves and if you are going to apply another flip operation on top of it, then their state doesn't change at all.
- Simply store the answers of the queries of the 3rd type and return them inside an array.

**Complexity**

- Time complexity:
O(n + q log n)

- Space complexity:
O(n + q)

_Explanation source: [original post](https://leetcode.com/problems/handling-sum-queries-after-update/solutions/7612947/)_

```java
import java.util.*;

public class Solution2569_HandlingSumQueriesAfterUpdate_Approach2 {
    private class SegmentTree {
        private int[] tree;
        private boolean[] lazy;
        private int n;

        SegmentTree(int[] arr) {
            this.n = arr.length;
            this.tree = new int[4 * n];
            this.lazy = new boolean[4 * n];

            build(arr, 0, 0, n - 1);
        }

        public void flip(int l, int r) {
            flip(0, 0, n - 1, l, r);
        }

        public int getOneCount() {
            return tree[0];
        }

        private void build(int[] arr, int node, int start, int end) {
            if (start == end) {
                tree[node] = arr[start];
                return;
            }

            int mid = start + (end - start) / 2;

            build(arr, 2 * node + 1, start, mid);
            build(arr, 2 * node + 2, mid + 1, end);

            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }

        private void flip(int node, int start, int end, int l, int r) {
            if (lazy[node]) {
                tree[node] = (end - start + 1) - tree[node];

                if (start != end) {
                    lazy[2 * node + 1] = !lazy[2 * node + 1];
                    lazy[2 * node + 2] = !lazy[2 * node + 2];
                }

                lazy[node] = false;
            }

            if (r < start || end < l)
                return;

            if (l <= start && end <= r) {
                tree[node] = (end - start + 1) - tree[node];

                if (start != end) {
                    lazy[2 * node + 1] = !lazy[2 * node + 1];
                    lazy[2 * node + 2] = !lazy[2 * node + 2];
                }

                return;
            }

            int mid = start + (end - start) / 2;

            flip(2 * node + 1, start, mid, l, r);
            flip(2 * node + 2, mid + 1, end, l, r);

            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
    }

    public long[] handleQuery(int[] nums1, int[] nums2, int[][] queries) {
        SegmentTree st = new SegmentTree(nums1);
        List<Long> result = new ArrayList<>();

        long sum = 0L;
        for (int num : nums2)
            sum += (long) num;

        for (int[] query : queries) {
            if (query[0] == 1)
                st.flip(query[1], query[2]);

            else if (query[0] == 2)
                sum += (long) st.getOneCount() * query[1];

            else
                result.add(sum);
        }

        long[] answer = new long[result.size()];
        for (int i = 0; i < result.size(); i++)
            answer[i] = result.get(i);

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2569_HandlingSumQueriesAfterUpdate_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2569_handling_sum_queries_after_update/java/Solution2569_HandlingSumQueriesAfterUpdate_Approach1Test.java)
- [`Solution2569_HandlingSumQueriesAfterUpdate_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2569_handling_sum_queries_after_update/java/Solution2569_HandlingSumQueriesAfterUpdate_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
