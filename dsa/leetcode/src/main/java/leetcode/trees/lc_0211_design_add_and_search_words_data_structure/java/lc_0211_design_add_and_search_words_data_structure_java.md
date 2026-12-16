<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #211 — Design Add and Search Words Data Structure

### *Trees & Tries · String, Depth-First Search, Design, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#211** | 🟡 Medium | String, Depth-First Search, Design, Trie | [`Solution0211_DesignAddAndSearchWordsDataStructure.java`](./Solution0211_DesignAddAndSearchWordsDataStructure.java) | [Open Problem](https://leetcode.com/problems/design-add-and-search-words-data-structure/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a data structure that supports adding new words and finding if a string matches any previously added string.

Implement the `WordDictionary` class:

  * `WordDictionary()` Initializes the object.
  * `void addWord(word)` Adds `word` to the data structure, it can be matched later.
  * `bool search(word)` Returns `true` if there is any string in the data structure that matches `word` or `false` otherwise. `word` may contain dots `'.'` where dots can be matched with any letter.



**Example:**
    
    
    **Input**
    ["WordDictionary","addWord","addWord","addWord","search","search","search","search"]
    [[],["bad"],["dad"],["mad"],["pad"],["bad"],[".ad"],["b.."]]
    **Output**
    [null,null,null,null,false,true,true,true]
    
    **Explanation**
    WordDictionary wordDictionary = new WordDictionary();
    wordDictionary.addWord("bad");
    wordDictionary.addWord("dad");
    wordDictionary.addWord("mad");
    wordDictionary.search("pad"); // return False
    wordDictionary.search("bad"); // return True
    wordDictionary.search(".ad"); // return True
    wordDictionary.search("b.."); // return True
    

**Constraints:**

  * `1 <= word.length <= 25`
  * `word` in `addWord` consists of lowercase English letters.
  * `word` in `search` consist of `'.'` or lowercase English letters.
  * There will be at most `2` dots in `word` for `search` queries.
  * At most `10^4` calls will be made to `addWord` and `search`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0211_DesignAddAndSearchWordsDataStructure.java`](./Solution0211_DesignAddAndSearchWordsDataStructure.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**So, to design a DS we only need to support 3 function\'s for this data structure.**

* One is the **constructor** that\'s gonna intialize the object.
* One is **Adding** the **word\'s**, but all of them are lower case from **a to z**
* One is **Searching** a **word**, and the word can contains any character from **a - z**. But there is **1 additional character** it contains, **"."** character `[And what they told "." character is a wild card, can match any character easily in the string]`

**The brute force way to solve this problem** is pretty simple, "*having a list of words & then just for every search we would just see, if this search match any of the word in input list*." **[But it\'s not an efficient way]**

Let\'s talk about, **efficient way to solve this problem**. And for that we require **Trie data structure** a.k.a **Prefix tree**

Let\'s understand **Trie first**,
**Trie** is basically a **tree** that has some kind of **root node** & each node can have up to **26 children in this problem**. Because we have **lower case character from a to z**. So, basically each **node represent\'s a single character**. And each node could have up to 26 additional children:

And basically word in this example means, let\'s take **"a"** having child **"b" -> with "c"**, so that\'s will be a **single word**. And if we insert the word **"abc"** in our **trie**, so basically how\'s it looks like:

One additional thing we have to say is, for a particular node such as **"c"** this is the **end of the word**. Because if we **added another word** example:- **"ab"**. So, we don\'t add them back again as if you notice they are already available to us, we just **gonna re-use** these characters. So, we have 2 word\'s along this **path "abc" & "ab"**
Basically, all words start with **"a"** are gonna be here, that\'s what it make it **efficient**. That\'s why it\'s called **prefix tree**.

`Now, you have understood how Trie aka Prefix Tree work.`

Now let\'s take an example & build our tree,
**Input**

**Output**

* The first word we add is **"bad". "b" -> "a" -> "d"**

* Next we adding another word **"dad"**. So, we have to start with **different path**. As, these two word\'s have a **different prefix**. One start with **"b"** and one start with **"d"**. So, let\'s add it: **"d" -> "a" -> "d"**

* We have one last word before we start searching, this one gonna be **"mad"**. So, we don\'t have **"m"**, then let\'s add it: **"m" -> "a" -> "d"**

So far we have **3 word\'s** and all of them end with different **"d"**. But they all **3 of them have different prefix** that\'s why they are along different path\'s.

`Now let\'s go for searching path:-`

