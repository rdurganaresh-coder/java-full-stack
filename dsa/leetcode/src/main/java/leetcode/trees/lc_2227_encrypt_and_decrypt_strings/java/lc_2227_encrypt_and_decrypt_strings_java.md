<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2227 — Encrypt and Decrypt Strings

### *Trees & Tries · Array, Hash Table, String, Design, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2227** | 🔴 Hard | Array, Hash Table, String, Design, Trie | [`Solution2227_EncryptAndDecryptStrings.java`](./Solution2227_EncryptAndDecryptStrings.java) | [Open Problem](https://leetcode.com/problems/encrypt-and-decrypt-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a character array `keys` containing **unique** characters and a string array `values` containing strings of length 2. You are also given another string array `dictionary` that contains all permitted original strings after decryption. You should implement a data structure that can encrypt or decrypt a **0-indexed** string.

A string is **encrypted** with the following process:

  1. For each character `c` in the string, we find the index `i` satisfying `keys[i] == c` in `keys`.
  2. Replace `c` with `values[i]` in the string.



Note that in case a character of the string is **not present** in `keys`, the encryption process cannot be carried out, and an empty string `""` is returned.

A string is **decrypted** with the following process:

  1. For each substring `s` of length 2 occurring at an even index in the string, we find an `i` such that `values[i] == s`. If there are multiple valid `i`, we choose **any** one of them. This means a string could have multiple possible strings it can decrypt to.
  2. Replace `s` with `keys[i]` in the string.



Implement the `Encrypter` class:

  * `Encrypter(char[] keys, String[] values, String[] dictionary)` Initializes the `Encrypter` class with `keys, values`, and `dictionary`.
  * `String encrypt(String word1)` Encrypts `word1` with the encryption process described above and returns the encrypted string.
  * `int decrypt(String word2)` Returns the number of possible strings `word2` could decrypt to that also appear in `dictionary`.



**Example 1:**
    
    
    **Input**
    ["Encrypter", "encrypt", "decrypt"]
    [[['a', 'b', 'c', 'd'], ["ei", "zf", "ei", "am"], ["abcd", "acbd", "adbc", "badc", "dacb", "cadb", "cbda", "abad"]], ["abcd"], ["eizfeiam"]]
    **Output**
    [null, "eizfeiam", 2]
    
    **Explanation**
    Encrypter encrypter = new Encrypter([['a', 'b', 'c', 'd'], ["ei", "zf", "ei", "am"], ["abcd", "acbd", "adbc", "badc", "dacb", "cadb", "cbda", "abad"]);
    encrypter.encrypt("abcd"); // return "eizfeiam". 
                               // 'a' maps to "ei", 'b' maps to "zf", 'c' maps to "ei", and 'd' maps to "am".
    encrypter.decrypt("eizfeiam"); // return 2. 
                                  // "ei" can map to 'a' or 'c', "zf" maps to 'b', and "am" maps to 'd'. 
                                  // Thus, the possible strings after decryption are "abad", "cbad", "abcd", and "cbcd". 
                                  // 2 of those strings, "abad" and "abcd", appear in dictionary, so the answer is 2.
    

**Constraints:**

  * `1 <= keys.length == values.length <= 26`
  * `values[i].length == 2`
  * `1 <= dictionary.length <= 100`
  * `1 <= dictionary[i].length <= 100`
  * All `keys[i]` and `dictionary[i]` are **unique**.
  * `1 <= word1.length <= 2000`
  * `2 <= word2.length <= 200`
  * All `word1[i]` appear in `keys`.
  * `word2.length` is even.
  * `keys`, `values[i]`, `dictionary[i]`, `word1`, and `word2` only contain lowercase English letters.
  * At most `200` calls will be made to `encrypt` and `decrypt` **in total**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2227_EncryptAndDecryptStrings.java`](./Solution2227_EncryptAndDecryptStrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

The hashmap `enc` help binding each paire of `keys[i]` and `values[i]`,
so that we can encrypt a char to the string in `O(1)`

`count` counts the frequency of words in `dictionary` after `encrypt`,
then we can used in `decrypt` in `O(1)`.
<br>

**Complexity**

`Encrypter`  Time `O(n)`      Space `O(n)`
`encrypt`    Time `O(word1)`  Space `O(word1)`
`decrypt`    Time `O(1)`      Space `O(1)`
<br>

**Note**

Not all word can be "encrypt",
For character `c`, if we can\'t find the index `i` satisfying `keys[i] == c` in keys.
The behavior are **NOT** clearly defined.

In my opinion we should do nothing but keep the original character,
(the standard solution of OJ doesn\'t work as I suggest)

These kind of test cases are not present in the original test cases set,
but recedntly blindly added to the test cases.

The descrption of probelm should be fixed, not blindly add an appropriat test cases.

It\'s like, a bug is reported and not guarded by tests,
then LC adds a test but not fix anything at all.

**Java**

**C++**

**Python**
3-lines Python.
`decrypt` method is not missing, `defined` in `init`
I remoded unnecessay code from default template.

_Explanation source: [original post](https://leetcode.com/problems/encrypt-and-decrypt-strings/solutions/1909025/)_

```java
import java.util.*;

public class Solution2227_EncryptAndDecryptStrings {
    class Encrypter {
    
        public Encrypter(char[] keys, String[] values, String[] dictionary) {
            
        }
        
        public String encrypt(String word1) {
            
        }
        
        public int decrypt(String word2) {
            
        }
    }
    
    /**
     * Your Encrypter object will be instantiated and called as such:
     * Encrypter obj = new Encrypter(keys, values, dictionary);
     * String param_1 = obj.encrypt(word1);
     * int param_2 = obj.decrypt(word2);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2227_EncryptAndDecryptStringsTest.java`](../../../../../../test/java/leetcode/trees/lc_2227_encrypt_and_decrypt_strings/java/Solution2227_EncryptAndDecryptStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
