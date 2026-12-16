<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1912 — Design Movie Rental System

### *Heaps & Priority Queues · Array, Hash Table, Design, Heap (Priority Queue), Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1912** | 🔴 Hard | Array, Hash Table, Design, Heap (Priority Queue), Ordered Set | [`Solution1912_DesignMovieRentalSystem_Approach1.java`](./Solution1912_DesignMovieRentalSystem_Approach1.java) · [`Solution1912_DesignMovieRentalSystem_Approach2.java`](./Solution1912_DesignMovieRentalSystem_Approach2.java) · [`Solution1912_DesignMovieRentalSystem_Approach3.java`](./Solution1912_DesignMovieRentalSystem_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-movie-rental-system/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a movie renting company consisting of `n` shops. You want to implement a renting system that supports searching for, booking, and returning movies. The system should also support generating a report of the currently rented movies.

Each movie is given as a 2D integer array `entries` where `entries[i] = [shop_i, movie_i, price_i]` indicates that there is a copy of movie `movie_i` at shop `shop_i` with a rental price of `price_i`. Each shop carries **at most one** copy of a movie `movie_i`.

The system should support the following functions:

  * **Search** : Finds the **cheapest 5 shops** that have an **unrented copy** of a given movie. The shops should be sorted by **price** in ascending order, and in case of a tie, the one with the **smaller**`shop_i` should appear first. If there are less than 5 matching shops, then all of them should be returned. If no shop has an unrented copy, then an empty list should be returned.
  * **Rent** : Rents an **unrented copy** of a given movie from a given shop.
  * **Drop** : Drops off a **previously rented copy** of a given movie at a given shop.
  * **Report** : Returns the **cheapest 5 rented movies** (possibly of the same movie ID) as a 2D list `res` where `res[j] = [shop_j, movie_j]` describes that the `j^th` cheapest rented movie `movie_j` was rented from the shop `shop_j`. The movies in `res` should be sorted by **price** in ascending order, and in case of a tie, the one with the **smaller**`shop_j` should appear first, and if there is still tie, the one with the **smaller**`movie_j` should appear first. If there are fewer than 5 rented movies, then all of them should be returned. If no movies are currently being rented, then an empty list should be returned.



Implement the `MovieRentingSystem` class:

  * `MovieRentingSystem(int n, int[][] entries)` Initializes the `MovieRentingSystem` object with `n` shops and the movies in `entries`.
  * `List<Integer> search(int movie)` Returns a list of shops that have an **unrented copy** of the given `movie` as described above.
  * `void rent(int shop, int movie)` Rents the given `movie` from the given `shop`.
  * `void drop(int shop, int movie)` Drops off a previously rented `movie` at the given `shop`.
  * `List<List<Integer>> report()` Returns a list of cheapest **rented** movies as described above.



**Note:** The test cases will be generated such that `rent` will only be called if the shop has an **unrented** copy of the movie, and `drop` will only be called if the shop had **previously rented** out the movie.

**Example 1:**
    
    
    **Input**
    ["MovieRentingSystem", "search", "rent", "rent", "report", "drop", "search"]
    [[3, [[0, 1, 5], [0, 2, 6], [0, 3, 7], [1, 1, 4], [1, 2, 7], [2, 1, 5]]], [1], [0, 1], [1, 2], [], [1, 2], [2]]
    **Output**
    [null, [1, 0, 2], null, null, [[0, 1], [1, 2]], null, [0, 1]]
    
    **Explanation**
    MovieRentingSystem movieRentingSystem = new MovieRentingSystem(3, [[0, 1, 5], [0, 2, 6], [0, 3, 7], [1, 1, 4], [1, 2, 7], [2, 1, 5]]);
    movieRentingSystem.search(1);  // return [1, 0, 2], Movies of ID 1 are unrented at shops 1, 0, and 2. Shop 1 is cheapest; shop 0 and 2 are the same price, so order by shop number.
    movieRentingSystem.rent(0, 1); // Rent movie 1 from shop 0. Unrented movies at shop 0 are now [2,3].
    movieRentingSystem.rent(1, 2); // Rent movie 2 from shop 1. Unrented movies at shop 1 are now [1].
    movieRentingSystem.report();   // return [[0, 1], [1, 2]]. Movie 1 from shop 0 is cheapest, followed by movie 2 from shop 1.
    movieRentingSystem.drop(1, 2); // Drop off movie 2 at shop 1. Unrented movies at shop 1 are now [1,2].
    movieRentingSystem.search(2);  // return [0, 1]. Movies of ID 2 are unrented at shops 0 and 1. Shop 0 is cheapest, followed by shop 1.
    

