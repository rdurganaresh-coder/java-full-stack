[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #3435 — Frequencies of Shortest Supersequences (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3435_FrequenciesOfShortestSupersequences_Approach1_test.py`](../../../../../../test/python/graphs/lc_3435_frequencies_of_shortest_supersequences/Solution3435_FrequenciesOfShortestSupersequences_Approach1_test.py) · [`Solution3435_FrequenciesOfShortestSupersequences_Approach2_test.py`](../../../../../../test/python/graphs/lc_3435_frequencies_of_shortest_supersequences/Solution3435_FrequenciesOfShortestSupersequences_Approach2_test.py) · [`Solution3435_FrequenciesOfShortestSupersequences_Approach3_test.py`](../../../../../../test/python/graphs/lc_3435_frequencies_of_shortest_supersequences/Solution3435_FrequenciesOfShortestSupersequences_Approach3_test.py)

### 🐍 Python 1: [Python] Brute Force — [`Solution3435_FrequenciesOfShortestSupersequences_Approach1.py`](./Solution3435_FrequenciesOfShortestSupersequences_Approach1.py)

#### 📝 Explanation

Each bigram `uv` creates an edge `u -> v` on a graph.  Let's consider this graph.

Each letter of interest is used once or twice.  If it is used twice, we can put it on the borders, like "a...a", and it will make every bigram, so we don't need to care about it anymore.

Let's try all possible sets of letters that are used twice.  Call such a set `doubles`.  If the remaining graph with these nodes subtracted is cycle free, then the task is possible.  We can check for a cycle with a dfs.

_Explanation source: [original post](https://leetcode.com/problems/frequencies-of-shortest-supersequences/solutions/6331981/)_

```python
class Solution3435_FrequenciesOfShortestSupersequences_Approach1:
    def supersequences(self, bigrams: List[str]) -> List[List[int]]:
        edges = [[ord(u) - ord('a'), ord(v) - ord('a')] for u, v in bigrams]
        nodes = {x for uv in edges for x in uv}

        for length in range(len(nodes) + 1):
            good_doubles = []
            for doubles in combinations(nodes, length):
                adj = [[] for _ in range(26)]
                for u, v in edges:
                    if u not in doubles and v not in doubles:
                        adj[u].append(v)
                if not has_cycle(adj):
                    good_doubles.append(doubles)

            if good_doubles:
                break

        ans = []
        for doubles in good_doubles:
            row = [0] * 26
            for x in nodes: row[x] = 1
            for y in doubles: row[y] = 2
            ans.append(row)
        return ans


NEW, VISITING, DONE = range(3)
def has_cycle(adj):
    color = defaultdict(int)
    def dfs(node):
        if color[node] != NEW:
            return color[node] == VISITING
        color[node] = VISITING
        if any(dfs(nei) for nei in adj[node]):
            return True
        color[node] = DONE
        return False

    return any(dfs(u) for u in range(len(adj)))
```

### 🐍 Python 2: No Edge Cases - Just Cycle Detection - Python3 — [`Solution3435_FrequenciesOfShortestSupersequences_Approach2.py`](./Solution3435_FrequenciesOfShortestSupersequences_Approach2.py)

#### 📝 Explanation

**Intuition**

First I noticed that just since each word is just 2 letters, each word basically says put an instance of letter A before an instance of letter B in your answer. For example, words = ["ab", "ad"] means abd and adb are both answers. So we can think of it like a graph problem, where each word is a directed edge.

After working through several simple examples on MS Paint of when you need 2 or more of a letter, I noticed a pattern. If you have a cycle, say words = ["ab", "bc", "ca"] which forms a->b->c->a, you need to have 2 of at least one letter in the cycle. For example "abca" works here. However I also noticed that you have have nested cycles. For example, words = ["ab", "bc", "ca", "cb] which forms a->b<->c->a. Since we have 2 cycles nested, does this mean we need to duplicate 2 different letters, like "abcba"? Interestingly, no we don't. Since letters "b" and "c" occur in both cycles, we only need to duplicate one of them. "cabc" is an answer, we only had to duplicate "c".

Following from this pattern, I realize that we can choose the minimal number of letters to duplicate such that at least one of these letters occurs in every cycle in the graph. If there is any cycle for which no letter is duplicated, it is an unhandled cycle and is invalid.

**Approach**

First generate the adjacency list. At most 16 letters, so just use bitmask to iterate over all subsets of the letters. For each subset, we choose NOT to duplicate the letters in this subset, and then see if any cycle is formed with just the letters we chose not to duplicate. If there is one, this is an invalid config. If there isn't, then it's valid and a candidate for the SCS.

After finding the minimum length, iterate over all subsets again and find the letter frequencies of each valid subset with length = SCS length.

**Complexity**

- Time complexity: O(V^2 * 2^V) or 2^24
Max 2^16 subsets of letters. For each, perform an O(V) preprocessing followed by O(E + V) cycle detection. E is much larger than V so let's just say O(E) which is 2^8. 2^8 * 2^16 = 2^24, which fits within constraints. Performance is better in practice.

- Space complexity: O(V^2 + 2^V) or 2^16 approx
2^16 for validSet. O(E + V) for the adjacency list. E <= V^2.

_Explanation source: [original post](https://leetcode.com/problems/frequencies-of-shortest-supersequences/solutions/7090505/)_

```python
class Solution3435_FrequenciesOfShortestSupersequences_Approach2:
    def supersequences(self, words: List[str]) -> List[List[int]]:
        # Each cycle needs at least one duplicate letter
        # Iterate over 2^16 possible choices to NOT double
        # Check if any of the choices are part of a cycle together
        # If they are, this is invalid
        adjList = {}
        for word in words:
            adjList[word[0]] = adjList.get(word[0], [])
            adjList[word[1]] = adjList.get(word[1], [])
            adjList[word[0]].append(word[1])
        letters = list(adjList.keys())

        def findCycle(node, valids, visited, recurSet):
            recurSet.add(node)
            visited.add(node)

            for neighbor in adjList[node]:
                if neighbor in recurSet: return True
                if neighbor in visited or neighbor not in valids: continue
                if findCycle(neighbor, valids, visited, recurSet): return True

            recurSet.remove(node)

        N = len(letters)
        minLength = N << 1
        validSet = set()
        for i in range(1 << N):
            noDouble = []
            length = 0
            for shift in range(N):
                length += 2
                if not i & (1 << shift):
                    noDouble.append(letters[shift])
                    length -= 1

            visited = set()
            valid = True
            for node in noDouble:
                if node in visited: continue
                if findCycle(node, noDouble, visited, set()):
                    valid = False
                    break

            if valid:
                minLength = min(minLength, length)
                if minLength == length: validSet.add(tuple(noDouble))

        ans = []
        for i in range(1 << N):
            noDouble = []
            length = 0
            for shift in range(N):
                length += 2
                if not i & (1 << shift):
                    noDouble.append(letters[shift])
                    length -= 1

            if length == minLength and tuple(noDouble) in validSet:
                curr = [0] * 26
                for char in letters:
                    curr[ord(char) - ord('a')] = 2
                    if char in noDouble:
                        curr[ord(char) - ord('a')] -= 1
                ans.append(curr)

        return ans
```

### 🐍 Python 3:  Supersequence of Words 100% — [`Solution3435_FrequenciesOfShortestSupersequences_Approach3.py`](./Solution3435_FrequenciesOfShortestSupersequences_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to determine the minimal frequency of characters needed to form supersequences of a set of given words. A supersequence of a set of strings is a string that contains all of the input strings as subsequences. This requires analyzing the relationship between characters across different words and ensuring that we can form a supersequence that satisfies the constraints.

To do so, we need to explore how the characters in the words are connected, which can be represented as a graph. After constructing the graph, we will determine the minimal necessary frequencies of each character in the supersequence. This involves handling dependencies between characters and efficiently determining the best possible result.

**Approach**

<!-- Describe your approach to solving the problem. -->
1) Graph Construction:
Create a directed graph where each node represents a unique character, and the edges represent the dependency between characters from the words. For example, if a word "pr" is in the input, this means the character 'p' must come before 'r' in any valid supersequence.

2) Strongly Connected Components (SCCs):
Using Depth First Search (DFS), identify the strongly connected components (SCCs) in the graph. This allows us to group characters that are mutually dependent on each other.

3) Topological Sorting:
Once SCCs are identified, a topological sort is performed on the SCCs, ensuring that characters in each SCC appear in the correct order within the supersequence.

4) Frequency Calculation:
For each SCC, determine the minimal frequency of characters necessary to form a supersequence that can accommodate all the words. This involves checking which characters are needed and how often they must appear.

