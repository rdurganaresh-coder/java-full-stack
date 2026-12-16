[← Back to Trees & Tries](../../README.md)

# 🧩 #2424 — Longest Uploaded Prefix (Python)

## 📖 Problem Statement

You are given a stream of `n` videos, each represented by a **distinct** number from `1` to `n` that you need to "upload" to a server. You need to implement a data structure that calculates the length of the **longest uploaded prefix** at various points in the upload process.

We consider `i` to be an uploaded prefix if all videos in the range `1` to `i` (**inclusive**) have been uploaded to the server. The longest uploaded prefix is the **maximum** value of `i` that satisfies this definition.  
  
Implement the `LUPrefix `class:

  * `LUPrefix(int n)` Initializes the object for a stream of `n` videos.
  * `void upload(int video)` Uploads `video` to the server.
  * `int longest()` Returns the length of the **longest uploaded prefix** defined above.



**Example 1:**
    
    
    **Input**
    ["LUPrefix", "upload", "longest", "upload", "longest", "upload", "longest"]
    [[4], [3], [], [1], [], [2], []]
    **Output**
    [null, null, 0, null, 1, null, 3]
    
    **Explanation**
    LUPrefix server = new LUPrefix(4);   // Initialize a stream of 4 videos.
    server.upload(3);                    // Upload video 3.
    server.longest();                    // Since video 1 has not been uploaded yet, there is no prefix.
                                         // So, we return 0.
    server.upload(1);                    // Upload video 1.
    server.longest();                    // The prefix [1] is the longest uploaded prefix, so we return 1.
    server.upload(2);                    // Upload video 2.
    server.longest();                    // The prefix [1,2,3] is the longest uploaded prefix, so we return 3.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= video <= n`
  * All values of `video` are **distinct**.
  * At most `2 * 10^5` calls **in total** will be made to `upload` and `longest`.
  * At least one call will be made to `longest`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2424_LongestUploadedPrefix_test.py`](../../../../../../test/python/trees/lc_2424_longest_uploaded_prefix/Solution2424_LongestUploadedPrefix_test.py)

### 🐍 Python 1: Python3 | Two Solutions | Union Find + Pointer Solution🔥🔥🔥 — [`Solution2424_LongestUploadedPrefix.py`](./Solution2424_LongestUploadedPrefix.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem with a pointer method and union find method.

Start with union find, we add two additional functions in the main class which are our standard `find()` and `union()` functions. In the `union()` function though, we do additionally add the `self.length` increment part so we get the longest upload prefix.

We initialize three list for the `LUPrefix` class, `self.parents` for union find, `self.activate` is used so we know whether a video has been uploaded, and `self.length` which helps us track the longest uploaded prefix.

The `upload()` function is fairly straight forward. We get a video, activate it in `self.activate`. Increase the length in `self.length`. Then finally, to both the right and left direction, if there's those nodes beside it are also activated, we group them with `union()`.

The `longest()` function is the simplest as we only need to return the what length of the root node of 1 is.

---
If we want to use the pointer method, it is much more simpler.

We initialize `self.activate` and `self.pointer`. When we upload, we activate the `video` node in `self.activate`, then while the right node of `self.pointer` is activated, we increment the pointer forward. Meaning we will continuously to move the pointer right until that node is not activated.

The very logic will also imediately brings us the longest prefix at the moment, which is simply where `self.pointer` is.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(a(n))$$  Union find
$$O(1)$$  Pointer
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$  Both
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/longest-uploaded-prefix/solutions/8305418/)_

```python
class LUPrefix:
    def __init__(self, n: int):
        self.n = n
        self.parents = list(range(n+1))
        self.activate = [0] * (n + 1)
        self.length = [0] * (n+1)

    def upload(self, video: int) -> None:
        self.activate[video] = 1
        self.length[video] += 1
        if self.activate[video - 1]:
            self.union(video, video-1)
        if video+1 <= self.n and self.activate[video + 1]:
            self.union(video, video+1)

    def longest(self) -> int:
        if not self.activate[1]:
            return 0
        return self.length[self.find(1)]

    def find(self, x):
        if x != self.parents[x]:
            self.parents[x] = self.find(self.parents[x])
        return self.parents[x]

    def union(self, x, y):
        x, y = self.find(x), self.find(y)
        if x != y:
            self.parents[x] = y
            self.length[y] += self.length[x]
            return True
        return False
```
