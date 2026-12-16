[← Back to Strings](../../README.md)

# 🧩 #804 — Unique Morse Code Words (Python)

## 📖 Problem Statement

International Morse Code defines a standard encoding where each letter is mapped to a series of dots and dashes, as follows:

  * `'a'` maps to `".-"`,
  * `'b'` maps to `"-..."`,
  * `'c'` maps to `"-.-."`, and so on.



For convenience, the full table for the `26` letters of the English alphabet is given below:
    
    
    [".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."]

Given an array of strings `words` where each word can be written as a concatenation of the Morse code of each letter.

  * For example, `"cab"` can be written as `"-.-..--..."`, which is the concatenation of `"-.-."`, `".-"`, and `"-..."`. We will call such a concatenation the **transformation** of a word.



Return _the number of different**transformations** among all words we have_.

**Example 1:**
    
    
    **Input:** words = ["gin","zen","gig","msg"]
    **Output:** 2
    **Explanation:** The transformation of each word is:
    "gin" -> "--...-."
    "zen" -> "--...-."
    "gig" -> "--...--."
    "msg" -> "--...--."
    There are 2 different transformations: "--...-." and "--...--.".
    

**Example 2:**
    
    
    **Input:** words = ["a"]
    **Output:** 1
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 12`
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0804_UniqueMorseCodeWords_Approach1_test.py`](../../../../../../test/python/strings/lc_0804_unique_morse_code_words/Solution0804_UniqueMorseCodeWords_Approach1_test.py) · [`Solution0804_UniqueMorseCodeWords_Approach2_test.py`](../../../../../../test/python/strings/lc_0804_unique_morse_code_words/Solution0804_UniqueMorseCodeWords_Approach2_test.py) · [`Solution0804_UniqueMorseCodeWords_Approach3_test.py`](../../../../../../test/python/strings/lc_0804_unique_morse_code_words/Solution0804_UniqueMorseCodeWords_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0804_UniqueMorseCodeWords_Approach1.py`](./Solution0804_UniqueMorseCodeWords_Approach1.py)

```python
class Solution0804_UniqueMorseCodeWords_Approach1(object):
    def uniqueMorseRepresentations(self, words):
        MORSE = [".-","-...","-.-.","-..",".","..-.","--.",
                 "....","..",".---","-.-",".-..","--","-.",
                 "---",".--.","--.-",".-.","...","-","..-",
                 "...-",".--","-..-","-.--","--.."]

        seen = {"".join(MORSE[ord(c) - ord('a')] for c in word)
                for word in words}

        return len(seen)
```

### 🐍 Python 2: 😼Binary Trie vs Hashing: Important Data Structure in Java & Python — [`Solution0804_UniqueMorseCodeWords_Approach2.py`](./Solution0804_UniqueMorseCodeWords_Approach2.py)

#### 📝 Explanation

**Hashing**

Each word turns into exactly one Morse string. We build that string letter by letter by looking up each letter's code in the table, then put it into a set. Equal transformations land on the same set entry, so the size of the set is the number of different transformations.

- **Time Complexity:** $O(S)$, where $S$ is the total number of letters in `words`. Every letter adds at most 4 symbols, and hashing a string is linear in its length.
- **Space Complexity:** $O(S)$ for the stored strings.

This is already optimal. The Trie below is **not needed** for this problem, but it works, and it is an interesting data structure that is good to know. It shows up again in problems about prefixes, autocomplete and word search.

**Idea 1**

What does the set actually do for us? It answers one question: "have I seen this exact sequence of symbols before?"

A Trie (prefix tree) answers the same question without ever building the string. Every node stands for the sequence of symbols read so far. From a node we can step to a child for the next symbol. Reading a transformation symbol by symbol from the root therefore walks a path, and:

- Two equal transformations walk the **same** path and end on the **same** node.
- Two different transformations end on **different** nodes, even if one is a prefix of the other (`"."` for `e` ends one step before `".-"` for `a`).

So counting different transformations is the same as counting different end nodes. We store a flag `isWord` on every node. When a word ends on a node whose flag is still `false`, we found a new transformation: increase `r` and set the flag. If the flag is already `true`, an earlier word produced the same transformation, and we skip it.

Here is the Trie for `["a", "i", "at", "an", "we"]`:

There are 4 nodes with `isWord`, so the answer is 4.

<details>
<summary> Reveal Diagram Code</summary>
graph TD
    R((root)) -->|". (0)"| D(( ))
    D -->|". (0)"| I["i"]
    D -->|"- (1)"| A["a"]
    A -->|"- (1)"| AT["at"]
    AT -->|". (0)"| AN["an, we"]
    classDef word fill:#ffe08a,stroke:#b8860b,color:#000
    class I,A,AT,AN word
</details>

**Idea 2**

Morse has only two symbols, so every node needs only two children. A usual Trie over lowercase letters has `children = new Trie[26]` and indexes it with `ch - 'a'`. Here we use `children = new Trie[2]`, a **binary Trie**.

To index that array, each symbol has to become 0 or 1. We could read the Morse string and translate on every step:

Instead, we do this translation once, by hand, and store the table directly as numbers: dot $\rightarrow$ 0, dash $\rightarrow$ 1. For example `a = ".-"` becomes `{0,1}` and `b = "-..."` becomes `{1,0,0,0}`. That is why `CONVERSION` is an `int[][]`:

- Each value is already the child index, so `t.children[c]` needs no comparison or branching.
- No Morse strings are built or parsed at runtime.
- The table is `static final`, so it exists once for all test cases.

**2 Trie**

_Note: `__slots__` in Python stops every node from carrying its own attribute dictionary, which makes each node smaller. The algorithm works the same without it._

- **Time Complexity:** $O(S)$. Every letter walks at most 4 edges, each in $O(1)$.
- **Space Complexity:** $O(S)$. Every letter creates at most 4 new nodes, so there are at most $4S + 1$ nodes.

**Conclusion**

Hashing is faster here, however both solutions are valid and good to practice. Comparison: The first 5 submissions are the Trie. The last 5 are the Hashing approach. Yes I came up with Trie before hashing so to say.

---

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/unique-morse-code-words/solutions/8612912/)_

```python
class Solution0804_UniqueMorseCodeWords_Approach2:
    MORSE = [".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."]

    def uniqueMorseRepresentations(self, words):
        # Intuition: equal transformations collapse into one set entry
        seen = set()
        for word in words:
            sb = []
            for c in word:
                sb.append(self.MORSE[ord(c) - ord('a')])
            seen.add("".join(sb))
        return len(seen)
```

### 🐍 Python 3: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0804_UniqueMorseCodeWords_Approach3.py`](./Solution0804_UniqueMorseCodeWords_Approach3.py)