**Constraints:**

  * `1 <= n <= 3 * 10^5`
  * `1 <= entries.length <= 10^5`
  * `0 <= shop_i < n`
  * `1 <= movie_i, price_i <= 10^4`
  * Each shop carries **at most one** copy of a movie `movie_i`.
  * At most `10^5` calls **in total** will be made to `search`, `rent`, `drop` and `report`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1912_DesignMovieRentalSystem_Approach1.java`](./Solution1912_DesignMovieRentalSystem_Approach1.java)

```java
import java.util.*;

public class Solution1912_DesignMovieRentalSystem_Approach1 {
    class Pair {
    
        int first, second;
    
        Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    
        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Pair pair = (Pair) o;
            return first == pair.first && second == pair.second;
        }
    
        @Override
        public int hashCode() {
            return (first << 16) ^ second;
        }
    }
    
    class Triple implements Comparable<Triple> {
    
        int price, shop, movie;
    
        Triple(int price, int shop, int movie) {
            this.price = price;
            this.shop = shop;
            this.movie = movie;
        }
    
        @Override
        public int compareTo(Triple o) {
            if (price != o.price) {
                return Integer.compare(price, o.price);
            }
            if (shop != o.shop) {
                return Integer.compare(shop, o.shop);
            }
            return Integer.compare(movie, o.movie);
        }
    }
    
    class MovieRentingSystem {
    
        private Map<Pair, Integer> tPrice = new HashMap<>();
        private Map<Integer, TreeSet<Pair>> tValid = new HashMap<>();
        private TreeSet<Triple> tRent = new TreeSet<>();
    
        public MovieRentingSystem(int n, int[][] entries) {
            for (int[] entry : entries) {
                Pair p = new Pair(entry[0], entry[1]);
                tPrice.put(p, entry[2]);
                tValid
                    .computeIfAbsent(entry[1], k ->
                        new TreeSet<>((a, b) ->
                            a.first != b.first
                                ? Integer.compare(a.first, b.first)
                                : Integer.compare(a.second, b.second)
                        )
                    )
                    .add(new Pair(entry[2], entry[0]));
            }
        }
    
        public List<Integer> search(int movie) {
            if (!tValid.containsKey(movie)) {
                return Collections.emptyList();
            }
            return tValid
                .get(movie)
                .stream()
                .limit(5)
                .map(p -> p.second)
                .collect(Collectors.toList());
        }
    
        public void rent(int shop, int movie) {
            int price = tPrice.get(new Pair(shop, movie));
            tValid.get(movie).remove(new Pair(price, shop));
            tRent.add(new Triple(price, shop, movie));
        }
    
        public void drop(int shop, int movie) {
            int price = tPrice.get(new Pair(shop, movie));
            tValid.get(movie).add(new Pair(price, shop));
            tRent.remove(new Triple(price, shop, movie));
        }
    
        public List<List<Integer>> report() {
            return tRent
                .stream()
                .limit(5)
                .map(t -> Arrays.asList(t.shop, t.movie))
                .collect(Collectors.toList());
        }
    }
}
```

### 💡 Approach 2: Most Efficient | Bineary Search Tree | Java | Python | C++ | JavaScript | Beat 100 — [`Solution1912_DesignMovieRentalSystem_Approach2.java`](./Solution1912_DesignMovieRentalSystem_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- We need to support fast queries for two different lists:

    1. Available copies per movie → For search().

    2. All rented copies → For report().

- Both must be sorted by (price → shop → movie) order.

- Also, we need to quickly move a copy from available → rented (rent), and rented → available (drop).

So, the main idea is:

- Use ordered sets (TreeSet) to always keep elements sorted automatically.

- Use a map (shop,movie) → node for O(1) lookup when moving between sets.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Data structures used:

- availableByMovie → movieId → TreeSet<Node> (all available copies of this movie, sorted by price/shop).

- rentedSet → single TreeSet<Node> containing all rented movies.

- byPair → quick map to find (shop,movie) → Node.

2. search(movie):

- Look up availableByMovie[movie].

- Take up to 5 cheapest shops (thanks to sorted TreeSet).

3. rent(shop, movie):

- Lookup the node.

- Remove it from availableByMovie[movie].

- Add it to rentedSet.

4. drop(shop, movie):

- Remove from rentedSet.

- Add back into availableByMovie[movie].

5. report():

- Take up to 5 from rentedSet (already sorted).
**Complexity**

- Time complexity: O(E log E + Q log E)
where Q = number of operations performed.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(E)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/design-movie-rental-system/solutions/7209446/)_

```java
import java.util.*;

