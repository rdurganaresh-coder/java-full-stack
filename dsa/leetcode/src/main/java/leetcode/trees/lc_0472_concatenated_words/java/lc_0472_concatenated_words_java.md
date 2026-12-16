<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #472 — Concatenated Words

### *Trees & Tries · Array, String, Dynamic Programming, Depth-First Search, Trie, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#472** | 🔴 Hard | Array, String, Dynamic Programming, Depth-First Search, Trie, Sorting | [`Solution0472_ConcatenatedWords_Approach1.java`](./Solution0472_ConcatenatedWords_Approach1.java) · [`Solution0472_ConcatenatedWords_Approach2.java`](./Solution0472_ConcatenatedWords_Approach2.java) | [Open Problem](https://leetcode.com/problems/concatenated-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `words` (**without duplicates**), return _all the**concatenated words** in the given list of_ `words`.

A **concatenated word** is defined as a string that is comprised entirely of at least two shorter words (not necessarily distinct) in the given array.

**Example 1:**
    
    
    **Input:** words = ["cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"]
    **Output:** ["catsdogcats","dogcatsdog","ratcatdogcat"]
    **Explanation:** "catsdogcats" can be concatenated by "cats", "dog" and "cats"; 
    "dogcatsdog" can be concatenated by "dog", "cats" and "dog"; 
    "ratcatdogcat" can be concatenated by "rat", "cat", "dog" and "cat".

**Example 2:**
    
    
    **Input:** words = ["cat","dog","catdog"]
    **Output:** ["catdog"]
    

