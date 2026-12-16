[← Back to Strings](../../README.md)

# 🧩 #824 — Goat Latin (Python)

## 📖 Problem Statement

You are given a string `sentence` that consist of words separated by spaces. Each word consists of lowercase and uppercase letters only.

We would like to convert the sentence to "Goat Latin" (a made-up language similar to Pig Latin.) The rules of Goat Latin are as follows:

  * If a word begins with a vowel (`'a'`, `'e'`, `'i'`, `'o'`, or `'u'`), append `"ma"` to the end of the word. 
    * For example, the word `"apple"` becomes `"applema"`.
  * If a word begins with a consonant (i.e., not a vowel), remove the first letter and append it to the end, then add `"ma"`. 
    * For example, the word `"goat"` becomes `"oatgma"`.
  * Add one letter `'a'` to the end of each word per its word index in the sentence, starting with `1`. 
    * For example, the first word gets `"a"` added to the end, the second word gets `"aa"` added to the end, and so on.



Return _the final sentence representing the conversion from sentence to Goat Latin_.

**Example 1:**
    
    
    **Input:** sentence = "I speak Goat Latin"
    **Output:** "Imaa peaksmaaa oatGmaaaa atinLmaaaaa"
    

**Example 2:**
    
    
    **Input:** sentence = "The quick brown fox jumped over the lazy dog"
    **Output:** "heTmaa uickqmaaa rownbmaaaa oxfmaaaaa umpedjmaaaaaa overmaaaaaaa hetmaaaaaaaa azylmaaaaaaaaa ogdmaaaaaaaaaa"
    

**Constraints:**

  * `1 <= sentence.length <= 150`
  * `sentence` consists of English letters and spaces.
  * `sentence` has no leading or trailing spaces.
  * All the words in `sentence` are separated by a single space.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0824_GoatLatin_Approach1_test.py`](../../../../../../test/python/strings/lc_0824_goat_latin/Solution0824_GoatLatin_Approach1_test.py) · [`Solution0824_GoatLatin_Approach2_test.py`](../../../../../../test/python/strings/lc_0824_goat_latin/Solution0824_GoatLatin_Approach2_test.py)

### 🐍 Python 1: BRUTE FORCE APPROACH AND EASIEST TO UNDERSTAND FROM ALL THE SOLUTIONS — [`Solution0824_GoatLatin_Approach1.py`](./Solution0824_GoatLatin_Approach1.py)

```python
class Solution0824_GoatLatin_Approach1(object):
    def toGoatLatin(self, sentence):
        vowels='AEIOUaeiou'
        l=sentence.split()
        l2=[]
        for i in range(len(l)):
            if l[i][0] in vowels:
                a=l[i]+'ma'+('a'*(i+1))
                l2.append(a)
            else:
                x=l[i][:1]
                b=l[i][1:]+x+'ma'+('a'*(i+1))
                l2.append(b)
        return ' '.join(l2)
```

### 🐍 Python 2: Beats 100% — [`Solution0824_GoatLatin_Approach2.py`](./Solution0824_GoatLatin_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
**O(N)**

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**O(N)**

_Explanation source: [original post](https://leetcode.com/problems/goat-latin/solutions/7371118/)_

```python
class Solution0824_GoatLatin_Approach2(object):
    def toGoatLatin(self, sentence):
        """
        :type sentence: str
        :rtype: str
        """
        a='a'
        words=sentence.split()
        for i in range(len(words)):
            if words[i][0] in "aeiouAEIOU":
                words[i]+="ma"
            else:
                words[i]=words[i][1:]+words[i][0]+"ma"
            words[i]+=a
            a+='a'
        return ' '.join(words)
```
