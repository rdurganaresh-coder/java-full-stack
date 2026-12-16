<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3377 — Digit Operations to Make Two Integers Equal

### *Graphs & Shortest Path · Math, Graph Theory, Heap (Priority Queue), Number Theory, Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3377** | 🟡 Medium | Math, Graph Theory, Heap (Priority Queue), Number Theory, Shortest Path | [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1.java`](./Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1.java) · [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2.java`](./Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2.java) · [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach3.java`](./Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach3.java) | [Open Problem](https://leetcode.com/problems/digit-operations-to-make-two-integers-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `n` and `m` that consist of the **same** number of digits.

You can perform the following operations **any** number of times:

  * Choose **any** digit from `n` that is not 9 and **increase** it by 1.
  * Choose **any** digit from `n` that is not 0 and **decrease** it by 1.



The integer `n` must not be a prime number at any point, including its original value and after each operation.

The cost of a transformation is the sum of **all** values that `n` takes throughout the operations performed.

Return the **minimum** cost to transform `n` into `m`. If it is impossible, return -1.

**Example 1:**

**Input:** n = 10, m = 12

**Output:** 85

**Explanation:**

We perform the following operations:

  * Increase the first digit, now `n = _**2**_ 0`.
  * Increase the second digit, now `n = 2** _1_**`.
  * Increase the second digit, now `n = 2** _2_**`.
  * Decrease the first digit, now `n = **_1_** 2`.



**Example 2:**

**Input:** n = 4, m = 8

**Output:** -1

**Explanation:**

It is impossible to make `n` equal to `m`.

**Example 3:**

**Input:** n = 6, m = 2

**Output:** -1

**Explanation:**

Since 2 is already a prime, we can't make `n` equal to `m`.

**Constraints:**

  * `1 <= n, m < 10^4`
  * `n` and `m` consist of the same number of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Dijkstra's || Easy & Simple JAVA Solution — [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1.java`](./Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1.java)

```java
import java.util.*;

public class Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1 {
    public int minOperations(int n, int m) {
        if (isPrime(n) || isPrime(m)) return -1;

        PriorityQueue<Pair>pq= new PriorityQueue<>((a,b)->{
            return a.cost-b.cost;
        });

        HashSet<Integer>visited = new HashSet<>();
        pq.add(new Pair(n,n));

        while(!pq.isEmpty()){
            Pair rm = pq.poll();

            if(visited.contains(rm.vtx)){
                continue;
            }

            visited.add(rm.vtx);

            if(rm.vtx == m){
                return rm.cost;
            }

            String str = rm.vtx+"";
            int len = str.length();
            for(int i=0;i<len;i++){
                char ch=str.charAt(i);
                if(ch!='0'){
                    String fin = str.substring(0,i)+(char)(ch-1)+str.substring(i+1,str.length());
                    int ngbr = Integer.parseInt(fin);
                    if(!visited.contains(ngbr) && !isPrime(ngbr)){
                        pq.add(new Pair(ngbr, rm.cost+ngbr));
                    }
                }

                if(ch!='9'){
                    String fin = str.substring(0,i)+(char)(ch+1)+str.substring(i+1,str.length());
                    int ngbr = Integer.parseInt(fin);
                    if(!visited.contains(ngbr) && !isPrime(ngbr)){
                        pq.add(new Pair(ngbr, rm.cost+ngbr));
                    }
                }
            }
        }

        return -1;

    }

    class Pair{
        int vtx;
        int cost;

        public Pair(int vtx, int cost){
            this.vtx=vtx;
            this.cost=cost;
        }
    }

    public boolean isPrime(int n){
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
```

### 💡 Approach 2: Graph BFS/Dijkstra with Digit Operations — [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2.java`](./Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2.java)

#### 📝 Explanation

**Core Intuition:**
We need to transform `n` into `m` by incrementing or decrementing individual digits, but `n` must never become prime at any step (including start and end).
The cost is the sum of all values `n` takes during the transformation.
We want the minimum cost, or `-1` if impossible.

---

**Key Observations:**

1. **State Representation:**
   Each integer `n` is a node in a graph.
   Two nodes are connected if they differ by exactly one digit, and the change is ±1 on that digit (digit constraints: not 9→10, not 0→-1).
   Example: from 123, you can go to 223 (first digit +1) if 223 is not prime.

2. **Avoiding Primes:**
   If a number is prime at any step, that path is forbidden.
   We must check primality for every intermediate number.

3. **Cost Definition:**
   If path is: `n → a → b → m`,
   cost = `n + a + b + m` (sum of all visited states).
   This is **not** just the number of steps; each state’s value adds to cost.

4. **Graph Search Approach:**
   Since cost is sum of node values, **Dijkstra’s algorithm** is suitable because step costs differ (each new node’s value is its cost to add).
   We start at `n` with initial cost = `n`.
   Moving to a new number `next` adds `next` to the total cost.

5. **Impossibility Conditions:**
   - If `n` or `m` is prime → impossible (since start/end must be non-prime).
   - If no path exists via non-prime numbers → impossible.

---

**Step-by-Step Plan:**

1. **Precompute primes** up to a safe limit (since n, m < 10^4, but during operations we might go up/down in digits, so limit to 4-digit max 9999 + some buffer; but digits change individually, so max is 9999 if start is 4-digit).
   Actually, since digits can increase only if not 9, max is 9999 if starting from 4 digits. Let's take limit 10000.

2. **Dijkstra setup:**
   - `dist[x]` = minimum total cost to reach number `x` starting from `n`.
   - Priority queue stores `(current_number, current_total_cost)`.
   - Initially `dist[n] = n`, push `(n, n)`.