public class Solution1912_DesignMovieRentalSystem_Approach2 {
    class MovieRentingSystem {
        private static class Node {
            final int shop;
            final int movie;
            final int price;
            Node(int shop, int movie, int price) {
                this.shop = shop;
                this.movie = movie;
                this.price = price;
            }
        }
    
        // Order: price ↑, shop ↑, movie ↑  (strict: never returns 0 for distinct nodes)
        private static final Comparator<Node> CMP =
            (a, b) -> {
                int c = Integer.compare(a.price, b.price);
                if (c != 0) return c;
                c = Integer.compare(a.shop, b.shop);
                if (c != 0) return c;
                return Integer.compare(a.movie, b.movie);
            };
    
        // Available copies grouped by movie
        private final Map<Integer, TreeSet<Node>> availableByMovie = new HashMap<>();
        // All currently rented copies
        private final TreeSet<Node> rentedSet = new TreeSet<>(CMP);
        // Quick lookup from (shop, movie) -> Node
        private final Map<Long, Node> byPair = new HashMap<>();
    
        private static long key(int shop, int movie) {
            return (((long) shop) << 32) ^ (movie & 0xffffffffL);
        }
    
        public MovieRentingSystem(int n, int[][] entries) {
            for (int[] e : entries) {
                int shop = e[0], movie = e[1], price = e[2];
                Node node = new Node(shop, movie, price);
                byPair.put(key(shop, movie), node);
                availableByMovie
                    .computeIfAbsent(movie, k -> new TreeSet<>(CMP))
                    .add(node);
            }
        }
    
        // Return up to 5 shops with this movie, cheapest then shop asc.
        public List<Integer> search(int movie) {
            List<Integer> ans = new ArrayList<>(5);
            TreeSet<Node> set = availableByMovie.get(movie);
            if (set == null || set.isEmpty()) return ans;
            Iterator<Node> it = set.iterator();
            for (int i = 0; i < 5 && it.hasNext(); i++) {
                ans.add(it.next().shop);
            }
            return ans;
        }
    
        // Move (shop,movie) from available -> rented
        public void rent(int shop, int movie) {
            long k = key(shop, movie);
            Node node = byPair.get(k);
            if (node == null) return; // defensive
            TreeSet<Node> set = availableByMovie.get(movie);
            if (set != null) set.remove(node);
            rentedSet.add(node);
        }
    
        // Move (shop,movie) from rented -> available
        public void drop(int shop, int movie) {
            long k = key(shop, movie);
            Node node = byPair.get(k);
            if (node == null) return; // defensive
            rentedSet.remove(node);
            availableByMovie
                .computeIfAbsent(movie, x -> new TreeSet<>(CMP))
                .add(node);
        }
    
        // Return up to 5 rented copies [shop, movie], cheapest then shop asc, then movie asc.
        public List<List<Integer>> report() {
            List<List<Integer>> ans = new ArrayList<>(5);
            Iterator<Node> it = rentedSet.iterator();
            for (int i = 0; i < 5 && it.hasNext(); i++) {
                Node n = it.next();
                ans.add(Arrays.asList(n.shop, n.movie));
            }
            return ans;
        }
    }
    