#### 📝 Explanation

**Intuition**

This problem asks us to convert words to Morse code and count how many unique Morse code representations exist. Each letter maps to a specific Morse code pattern, and we need to transform each word into its Morse representation, then count distinct transformations using a set to handle duplicates automatically.

**Approach**

We'll use a mapping and deduplication strategy:
1. **Morse code lookup table**: Define the 26 Morse patterns for a-z
2. **Word iteration**: Process each word in the input list
3. **Character transformation**: For each character, find its Morse code using ASCII offset (ord(j) - 97)
4. **Concatenation**: Build the complete Morse representation by joining all character codes
5. **Set insertion**: Add each Morse transformation to a set (automatically handles duplicates)
6. **Count unique**: Return the size of the set (number of unique transformations)

This approach efficiently handles duplicate transformations by leveraging set properties.

**Complexity**

- Time complexity: $$O(n \times m)$$
  Where n is the number of words and m is the average word length, for processing all characters.

- Space complexity: $$O(n \times m)$$
  In worst case, all words have unique Morse representations stored in the set.

_Explanation source: [original post](https://leetcode.com/problems/unique-morse-code-words/solutions/7250163/)_

```python
class Solution0804_UniqueMorseCodeWords_Approach3:
    def uniqueMorseRepresentations(self, words):
        s = set()
        code = [".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."]

        for i in words:
            l = ""
            for j in i:
                l += code[ord(j)-97]
            s.add(l)
        return len(s)
```
