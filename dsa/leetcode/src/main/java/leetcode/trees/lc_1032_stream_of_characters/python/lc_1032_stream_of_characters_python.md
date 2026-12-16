[← Back to Trees & Tries](../../README.md)

# 🧩 #1032 — Stream of Characters (Python)

## 📖 Problem Statement

Design an algorithm that accepts a stream of characters and checks if a suffix of these characters is a string of a given array of strings `words`.

For example, if `words = ["abc", "xyz"]` and the stream added the four characters (one by one) `'a'`, `'x'`, `'y'`, and `'z'`, your algorithm should detect that the suffix `"xyz"` of the characters `"axyz"` matches `"xyz"` from `words`.

Implement the `StreamChecker` class:

  * `StreamChecker(String[] words)` Initializes the object with the strings array `words`.
  * `boolean query(char letter)` Accepts a new character from the stream and returns `true` if any non-empty suffix from the stream forms a word that is in `words`.



**Example 1:**
    
    
    **Input**
    ["StreamChecker", "query", "query", "query", "query", "query", "query", "query", "query", "query", "query", "query", "query"]
    [[["cd", "f", "kl"]], ["a"], ["b"], ["c"], ["d"], ["e"], ["f"], ["g"], ["h"], ["i"], ["j"], ["k"], ["l"]]
    **Output**
    [null, false, false, false, true, false, true, false, false, false, false, false, true]
    
    **Explanation**
    StreamChecker streamChecker = new StreamChecker(["cd", "f", "kl"]);
    streamChecker.query("a"); // return False
    streamChecker.query("b"); // return False
    streamChecker.query("c"); // return False
    streamChecker.query("d"); // return True, because 'cd' is in the wordlist
    streamChecker.query("e"); // return False
    streamChecker.query("f"); // return True, because 'f' is in the wordlist
    streamChecker.query("g"); // return False
    streamChecker.query("h"); // return False
    streamChecker.query("i"); // return False
    streamChecker.query("j"); // return False
    streamChecker.query("k"); // return False
    streamChecker.query("l"); // return True, because 'kl' is in the wordlist
    

