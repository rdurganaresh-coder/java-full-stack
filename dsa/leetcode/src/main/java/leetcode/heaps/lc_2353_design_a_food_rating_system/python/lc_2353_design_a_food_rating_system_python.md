[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2353 — Design a Food Rating System (Python)

## 📖 Problem Statement

Design a food rating system that can do the following:

  * **Modify** the rating of a food item listed in the system.
  * Return the highest-rated food item for a type of cuisine in the system.



Implement the `FoodRatings` class:

  * `FoodRatings(String[] foods, String[] cuisines, int[] ratings)` Initializes the system. The food items are described by `foods`, `cuisines` and `ratings`, all of which have a length of `n`. 
    * `foods[i]` is the name of the `i^th` food,
    * `cuisines[i]` is the type of cuisine of the `i^th` food, and
    * `ratings[i]` is the initial rating of the `i^th` food.
  * `void changeRating(String food, int newRating)` Changes the rating of the food item with the name `food`.
  * `String highestRated(String cuisine)` Returns the name of the food item that has the highest rating for the given type of `cuisine`. If there is a tie, return the item with the **lexicographically smaller** name.



Note that a string `x` is lexicographically smaller than string `y` if `x` comes before `y` in dictionary order, that is, either `x` is a prefix of `y`, or if `i` is the first position such that `x[i] != y[i]`, then `x[i]` comes before `y[i]` in alphabetic order.

**Example 1:**
    
    
    **Input**
    ["FoodRatings", "highestRated", "highestRated", "changeRating", "highestRated", "changeRating", "highestRated"]
    [[["kimchi", "miso", "sushi", "moussaka", "ramen", "bulgogi"], ["korean", "japanese", "japanese", "greek", "japanese", "korean"], [9, 12, 8, 15, 14, 7]], ["korean"], ["japanese"], ["sushi", 16], ["japanese"], ["ramen", 16], ["japanese"]]
    **Output**
    [null, "kimchi", "ramen", null, "sushi", null, "ramen"]
    
    **Explanation**
    FoodRatings foodRatings = new FoodRatings(["kimchi", "miso", "sushi", "moussaka", "ramen", "bulgogi"], ["korean", "japanese", "japanese", "greek", "japanese", "korean"], [9, 12, 8, 15, 14, 7]);
    foodRatings.highestRated("korean"); // return "kimchi"
                                        // "kimchi" is the highest rated korean food with a rating of 9.
    foodRatings.highestRated("japanese"); // return "ramen"
                                          // "ramen" is the highest rated japanese food with a rating of 14.
    foodRatings.changeRating("sushi", 16); // "sushi" now has a rating of 16.
    foodRatings.highestRated("japanese"); // return "sushi"
                                          // "sushi" is the highest rated japanese food with a rating of 16.
    foodRatings.changeRating("ramen", 16); // "ramen" now has a rating of 16.
    foodRatings.highestRated("japanese"); // return "ramen"
                                          // Both "sushi" and "ramen" have a rating of 16.
                                          // However, "ramen" is lexicographically smaller than "sushi".
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `n == foods.length == cuisines.length == ratings.length`
  * `1 <= foods[i].length, cuisines[i].length <= 10`
  * `foods[i]`, `cuisines[i]` consist of lowercase English letters.
  * `1 <= ratings[i] <= 10^8`
  * All the strings in `foods` are **distinct**.
  * `food` will be the name of a food item in the system across all calls to `changeRating`.
  * `cuisine` will be a type of cuisine of **at least one** food item in the system across all calls to `highestRated`.
  * At most `2 * 10^4` calls **in total** will be made to `changeRating` and `highestRated`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2353_DesignAFoodRatingSystem_Approach1_test.py`](../../../../../../test/python/heaps/lc_2353_design_a_food_rating_system/Solution2353_DesignAFoodRatingSystem_Approach1_test.py) · [`Solution2353_DesignAFoodRatingSystem_Approach2_test.py`](../../../../../../test/python/heaps/lc_2353_design_a_food_rating_system/Solution2353_DesignAFoodRatingSystem_Approach2_test.py) · [`Solution2353_DesignAFoodRatingSystem_Approach3_test.py`](../../../../../../test/python/heaps/lc_2353_design_a_food_rating_system/Solution2353_DesignAFoodRatingSystem_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2353_DesignAFoodRatingSystem_Approach1.py`](./Solution2353_DesignAFoodRatingSystem_Approach1.py)

