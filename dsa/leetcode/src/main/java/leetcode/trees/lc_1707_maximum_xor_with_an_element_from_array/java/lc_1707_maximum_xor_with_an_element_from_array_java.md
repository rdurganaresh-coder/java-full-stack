<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1707 — Maximum XOR With an Element From Array

### *Trees & Tries · Array, Bit Manipulation, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1707** | 🔴 Hard | Array, Bit Manipulation, Trie | [`Solution1707_MaximumXorWithAnElementFromArray_Approach1.java`](./Solution1707_MaximumXorWithAnElementFromArray_Approach1.java) · [`Solution1707_MaximumXorWithAnElementFromArray_Approach2.java`](./Solution1707_MaximumXorWithAnElementFromArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of non-negative integers. You are also given a `queries` array, where `queries[i] = [x_i, m_i]`.

The answer to the `i^th` query is the maximum bitwise `XOR` value of `x_i` and any element of `nums` that does not exceed `m_i`. In other words, the answer is `max(nums[j] XOR x_i)` for all `j` such that `nums[j] <= m_i`. If all elements in `nums` are larger than `m_i`, then the answer is `-1`.

Return _an integer array_`answer` _where_`answer.length == queries.length` _and_`answer[i]`_is the answer to the_`i^th` _query._

**Example 1:**
    
    
    **Input:** nums = [0,1,2,3,4], queries = [[3,1],[1,3],[5,6]]
    **Output:** [3,3,7]
    **Explanation:**
    1) 0 and 1 are the only two integers not greater than 1. 0 XOR 3 = 3 and 1 XOR 3 = 2. The larger of the two is 3.
    2) 1 XOR 2 = 3.
    3) 5 XOR 2 = 7.
    

**Example 2:**
    
    
    **Input:** nums = [5,2,4,6,6,3], queries = [[12,4],[8,1],[6,3]]
    **Output:** [15,-1,5]
    

**Constraints:**

  * `1 <= nums.length, queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= nums[j], x_i, m_i <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Maximum XOR With Limit Using Trie + Offline Queries | Full Intuition & Java Solution — [`Solution1707_MaximumXorWithAnElementFromArray_Approach1.java`](./Solution1707_MaximumXorWithAnElementFromArray_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For each query (x, m), we must find a number in nums that is ≤ m and gives the maximum XOR with x.
A brute-force approach would check all valid numbers for each query → too slow.
To optimize:
Sort nums
Process queries in increasing order of m
Insert only valid numbers (≤ m) into a bitwise Trie
For each query, find the number in the Trie that maximizes XOR with x
This avoids re-checking numbers repeatedly and makes the solution efficient.

**Approach**

<!-- Describe your approach to solving the problem. -->
Sort nums
This allows us to insert numbers into the Trie only when they become valid for a query.
Offline queries
Convert queries into:
[m, x, original_index]
Then sort by m.
Insert into Trie
Use pointer i to insert numbers from nums while nums[i] ≤ m.
Answer each query
If Trie is empty → answer = -1
Else → find maximum XOR using Trie traversal
Store results
Since queries were sorted, place answers back using original index.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Time Complexity
Sorting nums → O(n log n)
Sorting queries → O(q log q)
Each insert into Trie → O(32)
Each query search → O(32)

O((n+q)log(n+q)+32(n+q))
Simplified:
    O((n+q)log(n+q))

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Trie storage → O(32 * n)
Result array → O(q)
Offline queries → O(q)

O(n+q)

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/solutions/7591832/)_

```java
import java.util.*;

