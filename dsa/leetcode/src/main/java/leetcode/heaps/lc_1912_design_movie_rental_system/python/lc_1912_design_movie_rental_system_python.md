[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1912 — Design Movie Rental System (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1912_DesignMovieRentalSystem_Approach1_test.py`](../../../../../../test/python/heaps/lc_1912_design_movie_rental_system/Solution1912_DesignMovieRentalSystem_Approach1_test.py) · [`Solution1912_DesignMovieRentalSystem_Approach2_test.py`](../../../../../../test/python/heaps/lc_1912_design_movie_rental_system/Solution1912_DesignMovieRentalSystem_Approach2_test.py) · [`Solution1912_DesignMovieRentalSystem_Approach3_test.py`](../../../../../../test/python/heaps/lc_1912_design_movie_rental_system/Solution1912_DesignMovieRentalSystem_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1912_DesignMovieRentalSystem_Approach1.py`](./Solution1912_DesignMovieRentalSystem_Approach1.py)

```python
class MovieRentingSystem:

    def __init__(self, n: int, entries: List[List[int]]):
        self.t_price = dict()
        self.t_valid = defaultdict(sortedcontainers.SortedList)
        self.t_rent = sortedcontainers.SortedList()

        for shop, movie, price in entries:
            self.t_price[(shop, movie)] = price
            self.t_valid[movie].add((price, shop))

    def search(self, movie: int) -> List[int]:
        t_valid_ = self.t_valid

        if movie not in t_valid_:
            return []

        return [shop for (price, shop) in t_valid_[movie][:5]]

    def rent(self, shop: int, movie: int) -> None:
        price = self.t_price[(shop, movie)]
        self.t_valid[movie].discard((price, shop))
        self.t_rent.add((price, shop, movie))

    def drop(self, shop: int, movie: int) -> None:
        price = self.t_price[(shop, movie)]
        self.t_valid[movie].add((price, shop))
        self.t_rent.discard((price, shop, movie))

    def report(self) -> List[List[int]]:
        return [(shop, movie) for price, shop, movie in self.t_rent[:5]]
```

### 🐍 Python 2: Most Efficient | Bineary Search Tree | Java | Python | C++ | JavaScript | Beat 100 — [`Solution1912_DesignMovieRentalSystem_Approach2.py`](./Solution1912_DesignMovieRentalSystem_Approach2.py)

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

```python
class MovieRentingSystem:

    def __init__(self, n: int, entries: List[List[int]]):
        self.available = {}  # (shop, movie) -> price
        self.movie_shops = {}  # movie -> list of (price, shop)
        self.rented = set()  # (shop, movie) that are currently rented

        for shop, movie, price in entries:
            self.available[(shop, movie)] = price
            if movie not in self.movie_shops:
                self.movie_shops[movie] = []
            self.movie_shops[movie].append((price, shop))

        # Sort shops by price for each movie initially
        for movie in self.movie_shops:
            self.movie_shops[movie].sort()

    def search(self, movie: int) -> List[int]:
        result = []
        for price, shop in self.movie_shops.get(movie, []):
            if (shop, movie) not in self.rented:
                result.append(shop)
            if len(result) == 5:
                break
        return result

    def rent(self, shop: int, movie: int) -> None:
        self.rented.add((shop, movie))

    def drop(self, shop: int, movie: int) -> None:
        self.rented.discard((shop, movie))

    def report(self) -> List[List[int]]:
        rented_list = []
        for shop, movie in self.rented:
            price = self.available[(shop, movie)]
            rented_list.append((price, shop, movie))

        rented_list.sort()
        return [[shop, movie] for price, shop, movie in rented_list[:5]]
```

### 🐍 Python 3: Make use of it //  Rise above Hate — [`Solution1912_DesignMovieRentalSystem_Approach3.py`](./Solution1912_DesignMovieRentalSystem_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/design-movie-rental-system/solutions/7209465/)_

```python
from sortedcontainers import SortedList

class MovieRentingSystem:
    def __init__(self, n: int, entries: list[list[int]]):
        self.available = {}
        self.rented = SortedList()
        self.shop_movie_price = {(shop, movie): price for shop, movie, price in entries}

        for shop, movie, price in entries:
            if movie not in self.available:
                self.available[movie] = SortedList()
            self.available[movie].add((price, shop))

    def search(self, movie: int) -> list[int]:
        return [shop for _, shop in self.available.get(movie, [])[:5]]

    def rent(self, shop: int, movie: int) -> None:
        price = self.shop_movie_price[(shop, movie)]
        self.available[movie].remove((price, shop))
        self.rented.add((price, shop, movie))

    def drop(self, shop: int, movie: int) -> None:
        price = self.shop_movie_price[(shop, movie)]
        self.rented.remove((price, shop, movie))
        self.available[movie].add((price, shop))

    def report(self) -> list[list[int]]:
        return [[shop, movie] for _, shop, movie in self.rented[:5]]
```