* So, first word we gonna search for **"pad"**. We gonna **start** at **beginning**. First we gonna try are there any **"p"** in this. That means immediately we **return false** as **"pad"** doesn\'t exist in our input.

* Now, we search another word **"bad"**. So, we **start at the root** and see there are any **"b"**. Yes, we have **"b"**. now we check does this **"b"** have a child **"a"**, yes it does. Now last character **"d"** does **"a"** has a child **"d"**, yes it does have. Lastly we have to say the last character **"d"** is in our **trie**, which designated as the end of the word. Sice it\'s **marked red**. Therefore, we **return true** for this input **"bad"**

* Now, in this search we have **".ad"**, the dot **"."** character matches any character. So, we start at the root and go to any of the path and to do that we have to use **DFS or backtracking approach**. So, let\'s say first path we decided **"b"**. now we check does this **"b"** have a child **"a"**, yes it does. Now last character **"d"** does **"a"** has a child **"d"**, yes it does have. Lastly we have to say the last character **"d"** in our trie, is designated as the end of the word. Therefore, we **return true** for this input **".ad"**

* One last search, In this we have **"b.."**. So, we start at the root and see there are any **"b"**. Yes, we have **"b"**. Now we check do we have any character to go below for our current dot **"."**, yes we have **"a"**. Now we are looking for any character for our last **dot "."** Yes we have **"d"** & it is end of the word. Therefore, we **return true** for this input **"b.."**

Now understand this ***VISUALLY, it\'s not super hard.***

**Now, let\'s code it up:**

**Java**

**C++**

**Python**

ANALYSIS :-
* **Time Complexity :-** BigO(M) for well defined words, But in worse case BigO(M.26^N)

* **Space Complexity :-** BigO(1) for well defined words, But for worst case BigO(M)

_Explanation source: [original post](https://leetcode.com/problems/design-add-and-search-words-data-structure/solutions/1725327/)_

```java
import java.util.*;

public class Solution0211_DesignAddAndSearchWordsDataStructure {
    /**
     * Your WordDictionary object will be instantiated and called as such:
     * WordDictionary obj = new WordDictionary();
     * obj.addWord(word);
     * boolean param_2 = obj.search(word);
     */
    
    class WordDictionary {
    
        Node root;
    
        private class Node {
    
            char value;
            boolean isWord;
            Node[] children;
    
            public Node(char value) {
                this.value = value;
                isWord = false;
                children = new Node[26];
            }
        }
    
        public WordDictionary() {
            root = new Node('\0');
        }
    
        public void addWord(String word) {
            Node curr = root;
    
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
    
                if (curr.children[ch - 'a'] == null) {
                    curr.children[ch - 'a'] = new Node(ch);
                }
    
                curr = curr.children[ch - 'a'];
            }
    
            curr.isWord = true;
        }
    
        // TC O(m^2)
        public boolean search(String word) {
            return searchHelper(word, root, 0);
        }
    
        private boolean searchHelper(String word, Node curr, int index) {
            for (int i = index; i < word.length(); i++) {
                char ch = word.charAt(i);
    
                if (ch == '.') {
                    for (Node temp : curr.children) {
                        if (temp != null && searchHelper(word, temp, i + 1)) {
                            return true;
                        }
                    }
    
                    return false;
                }
    
                if (curr.children[ch - 'a'] == null) {
                    return false;
                }
    
                curr = curr.children[ch - 'a'];
            }
    
            return curr.isWord;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0211_DesignAddAndSearchWordsDataStructureTest.java`](../../../../../../test/java/leetcode/trees/lc_0211_design_add_and_search_words_data_structure/java/Solution0211_DesignAddAndSearchWordsDataStructureTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