3. **Neighbor generation:**
   For current number `curr`, convert to string, for each digit position:
   - If digit != '9', increase it by 1 → new number `next1`.
     If `next1` is not prime and new cost < dist[next1], update and push to PQ.
   - If digit != '0', decrease it by 1 → new number `next2`.
     If `next2` is not prime and new cost < dist[next2], update and push.

4. **Stop condition:**
   When we pop `m` from PQ, return its cost (since Dijkstra ensures first time we pop `m` it’s minimal cost).
   If PQ empties without reaching `m`, return -1.

---

**Why Dijkstra?**
Because moving to a new number `next` adds `next` to total cost, which varies per move.
BFS would work only if each step had same cost, but here step cost = next node’s value.

---

**Your Code (Explanation):**

---

**Summary of Algorithm:**
- Model as shortest path in graph where nodes are numbers, edges connect numbers differing by ±1 in one digit (respecting digit bounds).
- Edge weight = target node’s value (since cost adds that number to total).
- Forbid prime numbers as nodes entirely.
- Use Dijkstra to find minimal cost to reach `m`.
- If start or end is prime → impossible.
  If no path → impossible.

_Explanation source: [original post](https://leetcode.com/problems/digit-operations-to-make-two-integers-equal/solutions/7492000/)_

```java
import java.util.*;

public class Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2 {
    public int minOperations(int n, int m) {
        // Precompute primes using Sieve of Eratosthenes
        boolean[] isPrime = sieve();
        
        // Dijkstra's: dist[i] = min total cost to reach i
        int[] dist = new int[10001];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[n] = n;  // Starting cost is n itself
        
        // Min-heap: [current_number, current_total_cost]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[]{n, n});
        
        HashSet<Integer> visited = new HashSet<>();
        
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int num = cur[0];
            int cost = cur[1];
            
            // Skip if already visited with lower cost or if it's prime
            if (visited.contains(num) || isPrime[num]) continue;
            
            // Found target m
            if (num == m) return cost;
            
            visited.add(num);
            
            // Generate neighbors by changing each digit ±1
            StringBuilder sb = new StringBuilder(Integer.toString(num));
            for (int i = 0; i < sb.length(); i++) {
                char c = sb.charAt(i);
                
                // Increase digit if not '9'
                if (c != '9') {
                    sb.setCharAt(i, (char)(c + 1));
                    int nextNum = Integer.parseInt(sb.toString());
                    int newCost = cost + nextNum;
                    if (!isPrime[nextNum] && dist[nextNum] > newCost) {
                        dist[nextNum] = newCost;
                        pq.add(new int[]{nextNum, newCost});
                    }
                    sb.setCharAt(i, c);
                }
                
                // Decrease digit if not '0'
                if (c != '0') {
                    sb.setCharAt(i, (char)(c - 1));
                    int nextNum = Integer.parseInt(sb.toString());
                    int newCost = cost + nextNum;
                    if (!isPrime[nextNum] && dist[nextNum] > newCost) {
                        dist[nextNum] = newCost;
                        pq.add(new int[]{nextNum, newCost});
                    }
                    sb.setCharAt(i, c);
                }
            }
        }
        
        return -1;  // No path found
    }
    
    // Sieve of Eratosthenes up to 10000 (safe limit for 4-digit numbers)
    private boolean[] sieve() {
        int MAX = 10001;
        boolean[] isPrime = new boolean[MAX];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i < MAX; i++) {
            if (isPrime[i]) {
                for (int j = i + i; j < MAX; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        return isPrime;
    }
}
```

### 💡 Approach 3: Solution using java — [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach3.java`](./Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/digit-operations-to-make-two-integers-equal/solutions/7492126/)_

```java
import java.util.*;

public class Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach3 {
    public boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2 || n == 3) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (int i=3; i*i<=n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public class Pair implements Comparable<Pair> {
        String num;
        int cost;
        Pair(String num, int cost) {
            this.num = num;
            this.cost = cost;
        }
        @Override
        public int compareTo(Pair p) {
            return this.cost - p.cost;
        }
    }
    public int minOperations(int n, int m) {
        if (isPrime(n) || isPrime(m)) {
            return -1;
        }
        String num = Integer.toString(n);
        String res = Integer.toString(m);
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        HashSet<String> set = new HashSet<>();
        set.add(num);
        pq.add(new Pair(num, n));
        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            // System.out.println(curr.num + " " + curr.cost);
            if (curr.num.equals(res)) {
                return curr.cost;
            }
            for (int i=0; i<curr.num.length(); i++) {
                char ch [] = curr.num.toCharArray();
                if (ch[i]-'0' < 9) {
                    char val = ch[i];
                    ch[i] = (char) (((ch[i]-'0') + 1) + '0');
                    String st = new String(ch);
                    if (st.charAt(0) != '0') {
                        if (!set.contains(st) && !isPrime(Integer.parseInt(st))) {
                            set.add(st);
                            pq.add(new Pair(st, curr.cost + Integer.parseInt(st)));
                        }
                    }
                    ch[i] = val;
                }
                if (ch[i]-'0' > 0) {
                    char val = ch[i];
                    ch[i] = (char) (((ch[i]-'0') - 1) + '0');
                    String st = new String(ch);
                    if (st.charAt(0) != '0') {
                        if (!set.contains(st) && !isPrime(Integer.parseInt(st))) {
                            set.add(st);
                            pq.add(new Pair(st, curr.cost + Integer.parseInt(st)));
                        }
                    }
                    ch[i] = val;
                }
            }
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3377_digit_operations_to_make_two_integers_equal/java/Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1Test.java)
- [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3377_digit_operations_to_make_two_integers_equal/java/Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2Test.java)
- [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_3377_digit_operations_to_make_two_integers_equal/java/Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