    /**
     * Your MovieRentingSystem object will be instantiated and called as such:
     * MovieRentingSystem obj = new MovieRentingSystem(n, entries);
     * List<Integer> param_1 = obj.search(movie);
     * obj.rent(shop,movie);
     * obj.drop(shop,movie);
     * List<List<Integer>> param_4 = obj.report();
     */
}
```

### 💡 Approach 3: ✅✅Begineer Friendly || Intuitive Solution + Self Explanatory Code || C++ || Java || Python — [`Solution1912_DesignMovieRentalSystem_Approach3.java`](./Solution1912_DesignMovieRentalSystem_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem requires us to design a system that can efficiently handle searching for available movies and reporting on rented movies, with both operations needing results sorted by price and other criteria. This immediately suggests that we need data structures that can maintain sorted collections of items.

My first thought was to separate the "available" movies from the "rented" movies.
1.  For **searching available movies**, we need to quickly find a specific movie ID and then get the cheapest shops. This sounds like a `map` from movie IDs to a sorted list of shops. A `std::set` in C++ is perfect for keeping the shops sorted by `price` and then `shop ID`.
2.  For **reporting rented movies**, we need a single collection of all rented movies, sorted by `price`, then `shop ID`, then `movie ID`. Again, a `std::set` is a great fit, this time storing tuples like `{price, shop, movie}` to achieve the multi-level sorting automatically.
3.  The `rent` and `drop` operations are simply moving an item between these two collections. To do this, we'll need to know the movie's price, so a helper `map` to quickly look up the price of a `(shop, movie)` pair would be very helpful.

This approach breaks the problem down into managing two primary sorted collections and a price lookup table, which seems efficient and straightforward to implement.

---

**Approach**

The solution uses three core C++ Standard Library data structures to manage the state of the movie rental system efficiently:

1.  **`available_movies` (`map<int, set<pair<int, int>>>`)**: This is the primary data structure for handling the `search` operation.
    * The outer `map` allows for quick, $O(\log M)$ lookup of any movie ID (`M` is the number of unique movies).
    * The inner `set<pair<int, int>>` stores pairs of `{price, shop}` for each movie. Crucially, a `std::set` keeps its elements sorted. For pairs, it sorts by the `first` element (price) and then by the `second` element (shop ID) in case of a tie. This matches the exact sorting requirement for the `search` function.

2.  **`rented_movies` (`set<tuple<int, int, int>>`)**: This structure is designed for the `report` operation.
    * It's a single `set` that stores `tuple`s of `{price, shop, movie}` for every movie currently rented out.
    * The `set` automatically sorts these tuples based on the natural order of tuple comparison: first by price, then by shop ID, then by movie ID. This provides the exact order needed for the report.

3.  **`prices` (`map<pair<int, int>, int>`)**: This is a utility map for $O(\log E)$ price lookups (`E` is the total number of entries). When we `rent` or `drop` a movie, we know the `shop` and `movie`, but we also need its `price` to correctly identify it in our other sorted data structures. This map provides that information instantly.

**How the operations work:**
* **Constructor**: It populates `prices` and `available_movies` by iterating through the initial movie entries.
* **`search(movie)`**: It looks up the movie in `available_movies` and simply iterates through the first 5 elements of the already sorted `set` to get the result.
* **`rent(shop, movie)`**: It uses the `prices` map to find the movie's price. Then it removes the movie from `available_movies` and inserts it into `rented_movies`.
* **`drop(shop, movie)`**: The reverse of `rent`. It looks up the price, removes the movie from `rented_movies`, and adds it back to `available_movies`.
* **`report()`**: It iterates through the first 5 elements of the sorted `rented_movies` set to generate the report.

This design ensures that the most complex requirements—sorting for `search` and `report`—are handled automatically by the properties of the chosen data structures, making the implementation clean and efficient.

---

**Complexity**

Let `E` be the number of entries, `M` be the number of unique movies, `S` be the max number of copies for any single movie, and `R` be the number of rented movies.

* **Time complexity:**
    * **Constructor**: $O(E \cdot \log S)$
        * We iterate through `E` entries. Each insertion into `available_movies` takes $O(\log M)$ to find the movie and $O(\log S)$ to insert into the set.
    * **`search(movie)`**: $O(\log M)$
        * Finding the movie in the map takes $O(\log M)$. Iterating the first 5 results is constant time.
    * **`rent(shop, movie)`**: $O(\log E + \log S + \log R)$
        * This involves a lookup in `prices` ($O(\log E)$), an erase from `available_movies`'s set ($O(\log S)$), and an insert into `rented_movies` ($O(\log R)$).
    * **`drop(shop, movie)`**: $O(\log E + \log S + \log R)$
        * Same complexity as `rent`.
    * **`report()`**: $O(1)$
        * We only need to access the first 5 elements of the pre-sorted `rented_movies` set.

* **Space complexity:** $O(E)$
    * All three data structures (`prices`, `available_movies`, and `rented_movies`) store information related to the initial `E` entries. The total space required is proportional to the number of entries.

---

_Explanation source: [original post](https://leetcode.com/problems/design-movie-rental-system/solutions/7209904/)_

```java
public class Solution1912_DesignMovieRentalSystem_Approach3 {
    import java.util.*;
    