5) Final Result:
After determining the frequencies, the result will be the smallest set of frequencies that can form a valid supersequence for all words. The output should be a list of lists where each list corresponds to the frequency of each character in the alphabet.
**Complexity**

- Сomplexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Time complexity:
The time complexity of this approach is
𝑂(𝑛⋅𝑚)
O(n⋅m), where
𝑛
n is the number of words and
𝑚
m is the maximum length of a word. This is due to the operations for constructing the graph, performing DFS, and solving the SCCs, which are all linear in relation to the number of characters and words.

Space complexity:
The space complexity is 𝑛(𝑘)
O(k), where
𝑘
k is the number of unique characters across all words. This is the space needed to store the graph, the SCCs, and the frequency calculations.

_Explanation source: [original post](https://leetcode.com/problems/frequencies-of-shortest-supersequences/solutions/6330078/)_

```python
class lazy_segtree():
    def update(self,k):self.d[k]=self.op(self.d[2*k],self.d[2*k+1])

    def all_apply(self,k,f):
        self.d[k]=self.mapping(f,self.d[k])
        if (k<self.size):self.lz[k]=self.composition(f,self.lz[k])

    def push(self,k):
        self.all_apply(2*k,self.lz[k])
        self.all_apply(2*k+1,self.lz[k])
        self.lz[k]=self.identity

    def __init__(self,V,OP,E,MAPPING,COMPOSITION,ID):
        self.n=len(V)
        self.log=(self.n-1).bit_length()
        self.size=1<<self.log
        self.d=[E for i in range(2*self.size)]
        self.lz=[ID for i in range(self.size)]
        self.e=E
        self.op=OP
        self.mapping=MAPPING
        self.composition=COMPOSITION
        self.identity=ID
        for i in range(self.n):self.d[self.size+i]=V[i]
        for i in range(self.size-1,0,-1):self.update(i)

    def set(self,p,x):
        p+=self.size
        for i in range(self.log,0,-1):self.push(p>>i)
        self.d[p]=x
        for i in range(1,self.log+1):self.update(p>>i)

    def get(self,p):
        p+=self.size
        for i in range(self.log,0,-1):self.push(p>>i)
        return self.d[p]

    def prod(self,l,r):
        if l==r:return self.e
        l+=self.size
        r+=self.size
        for i in range(self.log,0,-1):
            if (((l>>i)<<i)!=l):self.push(l>>i)
            if (((r>>i)<<i)!=r):self.push(r>>i)
        sml,smr=self.e,self.e
        while(l<r):
            if l&1:
                sml=self.op(sml,self.d[l])
                l+=1
            if r&1:
                r-=1
                smr=self.op(self.d[r],smr)
            l>>=1
            r>>=1
        return self.op(sml,smr)

    def all_prod(self):return self.d[1]

    def apply_point(self,p,f):
        assert 0<=p and p<self.n
        p+=self.size
        for i in range(self.log,0,-1):self.push(p>>i)
        self.d[p]=self.mapping(f,self.d[p])
        for i in range(1,self.log+1):self.update(p>>i)

    def apply(self,l,r,f):
        if l==r:return
        l+=self.size
        r+=self.size
        for i in range(self.log,0,-1):
            if (((l>>i)<<i)!=l):self.push(l>>i)
            if (((r>>i)<<i)!=r):self.push((r-1)>>i)
        l2,r2=l,r
        while(l<r):
            if (l&1):
                self.all_apply(l,f)
                l+=1
            if (r&1):
                r-=1
                self.all_apply(r,f)
            l>>=1
            r>>=1
        l,r=l2,r2
        for i in range(1,self.log+1):
            if (((l>>i)<<i)!=l):self.update(l>>i)
            if (((r>>i)<<i)!=r):self.update((r-1)>>i)

    def max_right(self,l,g):
        if l==self.n:return self.n
        l+=self.size
        for i in range(self.log,0,-1):self.push(l>>i)
        sm=self.e
        while(1):
            while(l%2==0):l>>=1
            if not(g(self.op(sm,self.d[l]))):
                while(l<self.size):
                    self.push(l)
                    l=(2*l)
                    if (g(self.op(sm,self.d[l]))):
                        sm=self.op(sm,self.d[l])
                        l+=1
                return l-self.size
            sm=self.op(sm,self.d[l])
            l+=1
            if (l&-l)==l:break
        return self.n

    def min_left(self,r,g):
        if r==0:return 0
        r+=self.size
        for i in range(self.log,0,-1):self.push((r-1)>>i)
        sm=self.e
        while(1):
            r-=1
            while(r>1 and (r%2)):r>>=1
            if not(g(self.op(self.d[r],sm))):
                while(r<self.size):
                    self.push(r)
                    r=(2*r+1)
                    if g(self.op(self.d[r],sm)):
                        sm=self.op(self.d[r],sm)
                        r-=1
                return r+1-self.size
            sm=self.op(self.d[r],sm)
            if (r&-r)==r:break
        return 0

def is_prime(n):
    if n <= 1:
        return False
    if n == 2 or n == 7 or n == 61:
        return True
    if n % 2 == 0:
        return False
    d = n - 1
    while d % 2 == 0:
        d //= 2
    bases = [2, 7, 61]
    for a in bases:
        t = d
        y = pow_mod(a, t, n)
        while t != n - 1 and y != 1 and y != n - 1:
            y = y * y % n
            t <<= 1
        if y != n - 1 and t % 2 == 0:
            return False
    return True

def primitive_root(m):
    if m == 2:
        return 1
    if m in (167772161, 469762049, 754974721, 998244353):
        return 3
    divs = [2]
    x = (m - 1) // 2
    while x % 2 == 0:
        x //= 2
    i = 3
    while i * i <= x:
        if x % i == 0:
            divs.append(i)
            while x % i == 0:
                x //= i
        i += 2
    if x > 1:
        divs.append(x)

    g = 2
    while True:
        ok = True
        for d in divs:
            if pow_mod(g, (m - 1) // d, m) == 1:
                ok = False
                break
        if ok:
            return g
        g += 1

def zs(s):
    n = len(s)
    ret = [0] * n
    l = 1
    ll = 0
    r = 0
    while l < len(s):
        if l < r:
            ret[l] = min(ret[l-ll],r-l)

        i = ret[l]
        while l+i < len(s) and s[i] == s[l+i]:
            ret[l] +=1

            i +=1
        if ret[l] >0:
            if l+i-1 > r:
                ll = l
                r = max(r,l+i-1)        
        l+=1
    return ret

class Solution3435_FrequenciesOfShortestSupersequences_Approach3:
    def supersequences(self, words: List[str]) -> List[List[int]]:
        lset = set()
        for w in words:
            if len(w) >= 1:
                lset.add(w[0])
            if len(w) >= 2:
                lset.add(w[1])
        letters = sorted(lset)
        k = len(letters)
        ind1 = {letter: i for i, letter in enumerate(letters)}
        adj = [[] for i in range(k)]
        ls1 = [False] * k
        for w in words:
            if len(w) < 2:
                continue
            a = ind1[w[0]]
            b = ind1[w[1]]
            if a == b:
                ls1[a] = True
            else:
                adj[a].append(b)
        disc = [-1] * k
        low = [0] * k
        sid = [-1] * k
        stks = [False] * k
        st = []
        dfst = 0
        scnt = 0

        def solve(u):
            nonlocal dfst, scnt
            disc[u] = low[u] = dfst
            dfst += 1
            st.append(u)
            stks[u] = True
            for v in adj[u]:
                if disc[v] == -1:
                    solve(v)
                    low[u] = min(low[u], low[v])
                elif stks[v]:
                    low[u] = min(low[u], disc[v])
            if low[u] == disc[u]:
                while True:
                    topv = st.pop()
                    stks[topv] = False
                    sid[topv] = scnt
                    if topv == u:
                        break
                scnt += 1

        for i in range(k):
            if disc[i] == -1:
                solve(i)

        mem1 = [[] for i in range(scnt)]
        for i in range(k):
            mem1[sid[i]].append(i)

        freq1 = [[] for i in range(scnt)]

        def solve2(cmpx, rept):
            act = set(x for x in cmpx if not rept[x])
            if not act:
                return True
            adjs = defaultdict(list)
            for x in cmpx:
                if not rept[x]:
                    for v in adj[x]:
                        if v in act:
                            adjs[x].append(v)
            vis = {x: 0 for x in act}

            def dfs(u):
                vis[u] = 1
                for v in adjs[u]:
                    if vis[v] == 0:
                        if dfs(v):
                            return True
                    elif vis[v] == 1:
                        return True
                vis[u] = 2
                return False

            for x in act:
                if vis[x] == 0:
                    if dfs(x):
                        return False
            return True

        for s in range(scnt):
            cmpx = mem1[s]
            sz = len(cmpx)
            if sz == 1:
                x = cmpx[0]
                if ls1[x]:
                    freq1[s].append([2])
                else:
                    freq1[s].append([1])
                continue
            fnx = [x for x in cmpx if ls1[x]]
            lcn = {x: i for i, x in enumerate(cmpx)}
            mskf = 0
            for x in fnx:
                mskf |= (1 << lcn[x])
            bcar = float('inf')
            gsubs = []
            for mask in range(1 << sz):
                if (mask & mskf) != mskf:
                    continue
                c = bin(mask).count('1')
                if c > bcar:
                    continue
                rept = [False] * k
                for i in range(sz):
                    if (mask & (1 << i)):
                        ltx = cmpx[i]
                        rept[ltx] = True
                if solve2(cmpx, rept):
                    if c < bcar:
                        bcar = c
                        gsubs = [rept.copy()]
                    elif c == bcar:
                        gsubs.append(rept.copy())
            for zx in gsubs:
                freqp = [1] * sz
                for i in range(sz):
                    if zx[cmpx[i]]:
                        freqp[i] = 2
                freq1[s].append(freqp)

        pres = []
        sfreqs = [0] * k

        def dfs2(s, curr):
            if s == scnt:
                pres.append(curr.copy())
                return
            for freqv in freq1[s]:
                ncurr = curr.copy()
                for i, ltx in enumerate(mem1[s]):
                    ncurr[ltx] = freqv[i]
                dfs2(s + 1, ncurr)

        dfs2(0, sfreqs)

        msums = float('inf')
        for fv in pres:
            s = sum(fv)
            if s < msums:
                msums = s
        minfreq = [fv for fv in pres if sum(fv) == msums]

        fst = set()
        for fv in minfreq:
            fre26 = [0] * 26
            for i, freq in enumerate(fv):
                letter = letters[i]
                fre26[ord(letter) - ord('a')] = freq
            fst.add(tuple(fre26))

        return [list(t) for t in fst]
```