class Node{
    Node links[]=new Node[2];
    public Node(){

    }
    public boolean containsKey(int ind){
        return (links[ind]!=null);
    }
    public Node get(int ind){
        return links[ind];
    }
    public void put(int ind,Node node){
        links[ind]=node;
    }
}
class Trie{
    public static Node root;
    public Trie(){
        root=new Node();
    }
    public static void insert(int num){
        Node node=root;
        for(int i=31;i>=0;i--){
            int bit=(num>>i)&1;
            if(!node.containsKey(bit)){
                node.put(bit,new Node());
            }
            node=node.get(bit);
        }
    }
    public static int getMax(int num){
        Node node=root;
        int maxNum=0;
        for(int i=31;i>=0;i--){
            int bit=(num>>i)&1;
            if(node.containsKey(1-bit)){
                maxNum=maxNum|(1<<i);
                node=node.get(1-bit);
            }
            else{
                node=node.get(bit);
            }
        }
        return maxNum;
    }
}
public class Solution1707_MaximumXorWithAnElementFromArray_Approach1 {
    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);
        List<Integer> res=new ArrayList<>(Collections.nCopies(queries.length,0));
        List<int[]> offlineQueries=new ArrayList<>();
        int index=0;
        for(int[] arr:queries){
            offlineQueries.add(new int[]{arr[1],arr[0],index++});
        }
        Collections.sort(offlineQueries,Comparator.comparingInt(a->a[0]));
        int i=0;
        int n=nums.length;
        Trie trie=new Trie();
        for(int[] it:offlineQueries){
            while(i<n&&nums[i]<=it[0]){
                trie.insert(nums[i]);
                i++;
            }
            if(i!=0){
                res.set(it[2],trie.getMax(it[1]));
            }
            else{
                res.set(it[2],-1);
            }
        }
        int idx=0;
        int arr1[]=new int[res.size()];
        for(int j=0;j<res.size();j++){
            arr1[idx++]=res.get(j);
        }
        return arr1;
        
    }
}
```

### 💡 Approach 2: Easy Solution using Trie — [`Solution1707_MaximumXorWithAnElementFromArray_Approach2.java`](./Solution1707_MaximumXorWithAnElementFromArray_Approach2.java)

#### 📝 Explanation

**Problem Overview**

Given an integer array `nums` and a set of queries, each query contains two integers `(x, m)`. We need to find the maximum XOR value of `x` with any element from `nums` such that the element from `nums` is less than or equal to `m`. If no such element exists, the result for that query should be `-1`.

**Approach**

To solve this problem efficiently, we use a **Trie** data structure along with sorting techniques to ensure that the solution meets the problem's constraints.

**Key Ideas**

1. **Binary Representation of Numbers:**
   - XOR operations are performed on the binary representations of numbers. Since the values in `nums` and the query values are bounded by `10^9`, we know that all numbers can be represented using at most 32 bits (since `log2(10^9) ≈ 30`).

2. **Trie Data Structure:**
   - A **Trie** (prefix tree) is used to store the binary representation of numbers.
   - Each node in the Trie has two children, one for bit `0` and one for bit `1`.
   - We will insert each number into the Trie bit by bit, from the most significant bit to the least significant bit.

3. **Sorting the Input:**
   - We sort the array `nums` in ascending order, which allows us to insert numbers into the Trie in increasing order.
   - We sort the queries based on the value `m` to ensure that all numbers less than or equal to `m` are inserted into the Trie before processing each query.

4. **Greedy XOR Maximization:**
   - For each query `(x, m)`, we attempt to find the number in the Trie that maximizes `x ^ number`. To do this efficiently, we attempt to pick the opposite bit of `x` at each Trie level to maximize the XOR.

**Detailed Steps**

1. **Build the Trie:**
   - We start with an empty Trie.
   - For each number in `nums`, we insert its 32-bit binary representation into the Trie.

2. **Process Each Query:**
   - For each query `(x, m)`, we insert all numbers from `nums` that are less than or equal to `m` into the Trie.
   - We then compute the maximum XOR value by traversing the Trie to find the best match with `x`.

3. **Answer the Queries:**
   - The result for each query is the XOR of `x` and the number that maximizes the XOR with `x` from the Trie, or `-1` if no such number exists.

**Time Complexity**

- **Sorting `nums`:** `O(n log n)`
- **Sorting `queries`:** `O(q log q)`
- **Inserting numbers into the Trie:** Each insertion takes `O(32)` (for 32-bit numbers), so inserting all `n` numbers takes `O(n)`.
- **Query processing:** Each query involves traversing the Trie, which takes `O(32)` time (constant time for 32 bits).

Thus, the overall time complexity is:

- O(n log n + q log q + n)

Where:
- `n` is the number of elements in `nums`.
- `q` is the number of queries.

**Space Complexity**

- The space complexity is dominated by the Trie structure, which stores up to `n` numbers, each represented with 32 bits. Hence, the space complexity is:

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/solutions/6288436/)_

```java
import java.util.*;

public class Solution1707_MaximumXorWithAnElementFromArray_Approach2 {
    class Trie{
        int val;
        Trie[] child;

        public Trie(){
            this.val = -1;
            this.child = new Trie[2];
        }
    }

    Trie root;

    private void build(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;

            if(node.child[bit] == null){
                node.child[bit] = new Trie();
            }

            node = node.child[bit];
        }

        node.val = val;
    }

    class Tuple{
        int x,m,i;

        Tuple(int x, int m, int i){
            this.x = x;
            this.m = m;
            this.i = i;
        }
    }

    private int helper(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;
            int invBit = (bit == 0) ? 1 : 0;

            if(node.child[invBit] != null){
                node = node.child[invBit];
            }
            else{
                node = node.child[bit];
            }
        }

        return node.val;
    }

    public int[] maximizeXor(int[] nums, int[][] queries) {
        root = new Trie();

        Arrays.sort(nums);
        
        Tuple[] queriesTuple = new Tuple[queries.length];

        for(int i = 0;i < queries.length;i++){
            queriesTuple[i] = new Tuple(queries[i][0], queries[i][1], i);
        }

        Arrays.sort(queriesTuple, (a,b) -> (a.m - b.m));

        int[] ans = new int[queries.length];
        int j = 0;

        for(int i = 0;i < queriesTuple.length;i++){
            while(j < nums.length && nums[j] <= queriesTuple[i].m){
                build(nums[j++]);
            }

            if(j == 0){
                ans[queriesTuple[i].i] = -1;
            }
            else{
                ans[queriesTuple[i].i] = helper(queriesTuple[i].x) ^ queriesTuple[i].x;
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1707_MaximumXorWithAnElementFromArray_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1707_maximum_xor_with_an_element_from_array/java/Solution1707_MaximumXorWithAnElementFromArray_Approach1Test.java)
- [`Solution1707_MaximumXorWithAnElementFromArray_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1707_maximum_xor_with_an_element_from_array/java/Solution1707_MaximumXorWithAnElementFromArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
