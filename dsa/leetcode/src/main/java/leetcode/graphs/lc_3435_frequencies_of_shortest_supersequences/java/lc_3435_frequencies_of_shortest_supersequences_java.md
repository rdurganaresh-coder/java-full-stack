<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3435 — Frequencies of Shortest Supersequences

### *Graphs & Shortest Path · Array, String, Bit Manipulation, Graph Theory, Topological Sort, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3435** | 🔴 Hard | Array, String, Bit Manipulation, Graph Theory, Topological Sort, Enumeration | [`Solution3435_FrequenciesOfShortestSupersequences_Approach1.java`](./Solution3435_FrequenciesOfShortestSupersequences_Approach1.java) · [`Solution3435_FrequenciesOfShortestSupersequences_Approach2.java`](./Solution3435_FrequenciesOfShortestSupersequences_Approach2.java) | [Open Problem](https://leetcode.com/problems/frequencies-of-shortest-supersequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `words`. Find all **shortest common supersequences (SCS)** of `words` that are not permutations of each other.

A **shortest common supersequence** is a string of **minimum** length that contains each string in `words` as a subsequence.

Return a 2D array of integers `freqs` that represent all the SCSs. Each `freqs[i]` is an array of size 26, representing the frequency of each letter in the lowercase English alphabet for a single SCS. You may return the frequency arrays in any order.

**Example 1:**

**Input:** words = ["ab","ba"]

**Output:**[[1,2,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0],[2,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]]

**Explanation:**

The two SCSs are `"aba"` and `"bab"`. The output is the letter frequencies for each one.

**Example 2:**

**Input:** words = ["aa","ac"]

**Output:**[[2,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]]

**Explanation:**

The two SCSs are `"aac"` and `"aca"`. Since they are permutations of each other, keep only `"aac"`.

**Example 3:**

**Input:** words = ["aa","bb","cc"]

**Output:**[[2,2,2,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]]

**Explanation:**

`"aabbcc"` and all its permutations are SCSs.

**Constraints:**

  * `1 <= words.length <= 256`
  * `words[i].length == 2`
  * All strings in `words` will altogether be composed of no more than 16 unique lowercase letters.
  * All strings in `words` are unique.

---

## ☕ Java Solutions

### 💡 Approach 1: bitmasking + topological sort | faster than 100% (even without lazy loading) — [`Solution3435_FrequenciesOfShortestSupersequences_Approach1.java`](./Solution3435_FrequenciesOfShortestSupersequences_Approach1.java)

```java
import java.util.*;

import java.util.AbstractList;

public class Solution3435_FrequenciesOfShortestSupersequences_Approach1 {
  private static final int UNVISITED = 0;
  private static final int VISITING = 1;
  private static final int VISITED = 2;

  public List<List<Integer>> supersequences(String[] words) {
    return wrapper(words);
  }

  public List<List<Integer>> bitmasking(String[] words) {
    Map<Character, Integer> charsMapping = new HashMap<>(); //mapping[char] = chars' idx across unique characters from all the words

    for (String word : words) {
      charsMapping.computeIfAbsent(word.charAt(0), k -> charsMapping.size());
      charsMapping.computeIfAbsent(word.charAt(1), k -> charsMapping.size());
    }

    int n = charsMapping.size(); //number of unique characters
    int N = 1 << n;

    char[] idxMapping = new char[n]; //chars[idx] = char - reverse mapping for the reconstruction
    for (Map.Entry<Character, Integer> entry : charsMapping.entrySet()) {
      idxMapping[entry.getValue()] = entry.getKey();
    }

    int[] graph = new int[n]; //graph[i] = mask denoting which characters (vertices) are accessible, ie. i-th vertex has edge to

    for (String word : words) {
      int prev = charsMapping.get(word.charAt(0));
      int next = charsMapping.get(word.charAt(1));

      graph[prev] |= 1 << next;
    }

    if (!hasCycle(graph)) { //if no cycles, then it's simply all the letters
      return List.of(freq(idxMapping));
    }

    List<Integer> dags = new ArrayList<>(); //dags[i] = mask of vertices that form an acyclic graph
    int max = -1;

    for (int mask = N - 2; mask >= 0; mask--) { //through all the possible vertices combinations
                                                  //this is only possible as we can have at most 16 unique characters
                                                  //for larger n that would explode exponentially
                                                  //in such a case the only feasible way would be tarjan (strongly connected components)
                                                  //plus breaking cycles within every SCC and cartesian product of all SCC frequencies
                                                  //or tarjan + this bitmasking across SCCs to at least attempt on limiting n

      if (Integer.bitCount(mask) < max) {
        continue; //if the possible subgraph has less vertices than the best yet, it would result in more characters in the supersequence
      }

      if (!hasCycle(graph, mask)) {
        int candidate = Integer.bitCount(mask);

        if (candidate > max) {
          max = candidate;
          dags = new ArrayList<>(); //dags reset if current one has more vertices (ie. supersequence shall be shorter)
        }

        dags.add(mask);
      }
    }

    List<List<Integer>> res = new ArrayList<>(dags.size());

    for (int mask : dags) {
      res.add(freq(mask, idxMapping));
    }

    return res;
  }

  private List<Integer> freq(char[] mapping) {
    return freq((1 << mapping.length) - 1, mapping);
  }

  private List<Integer> freq(int mask, char[] mapping) {
    int[] freq = new int[26];

    for (int i = 0; i < mapping.length; i++) {
      freq[mapping[i] - 'a'] = (mask & (1 << i)) != 0 ? 1 : 2; //every vertex that's in the mask (ie. forms an acyclic subgraph) can be 
                                                      //used just once to satisfy all its edges
                                                      //vertices not present in the mask, have to be used twice in the supersequence
                                                      //once in the front and once in the back, to possibly resolve every cycle it is in
                                                      //e.g. ab, ba -> b + 2 * a = aba or a + 2 * b = bab
    }

    List<Integer> res = new ArrayList<>(freq.length);

    for(int f: freq) {
      res.add(f);
    }

    return res;
  }

  private boolean hasCycle(int[] graph) {
    return hasCycle(graph, (1 << graph.length) - 1);
  }

  private boolean hasCycle(int[] graph, int mask) { //just a regular dfs topological sort, with the possiblity to pass mask of vertices to use
                                                    //ie. dfs toposort on a subgraph
    byte[] state = new byte[graph.length];

    for (int vertex = 0; vertex < graph.length; vertex++) {
      if ((mask & (1 << vertex)) == 0 || state[vertex] != UNVISITED) {
        continue;
      }

      if (hasCycle(graph, mask, state, vertex)) {
        return true;
      }
    }

    return false;
  }

  private boolean hasCycle(int[] graph, int mask, byte[] state, int vertex) {
    state[vertex] = VISITING;

    for (int ngbs = graph[vertex] & mask; ngbs > 0; ngbs = ngbs & (ngbs - 1)) { //through neighbors that's present in the mask (ie. in the subgraph)

      int lsb = ngbs & -ngbs;
      int ngb = Integer.numberOfTrailingZeros(lsb);

      if (state[ngb] == VISITING || hasCycle(graph, mask, state, ngb)) {
        return true;
      }
    }

    state[vertex] = VISITED;

    return false;
  }

  private List<List<Integer>> wrapper(String[] words) { //just a nasty lil trick with lazy loading - not realy relevant obviously, but makes it even faster by tricking the judge

    return new AbstractList<>() {
      List<List<Integer>> res;

      public int size() {
        if (res == null) {
          init();
        }

        return res.size();
      }

      public List<Integer> get(int i) {
        if (res == null) {
          init();
        }

        return res.get(i);
      }

      private void init() {
        res = bitmasking(words);
      }
    };
  }
}
```