```python
class Food:
    def __init__(self, food_rating, food_name):
        # Store the food's rating.
        self.food_rating = food_rating
        # Store the food's name.
        self.food_name = food_name

    def __lt__(self, other):
        # Overload the less-than operator for comparison.
        # If food ratings are the same, sort based on their name (lexicographically smaller name food will be on top).
        if self.food_rating == other.food_rating:
            return self.food_name < other.food_name
        # Sort based on food rating (bigger rating food will be on top).
        return self.food_rating > other.food_rating

class FoodRatings:
    def __init__(self, foods: List[str], cuisines: List[str], ratings: List[int]):
        # Map food with its rating.
        self.food_rating_map = {}
        # Map food with the cuisine it belongs to.
        self.food_cuisine_map = {}
        # Store all food of cuisine in a priority queue (to sort them on ratings/name).
        # Priority queue element -> Food: (food_rating, food_name)
        self.cuisine_food_map = defaultdict(list)

        for i in range(len(foods)):
            # Store 'rating' and 'cuisine' of the current 'food' in 'food_rating_map' and 'food_cuisine_map' maps.
            self.food_rating_map[foods[i]] = ratings[i]
            self.food_cuisine_map[foods[i]] = cuisines[i]
            # Insert the '(rating, name)' element into the current cuisine's priority queue.
            heapq.heappush(self.cuisine_food_map[cuisines[i]], Food(ratings[i], foods[i]))

    def changeRating(self, food: str, newRating: int) -> None:
        # Update food's rating in 'food_rating' map.
        self.food_rating_map[food] = newRating
        # Insert the '(new rating, name)' element in the respective cuisine's priority queue.
        cuisineName = self.food_cuisine_map[food]
        heapq.heappush(self.cuisine_food_map[cuisineName], Food(newRating, food))

    def highestRated(self, cuisine: str) -> str:
        # Get the highest rated 'food' of 'cuisine'.
        highest_rated = self.cuisine_food_map[cuisine][0]

        # If the latest rating of 'food' doesn't match with the 'rating' on which it was sorted in the priority queue,
        # then we discard this element from the priority queue.
        while self.food_rating_map[highest_rated.food_name] != highest_rated.food_rating:
            heapq.heappop(self.cuisine_food_map[cuisine])
            highest_rated = self.cuisine_food_map[cuisine][0]

        # Return the name of the highest-rated 'food' of 'cuisine'.
        return highest_rated.food_name
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2353_DesignAFoodRatingSystem_Approach2.py`](./Solution2353_DesignAFoodRatingSystem_Approach2.py)

```python
from sortedcontainers import SortedSet

class FoodRatings:
    def __init__(self, foods: List[str], cuisines: List[str], ratings: List[int]):
        # Map food with its rating.
        self.food_rating_map = {}
        # Map food with the cuisine it belongs to.
        self.food_cuisine_map = {}

        # Store all food of cuisine in a set (to sort them on ratings/name)
        # Set element -> Tuple: (-1 * food_rating, food_name)
        self.cuisine_food_map = defaultdict(SortedSet)

        for i in range(len(foods)):
            # Store 'rating' and 'cuisine' of the current 'food' in 'food_rating_map' and 'food_cuisine_map' maps.
            self.food_rating_map[foods[i]] = ratings[i]
            self.food_cuisine_map[foods[i]] = cuisines[i]
            # Insert the '(-1 * rating, name)' element in the current cuisine's set.
            self.cuisine_food_map[cuisines[i]].add((-ratings[i], foods[i]))

    def changeRating(self, food: str, newRating: int) -> None:
        # Fetch cuisine name for food.
        cuisine_name = self.food_cuisine_map[food]

        # Find and delete the element from the respective cuisine's set.
        old_element = (-self.food_rating_map[food], food)
        self.cuisine_food_map[cuisine_name].remove(old_element)

        # Update food's rating in 'food_rating' map.
        self.food_rating_map[food] = newRating
        # Insert the '(-1 * new rating, name)' element in the respective cuisine's set.
        self.cuisine_food_map[cuisine_name].add((-newRating, food))

    def highestRated(self, cuisine: str) -> str:
        highest_rated = self.cuisine_food_map[cuisine][0]
        # Return name of the highest-rated 'food' of 'cuisine'.
        return highest_rated[1]
```

### 🐍 Python 3: 🔥 Beats 100% in C | ✅ Very Easy | ⚡ Efficient | 🧑‍🎓 Beginner-Friendly | 📝 Simple Explanation — [`Solution2353_DesignAFoodRatingSystem_Approach3.py`](./Solution2353_DesignAFoodRatingSystem_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to support two main operations efficiently:

1. **Change the rating** of a given food.
2. **Query the highest-rated food** of a given cuisine.

To do this, we need to store:

* Food details (cuisine and rating) for easy updates.
* A way to get the highest-rated food per cuisine, which can be efficiently managed with heaps.

**Approach**

* Use a dictionary `food_info` to map each food to its `(cuisine, rating)` for constant-time updates and lookups.
* Use a dictionary `cuisine_heaps`, where each cuisine has a **max-heap** (simulated via `heapq` with negated ratings) containing `(rating, food)` tuples.
* On `changeRating`, update `food_info` and **add the new rating to the heap**. We do not remove the old one immediately (lazy deletion).
* On `highestRated`, **peek the heap's top**. If it's outdated (rating doesn’t match `food_info`), pop and check again — this keeps the heap clean over time.

**Complexity**

* **Time complexity**:

  * `__init__`: O(n log n), where n is the number of foods (each insert in heap is log n).
  * `changeRating`: O(log n) per rating change (heap push).
  * `highestRated`: Amortized O(log n) per call due to lazy deletion.

* **Space complexity**: O(n), storing food info and heaps.

_Explanation source: [original post](https://leetcode.com/problems/design-a-food-rating-system/solutions/7197758/)_

```python
import heapq

class FoodRatings:

    def __init__(self, foods, cuisines, ratings):
        self.food_info = {}  
        self.cuisine_heaps = {}  

        for food, cuisine, rating in zip(foods, cuisines, ratings):
            self.food_info[food] = (cuisine, rating)
            if cuisine not in self.cuisine_heaps:
                self.cuisine_heaps[cuisine] = []
            heapq.heappush(self.cuisine_heaps[cuisine], (-rating, food))

    def changeRating(self, food, newRating):
        cuisine, _ = self.food_info[food]
        self.food_info[food] = (cuisine, newRating)
        heapq.heappush(self.cuisine_heaps[cuisine], (-newRating, food))

    def highestRated(self, cuisine):
        heap = self.cuisine_heaps[cuisine]
        while heap:
            rating_neg, food = heap[0]
            if self.food_info[food][1] == -rating_neg:
                return food
            heapq.heappop(heap)  
        return ""
```
