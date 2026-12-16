<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1268 — Search Suggestions System

### *Trees & Tries · Array, String, Binary Search, Trie, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1268** | 🟡 Medium | Array, String, Binary Search, Trie, Sorting, Heap (Priority Queue) | [`Solution1268_SearchSuggestionsSystem_Approach1.java`](./Solution1268_SearchSuggestionsSystem_Approach1.java) · [`Solution1268_SearchSuggestionsSystem_Approach2.java`](./Solution1268_SearchSuggestionsSystem_Approach2.java) · [`Solution1268_SearchSuggestionsSystem_Approach3.java`](./Solution1268_SearchSuggestionsSystem_Approach3.java) | [Open Problem](https://leetcode.com/problems/search-suggestions-system/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `products` and a string `searchWord`.

Design a system that suggests at most three product names from `products` after each character of `searchWord` is typed. Suggested products should have common prefix with `searchWord`. If there are more than three products with a common prefix return the three lexicographically minimums products.

Return _a list of lists of the suggested products after each character of_`searchWord` _is typed_.

**Example 1:**
    
    
    **Input:** products = ["mobile","mouse","moneypot","monitor","mousepad"], searchWord = "mouse"
    **Output:** [["mobile","moneypot","monitor"],["mobile","moneypot","monitor"],["mouse","mousepad"],["mouse","mousepad"],["mouse","mousepad"]]
    **Explanation:** products sorted lexicographically = ["mobile","moneypot","monitor","mouse","mousepad"].
    After typing m and mo all products match and we show user ["mobile","moneypot","monitor"].
    After typing mou, mous and mouse the system suggests ["mouse","mousepad"].
    

**Example 2:**
    
    
    **Input:** products = ["havana"], searchWord = "havana"
    **Output:** [["havana"],["havana"],["havana"],["havana"],["havana"],["havana"]]
    **Explanation:** The only word "havana" will be always suggested while typing the search word.
    

**Constraints:**

  * `1 <= products.length <= 1000`
  * `1 <= products[i].length <= 3000`
  * `1 <= sum(products[i].length) <= 2 * 10^4`
  * All the strings of `products` are **unique**.
  * `products[i]` consists of lowercase English letters.
  * `1 <= searchWord.length <= 1000`
  * `searchWord` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1268_SearchSuggestionsSystem_Approach1.java`](./Solution1268_SearchSuggestionsSystem_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I found much more intuitive to iterate through every substring (0, k) of S asking each word in the product array if it starts with the substring, if it does, I add it to a PriorityQueue which is comparing lexographhically, that way you just need to poll() 3 times to find the most accurate results.

_Explanation source: [original post](https://leetcode.com/problems/search-suggestions-system/solutions/471718/)_

```java
import java.util.*;

public class Solution1268_SearchSuggestionsSystem_Approach1 {
    // Equivalent code for lower_bound in Java
    int lower_bound(String[] products, int start, String word) {
        int i = start, j = products.length, mid;
        while (i < j) {
            mid = (i + j) / 2;
            if (products[mid].compareTo(word) >= 0)
                j = mid;
            else
                i = mid + 1;
        }
        return i;
    }
public
    List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);
        List<List<String>> result = new ArrayList<>();
        int start = 0, bsStart = 0, n = products.length;
        String prefix = new String();
        for (char c : searchWord.toCharArray()) {
            prefix += c;

            // Get the starting index of word starting with `prefix`.
            start = lower_bound(products, bsStart, prefix);

            // Add empty vector to result.
            result.add(new ArrayList<>());

            // Add the words with the same prefix to the result.
            // Loop runs until `i` reaches the end of input or 3 times or till the
            // prefix is same for `products[i]` Whichever comes first.
            for (int i = start; i < Math.min(start + 3, n); i++) {
                if (products[i].length() < prefix.length() || !products[i].substring(0, prefix.length()).equals(prefix))
                    break;
                result.get(result.size() - 1).add(products[i]);
            }

            // Reduce the size of elements to binary search on since we know
            bsStart = Math.abs(start);
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1268_SearchSuggestionsSystem_Approach2.java`](./Solution1268_SearchSuggestionsSystem_Approach2.java)

```java
import java.util.*;

// Custom class Trie with function to get 3 words starting with given prefix
class Trie {

    // Node definition of a trie
    class Node {
        boolean isWord = false;
        List<Node> children = Arrays.asList(new Node[26]);
    };
    Node Root, curr;
    List<String> resultBuffer;

    // Runs a DFS on trie starting with given prefix and adds all the words in the resultBuffer, limiting result size to 3
    void dfsWithPrefix(Node curr, String word) {
        if (resultBuffer.size() == 3)
            return;
        if (curr.isWord)
            resultBuffer.add(word);

        // Run DFS on all possible paths.
        for (char c = 'a'; c <= 'z'; c++)
            if (curr.children.get(c - 'a') != null)
                dfsWithPrefix(curr.children.get(c - 'a'), word + c);
    }
    Trie() {
        Root = new Node();
    }

    // Inserts the string in trie.
    void insert(String s) {

        // Points curr to the root of trie.
        curr = Root;
        for (char c : s.toCharArray()) {
            if (curr.children.get(c - 'a') == null)
                curr.children.set(c - 'a', new Node());
            curr = curr.children.get(c - 'a');
        }

        // Mark this node as a completed word.
        curr.isWord = true;
    }
    List<String> getWordsStartingWith(String prefix) {
        curr = Root;
        resultBuffer = new ArrayList<String>();
        // Move curr to the end of prefix in its trie representation.
        for (char c : prefix.toCharArray()) {
            if (curr.children.get(c - 'a') == null)
                return resultBuffer;
            curr = curr.children.get(c - 'a');
        }
        dfsWithPrefix(curr, prefix);
        return resultBuffer;
    }
};
public class Solution1268_SearchSuggestionsSystem_Approach2 {
    List<List<String>> suggestedProducts(String[] products,
                                         String searchWord) {
        Trie trie = new Trie();
        List<List<String>> result = new ArrayList<>();
        // Add all words to trie.
        for (String w : products)
            trie.insert(w);
        String prefix = new String();
        for (char c : searchWord.toCharArray()) {
            prefix += c;
            result.add(trie.getWordsStartingWith(prefix));
        }
        return result;
    }
};
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1268_SearchSuggestionsSystem_Approach3.java`](./Solution1268_SearchSuggestionsSystem_Approach3.java)

```java
import java.util.*;

public class Solution1268_SearchSuggestionsSystem_Approach3 {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        List<List<String>> res = new ArrayList<>();
        Arrays.sort(products);

        int l = 0;
        int r = products.length - 1;
        for (int i = 0; i < searchWord.length(); i++) {
            while (l <= r && (products[l].length() <= i || products[l].charAt(i) != searchWord.charAt(i)))
                l++;
            while (l <= r && (products[r].length() <= i || products[r].charAt(i) != searchWord.charAt(i)))
                r--;
                
            List<String> list = new ArrayList<>();
            for (int j = l; j < l + 3 && j <= r; j++) {
                list.add(products[j]);
            }
            res.add(list);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1268_SearchSuggestionsSystem_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1268_search_suggestions_system/java/Solution1268_SearchSuggestionsSystem_Approach1Test.java)
- [`Solution1268_SearchSuggestionsSystem_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1268_search_suggestions_system/java/Solution1268_SearchSuggestionsSystem_Approach2Test.java)
- [`Solution1268_SearchSuggestionsSystem_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1268_search_suggestions_system/java/Solution1268_SearchSuggestionsSystem_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