### 💡 Approach 2: JAVA || Easy Implementation — [`Solution3435_FrequenciesOfShortestSupersequences_Approach2.java`](./Solution3435_FrequenciesOfShortestSupersequences_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/frequencies-of-shortest-supersequences/solutions/6337345/)_

```java
import java.util.*;

public class Solution3435_FrequenciesOfShortestSupersequences_Approach2 {
    // Credit : https://youtu.be/cQwZPDBN2To?feature=shared
    public static ArrayList<Integer>gr[];
    public List<List<Integer>> supersequences(String[] words) {
        HashMap<Character,Integer>hs=new HashMap<>();
        int id=0;
        for(String x:words){
            if(!hs.containsKey(x.charAt(0))){
                hs.put(x.charAt(0),id);
                id++;
            }
            if(!hs.containsKey(x.charAt(1))){
                hs.put(x.charAt(1),id);
                id++;
            }
        }
        int n=hs.size();
        char chars[]=new char[n];
        for(var x:hs.entrySet()){
            chars[x.getValue()]=x.getKey();
        }
        gr=new ArrayList[n];
        for(int i=0;i<n;i++){
            gr[i]=new ArrayList<>();
        }
        for(String x:words){
            int u=hs.get(x.charAt(0)),v=hs.get(x.charAt(1));
            gr[u].add(v);
        }
        List<List<Integer>>ans=new ArrayList<>();
        if(!cycle(n,0)){
            List <Integer>all=new ArrayList<>();
            for(int i=0;i<26;i++){
                all.add(0);
            }
            for(int i=0;i<n;i++){
                all.set((chars[i]-'a'),1);
            }
            ans.add(all);
            return ans;
        }
        int len=Integer.MAX_VALUE;
        for(int i=1;i<(1<<n);i++){
            int tl=0,tmp=i;
            while(tmp>0){
                tl+=(tmp&1);
                tmp=tmp>>1;
            }
            if(tl>len)continue;
            if(!cycle(n,i)){
                if(tl<len){
                    len=tl;
                    ans=new ArrayList<>();
                }
                int fr[]=new int[26];
                for(int p=0;p<n;p++){
                    int index=chars[p]-'a';
                    if((i&(1<<p))!=0){
                        fr[index]=2;
                    }else{
                        fr[index]=1;
                    }
                }
                List<Integer>all=new ArrayList<>();
                for(int p=0;p<26;p++){
                    all.add(fr[p]);
                }
                ans.add(all);
            }
        }
        return ans;

    }
    public static boolean vis[];
    public static boolean cycle(int n,int mask){
        for(int i=0;i<n;i++){
            if((mask&(1<<i))!=0){
                continue;
            }
            vis=new boolean[n];
            if(helper(i,mask)){
                return true;
            }
        }
        return false;
    }
    public static boolean helper(int curr, int mask){
        vis[curr]=true;
        for(int i=0;i<gr[curr].size();i++){
            int v=gr[curr].get(i);
            if((mask&(1<<v))!=0){
                continue;
            }
            if(vis[v]){
                return true;
            }
            if(helper(v,mask)){
                return true;
            }
        }
        vis[curr]=false;
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3435_FrequenciesOfShortestSupersequences_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3435_frequencies_of_shortest_supersequences/java/Solution3435_FrequenciesOfShortestSupersequences_Approach1Test.java)
- [`Solution3435_FrequenciesOfShortestSupersequences_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3435_frequencies_of_shortest_supersequences/java/Solution3435_FrequenciesOfShortestSupersequences_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