**Constraints:**

  * `1 <= words.length <= 10^4`
  * `1 <= words[i].length <= 30`
  * `words[i]` consists of only lowercase English letters.
  * All the strings of `words` are **unique**.
  * `1 <= sum(words[i].length) <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0472_ConcatenatedWords_Approach1.java`](./Solution0472_ConcatenatedWords_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

* Word Break I - [Link](https://leetcode.com/problems/word-break/)
* Word Break II - [Link](https://leetcode.com/problems/word-break-ii/)
* Concatenated Words - [Link](https://leetcode.com/problems/concatenated-words/)

Common approach for Word Break I, Word Break II, and Concatenated Words problems.
Concatenated Words is the reverse process of Word Break I, hence can be broken down to Word Break I.

1. Word Break I
      This is the top-Down approach
\t
\t   class Solution {
\t
\t   public boolean wordBreak(String s, List<String> wordDict) {

        // Need to use Boolean[] memo instead of boolean[], because we store both "true" and "false" in this array
        // and need to return our pre-calculated result of "true/"false" when we hit the scenario,
        // if it is not yet precomputed, the value will be "null"

        // If boolean[] is used, then the array will be initialized with "false",
        // this might not be the pre-computed "false"
        return topDown(s, new HashSet<>(wordDict), 0, new Boolean[s.length()]);
       }

\t    private boolean topDown(String s, Set<String> wordDict, int startIndex, Boolean[] memo) {

\t\t// if we reach the beyond the string, then return true
        // s = "leetcode" when "code" is being checked in the IF() of the loop, we reach endIndex == s.length(),
        // and wordDict.contains("code") => true and topDown(s, wordDict, endIndex, memo) needs to return true.
        if(startIndex == s.length()) {
            return true;
        }

        // memo[i] = true means => that the substring from index i can be segmented.
        // memo[startIndex] means => wordDict contains substring from startIndex and it can be segemented.
        if(memo[startIndex] != null) { //Boolean[] array\'s default value is "null"
            return memo[startIndex];
        }

        for(int endIndex = startIndex + 1; endIndex <= s.length(); endIndex++) {
            if(wordDict.contains(s.substring(startIndex, endIndex)) && topDown(s, wordDict, endIndex, memo)) {
                memo[startIndex] = true;
                return true;
            }
        }
        memo[startIndex] = false;
        return false;
         }
       }
\t  Time Complexity : O(n^3)
\t
\t
\t  This is the bottom-up approach, where base case is dp[0] = true, because string of length 0 (empty string) is present in wordDict.
\t   dp[i] = true => means a valid word (word that exists in wordDict) ends at index i.

       class Solution {
\t
       public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] dp = new boolean[s.length() + 1]; //DP array to store previous results.
        dp[0] = true; //default value.

        for(int i=1; i <= s.length(); i++){
            for(int j=0; j < i; j++){
                if(dp[j] && wordDict.contains(s.substring(j, i))){
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
        }
       }

Time Complexity : O(n^3) since substring() in Java version > 7 takes O(n) time.

2. Word Break II - use a HashMap to store previously computed results. You check given string starts with any of the words from wordDict, instead of checking every prefix of \'s\' in wordDict.

\t   class Solution {\t
       public List<String> wordBreak(String s, List<String> wordDict) {\t
        return DFS(s, wordDict, new HashMap<String, List<String>>());
       }

\t   public List<String> DFS(String s, List<String> wordDict, Map<String, List<String>> map){

        if(map.containsKey(s)) return map.get(s);

        List<String> result = new ArrayList<>();
        for(String word : wordDict){
            if(s.startsWith(word)){
               String nextWord = s.substring(word.length());
               if(nextWord.length() == 0)
                   result.add(word);
               else{
                   for(String w : DFS(nextWord, wordDict, map))
                       result.add(word + " " + w);
                   }
            }
        }
        map.put(s, result);
        return result;
        }
       }
\t
Time Complexity: O(n^3).
This approach is too time consuming if the wordDict has millions of words.

Another approach based on Word Break I, where we check if every prefix of given string exists in wordDict -

    class Solution {

    public Map<String, List<String>> memo = new HashMap<String, List<String>>();

    public List<String> wordBreak(String s, List<String> wordDict) {
        return topDown(s, new HashSet<>(wordDict), memo);
    }

    private List<String> topDown(String s, Set<String> wordDict, Map<String, List<String>> memo) {

        if(memo.containsKey(s)) {
            return memo.get(s);
        }

        List<String> result = new ArrayList<String>();
        if(wordDict.contains(s)) {
            result.add(s);
        }

        for(int endIndex = 1; endIndex <= s.length(); endIndex++) {
            if(wordDict.contains(s.substring(0, endIndex))) {
                for (String ss : topDown(s.substring(endIndex), wordDict, memo)) {
                    result.add(s.substring(0, endIndex) + " " + ss);
                }
            }
        }
        memo.put(s, result);
        return result;
    }
    }

3. Concatenated Words - Call Word Break I function to check if a word can be concatenated by the list of words in preWords set.

\t  This is the top-down approach -

       class Solution {
       public List<String> findAllConcatenatedWordsInADict(String[] words) {
        //sort the array in asc order of word length, since longer words are formed by shorter words.
        Arrays.sort(words, (a,b) -> a.length() - b.length());

         List<String> result = new ArrayList<>();

         //list of shorter words
         HashSet<String> preWords = new HashSet<>();

         for(int i=0; i< words.length; i++){
             //Word Break-I problem.
             if(topDown(words[i], preWords, 0, new Boolean[words[i].length()])) {
                 result.add(words[i]);
             }
             preWords.add(words[i]);
         }
         return result;
        }

       private boolean topDown(String s, HashSet<String> wordDict, int startIndex, Boolean[] memo) {
        if(wordDict.isEmpty()) {
            return false;
        }
        // if we reach the beyond the string, then return true
        // s = "leetcode" when "code" is being checked in the IF() of the loop, we reach endIndex == s.length(),
        // and wordDict.contains("code") => true and topDown(s, wordDict, endIndex, memo) needs to return true.
        if(startIndex == s.length()) {
            return true;
        }

        // memo[i] = true means => that the substring from index i can be segmented.
        // memo[startIndex] means => wordDict contains substring from startIndex and it can be segemented.
        if(memo[startIndex] != null) { //Boolean[] array\'s default value is "null"
            return memo[startIndex];
        }

        for(int endIndex = startIndex + 1; endIndex <= s.length(); endIndex++) {
            if(wordDict.contains(s.substring(startIndex, endIndex)) && topDown(s, wordDict, endIndex, memo)) {
                memo[startIndex] = true;
                return true;
            }
        }
        memo[startIndex] = false;
        return false;
       }
       }

\t
This is the bottom-up approach -

       class Solution {\t
       public List<String> findAllConcatenatedWordsInADict(String[] words) {
\t
        //sort the array in asc order of word length, since longer words are formed by shorter words.
        Arrays.sort(words, (a,b) -> a.length() - b.length());

\t\tList<String> result = new ArrayList<>();

        //list of shorter words
        HashSet<String> preWords = new HashSet<>();

        for(int i=0; i< words.length; i++){
            //Word Break-I problem.
            if(wordBreak(words[i], preWords)) result.add(words[i]);
            preWords.add(words[i]);
        }
        return result;
       }

\t   private boolean wordBreak(String s, HashSet<String> preWords){
        if(preWords.isEmpty()) return false;

        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;

        for(int i = 1; i <= s.length(); i++){
            for(int j = 0; j < i; j++){
                if(dp[j] && preWords.contains(s.substring(j, i))){
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
       }
       }
\t
\t
Time Complexity: O(total no.of words * (n^3)) where n = avg length of each word.

_Explanation source: [original post](https://leetcode.com/problems/concatenated-words/solutions/348972/)_

```java
import java.util.*;

public class Solution0472_ConcatenatedWords_Approach1 {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        final Set<String> dictionary = new HashSet<>(Arrays.asList(words));
        final List<String> answer = new ArrayList<>();
        for (final String word : words) {
            final int length = word.length();
            final boolean[] dp = new boolean[length + 1];
            dp[0] = true;
            for (int i = 1; i <= length; ++i) {
                for (int j = (i == length ? 1 : 0); !dp[i] && j < i; ++j) {
                    dp[i] = dp[j] && dictionary.contains(word.substring(j, i)); 
                }
            }
            if (dp[length]) {
                answer.add(word);
            }
        }
        return answer;   
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0472_ConcatenatedWords_Approach2.java`](./Solution0472_ConcatenatedWords_Approach2.java)

```java
import java.util.*;

public class Solution0472_ConcatenatedWords_Approach2 {
    private boolean dfs(final String word, int length, final boolean[] visited, final Set<String> dictionary) {
        if (length == word.length()) {
            return true;
        }
        if (visited[length]) {
            return false;
        }
        visited[length] = true;
        for (int i = word.length() - (length == 0 ? 1 : 0); i > length; --i) {
            if (dictionary.contains(word.substring(length, i)) 
                && dfs(word, i, visited, dictionary)) {
                return true;
            }
            
        }
        return false;
    }
    
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        final Set<String> dictionary = new HashSet<>(Arrays.asList(words));
        final List<String> answer = new ArrayList<>();
        for (final String word : words) {
            final int length = word.length();
            final boolean[] visited = new boolean[length];
            if (dfs(word, 0, visited, dictionary)) {
                answer.add(word);
            }
        }
        return answer;   
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0472_ConcatenatedWords_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0472_concatenated_words/java/Solution0472_ConcatenatedWords_Approach1Test.java)
- [`Solution0472_ConcatenatedWords_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0472_concatenated_words/java/Solution0472_ConcatenatedWords_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