**Constraints:**

  * `1 <= words.length <= 2000`
  * `1 <= words[i].length <= 200`
  * `words[i]` consists of lowercase English letters.
  * `letter` is a lowercase English letter.
  * At most `4 * 10^4` calls will be made to query.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1032_StreamOfCharacters_test.py`](../../../../../../test/python/trees/lc_1032_stream_of_characters/Solution1032_StreamOfCharacters_test.py)

### 🐍 Python 1: 🔥 Reverse the Words, Not Your Brain! Trie + Circular Buffer | Full Dry Run | C++ / Python / Java — [`Solution1032_StreamOfCharacters.py`](./Solution1032_StreamOfCharacters.py)

#### 📝 Explanation

**📌 Problem in One Line**

Letters arrive one at a time. After **each** letter, return `true` if **some suffix of everything received so far** is a word from the given dictionary.

Example: `words = ["cd", "f", "kl"]`, stream `a, b, c, d, e, f`
- after `d` the stream is `abcd`, and its suffix `"cd"` is a word, so `true`
- after `f` the stream is `abcdef`, and its suffix `"f"` is a word, so `true`
- every other query returns `false`

---

**💡 Intuition**

**Why a normal trie fails**

A normal trie matches a word **from its first letter**. That works when we know where a word starts. In a stream we never know where a match starts. It could start at any earlier position, so we would have to try every starting point after every letter. That is slow.

**The key flip**

We **do** know where a match must end: at the letter that just arrived. So we match **backward**, starting from the newest letter.

To match backward, we store each dictionary word **reversed** in the trie.

If the stream is `... x a b c`, we read the stream from the end (`c`, `b`, `a`) and follow the same path in the trie. Reading the stream backward and reading the reversed word forward are the same thing.

**Why we can return `true` at the *first* `isEnd`**

`isEnd` on a node means "the letters walked so far, read backward, form a complete word". That word is a suffix of the stream, which is exactly what the problem asks for. We don't need the longest match or the shortest match, only whether **any** match exists. So we return `true` immediately.

**Why a query is cheap**

The trie has depth at most `L`, the length of the longest word. The backward walk stops as soon as a trie edge is missing, and it can never go deeper than `L`. So even if the stream has 40,000 letters, one query looks at **at most `L` letters**.

---

**🧩 Approach 1: Reversed Trie + Growing Stream Buffer**

**Steps**

1. **Build the trie.** For each word, walk it from its last character to its first. Create a child node when the edge doesn't exist. Mark the last node `isEnd = true`.
2. **Store the stream.** Append every incoming letter to a buffer (`stream`).
3. **Answer `query(letter)`:**
   1. Append `letter` to `stream`.
   2. **Quick reject:** if the root has no child for `letter`, no word can end here, so return `false` without walking.
   3. Otherwise walk backward through `stream` from the newest letter, following trie edges.
   4. If an edge is missing, return `false`. If we reach a node with `isEnd`, return `true`. If the stream runs out first, return `false`.

**Dry run**

Words: `["cd", "f", "kl"]`

Reversed words in the trie: `"dc"`, `"f"`, `"lk"`

| Query | Stream | Walk (newest to oldest) | Result |
|---|---|---|---|
| `a` | `a` | root has no child `a` (quick reject) | `false` |
| `b` | `ab` | root has no child `b` | `false` |
| `c` | `abc` | root has no child `c` | `false` |
| `d` | `abcd` | `d` ok, not end; `c` ok, **isEnd** | `true` |
| `e` | `abcde` | root has no child `e` | `false` |
| `f` | `abcdef` | `f` ok, **isEnd** | `true` |

**Complexity**

Let `N` = number of words, `L` = longest word length, `Q` = number of queries.

| | Time | Space |
|---|---|---|
| Build | `O(N * L)` | `O(N * L)` (up to 26 pointers per node) |
| Each `query` | `O(L)` | the stream grows by 1 letter per call |
| **Total** | `O(N*L + Q*L)` | `O(N*L + Q)` |

**⚡ Optimization: Circular Buffer (Memory Independent of Stream Length)**

**What is wasteful in Approach 1?**

Time per query is already `O(L)`, because the walk stops after at most `L` steps. The waste is **memory**. The `stream` buffer keeps every letter ever received, but the walk only ever reads the **last `L` letters**. Everything older is dead weight, and the buffer also pays for repeated resizing as it grows.

**Key observation**

No word is longer than `maxLen`, so a match can never reach further back than the last `maxLen` letters. Older letters can be overwritten.

**Idea**

Replace the growing buffer with a **fixed-size circular buffer** of length `maxLen`.

- `head` is the index of the **newest** letter. On each query, move it forward with wraparound: `head = (head + 1) % maxLen`. That slot held the oldest letter, which is no longer needed, so we overwrite it.
- `count` is how many valid letters are stored. It caps at `maxLen`. Without it, early queries would read empty slots that hold garbage.
- To search, start at `head` and walk **backward** with wraparound (`pos--`, and if `pos < 0` then `pos = maxLen - 1`) for at most `count` steps.

**Approach**

1. **Build:** insert the reversed words as before, and track `maxLen = max(word lengths)` at the same time.
2. **Allocate:** create `buffer` of size `maxLen`, with `head = -1` and `count = 0`.
3. **Answer `query(letter)`:**
   1. Advance `head` (with wraparound) and write `letter` at `buffer[head]`.
   2. If `count < maxLen`, do `count++`.
   3. Walk backward from `head` for up to `count` letters.
   4. Missing trie edge: return `false`. Node with `isEnd`: return `true`. Letters exhausted: return `false`.

**Dry run (circular buffer)**

Same words, so `maxLen = 2`. The buffer has 2 slots, `head = -1`, `count = 0`.

| Query | head after | buffer | count | Walk from `head` backward | Result |
|---|---|---|---|---|---|
| `a` | 0 | `[a, _]` | 1 | `a`: no root edge | `false` |
| `b` | 1 | `[a, b]` | 2 | `b`: no root edge | `false` |
| `c` | 0 | `[c, b]` | 2 | `c`: no root edge | `false` |
| `d` | 1 | `[c, d]` | 2 | `d` ok; wrap to slot 0, `c` ok, **isEnd** | `true` |
| `e` | 0 | `[e, d]` | 2 | `e`: no root edge | `false` |
| `f` | 1 | `[e, f]` | 2 | `f` ok, **isEnd** | `true` |

The answers match Approach 1, while the buffer never holds more than 2 letters.

**Why it is correct**

- Any word that could match has length `<= maxLen`, so it fits entirely inside the last `maxLen` letters, and those are exactly what the buffer holds.
- `count` stops us from reading slots that were never written during the first `maxLen - 1` queries.
- Walking backward from `head` with wraparound visits letters from newest to oldest, which is the order the reversed trie expects.

**Complexity**

| | Time | Space |
|---|---|---|
| Build | `O(N * L)` | `O(N * L)` |
| Each `query` | `O(L)` | `O(1)` extra |
| **Total** | `O(N*L + Q*L)` | `O(N*L + L)`, **independent of `Q`** |

Time complexity is unchanged. The gain is that memory no longer grows with the length of the stream, and there is no buffer resizing.

**Optimized Code**

---

**⚠️ Common Mistakes**

- **Inserting words in forward order.** The trie must hold reversed words, because we read the stream newest-to-oldest.
- **Forgetting `count`.** In the first `maxLen - 1` queries the buffer has unwritten slots. Reading them gives wrong answers or out-of-range character indices.
- **Wrong wraparound.** When walking backward, `pos` going below 0 must jump to `maxLen - 1`, not stop.
- **Checking `isEnd` only at the end of the walk.** Check it at **every** node. A short word like `"f"` can match even when longer paths exist.

---

**📊 Summary**

| Version | Query Time | Extra Memory | Notes |
|---|---|---|---|
| Growing stream buffer | `O(L)` | `O(Q)` | Simple and correct, but memory grows with the stream |
| **Circular buffer** | `O(L)` | `O(L)` | Memory stays bounded however long the stream runs |

The **reversed trie** solves the matching. The **circular buffer** bounds the memory.

If you need `O(1)` work per query, an **Aho-Corasick automaton** does it, but it is considerably more complex to implement. The reversed trie is usually the right trade-off for interviews.

---

**👍 If this breakdown helped you, please **upvote**. It keeps the post visible for others and motivates me to write more detailed explanations. Happy coding! 🚀**

_Explanation source: [original post](https://leetcode.com/problems/stream-of-characters/solutions/8598824/)_

```python
class TrieNode:
    def __init__(self):
        self.children = [None] * 26
        self.isEnd = False


class StreamChecker:

    def __init__(self, words: List[str]):
        self.root = TrieNode()
        self.stream = []  # every letter received so far
        for word in words:
            curr = self.root
            # insert the word in REVERSE order
            for i in range(len(word) - 1, -1, -1):
                idx = ord(word[i]) - ord('a')
                if curr.children[idx] is None:
                    curr.children[idx] = TrieNode()
                curr = curr.children[idx]
            curr.isEnd = True

    # Walk the stream backward, following the reversed-word trie
    def search(self) -> bool:
        curr = self.root
        for i in range(len(self.stream) - 1, -1, -1):
            idx = ord(self.stream[i]) - ord('a')
            if curr.children[idx] is None:
                return False        # no word continues this way
            curr = curr.children[idx]
            if curr.isEnd:
                return True         # a word ends at the newest letter
        return False

    def query(self, letter: str) -> bool:
        self.stream.append(letter)
        # quick reject: no word ends with this letter
        if self.root.children[ord(letter) - ord('a')] is not None:
            return self.search()
        return False
```