    class MovieRentingSystem {
        // Maps movie -> available shops sorted by (price, shop)
        private Map<Integer, TreeSet<int[]>> availableMovies;
        // Sorted set of rented movies (price, shop, movie)
        private TreeSet<int[]> rentedMovies;
        // Maps (shop, movie) -> price
        private Map<String, Integer> prices;
    
        public MovieRentingSystem(int n, List<List<Integer>> entries) {
            availableMovies = new HashMap<>();
            rentedMovies = new TreeSet<>(
                (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) :
                          (a[1] != b[1] ? Integer.compare(a[1], b[1]) :
                                           Integer.compare(a[2], b[2]))
            );
            prices = new HashMap<>();
    
            for (List<Integer> entry : entries) {
                int shop = entry.get(0), movie = entry.get(1), price = entry.get(2);
                String key = shop + "#" + movie;
                prices.put(key, price);
    
                availableMovies.putIfAbsent(movie, new TreeSet<>(
                    (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) :
                              Integer.compare(a[1], b[1])
                ));
                availableMovies.get(movie).add(new int[]{price, shop});
            }
        }
    
        // Find cheapest 5 shops for an unrented movie
        public List<Integer> search(int movie) {
            List<Integer> result = new ArrayList<>();
            if (availableMovies.containsKey(movie)) {
                int count = 0;
                for (int[] p : availableMovies.get(movie)) {
                    if (count == 5) break;
                    result.add(p[1]);
                    count++;
                }
            }
            return result;
        }
    
        // Rent a movie
        public void rent(int shop, int movie) {
            String key = shop + "#" + movie;
            int price = prices.get(key);
            availableMovies.get(movie).remove(new int[]{price, shop});
            rentedMovies.add(new int[]{price, shop, movie});
        }
    
        // Drop off a rented movie
        public void drop(int shop, int movie) {
            String key = shop + "#" + movie;
            int price = prices.get(key);
            rentedMovies.remove(new int[]{price, shop, movie});
            availableMovies.get(movie).add(new int[]{price, shop});
        }
    
        // Report 5 cheapest rented movies
        public List<List<Integer>> report() {
            List<List<Integer>> result = new ArrayList<>();
            int count = 0;
            for (int[] t : rentedMovies) {
                if (count == 5) break;
                result.add(Arrays.asList(t[1], t[2])); // {shop, movie}
                count++;
            }
            return result;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1912_DesignMovieRentalSystem_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1912_design_movie_rental_system/java/Solution1912_DesignMovieRentalSystem_Approach1Test.java)
- [`Solution1912_DesignMovieRentalSystem_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1912_design_movie_rental_system/java/Solution1912_DesignMovieRentalSystem_Approach2Test.java)
- [`Solution1912_DesignMovieRentalSystem_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1912_design_movie_rental_system/java/Solution1912_DesignMovieRentalSystem_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
