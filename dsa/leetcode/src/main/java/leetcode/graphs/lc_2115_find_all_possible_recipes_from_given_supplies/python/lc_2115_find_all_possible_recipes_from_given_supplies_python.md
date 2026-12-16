[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2115 — Find All Possible Recipes from Given Supplies (Python)

## 📖 Problem Statement

You have information about `n` different recipes. You are given a string array `recipes` and a 2D string array `ingredients`. The `i^th` recipe has the name `recipes[i]`, and you can **create** it if you have **all** the needed ingredients from `ingredients[i]`. A recipe can also be an ingredient for **other** recipes, i.e., `ingredients[i]` may contain a string that is in `recipes`.

You are also given a string array `supplies` containing all the ingredients that you initially have, and you have an infinite supply of all of them.

Return _a list of all the recipes that you can create._ You may return the answer in **any order**.

Note that two recipes may contain each other in their ingredients.

**Example 1:**
    
    
    **Input:** recipes = ["bread"], ingredients = [["yeast","flour"]], supplies = ["yeast","flour","corn"]
    **Output:** ["bread"]
    **Explanation:**
    We can create "bread" since we have the ingredients "yeast" and "flour".
    

**Example 2:**
    
    
    **Input:** recipes = ["bread","sandwich"], ingredients = [["yeast","flour"],["bread","meat"]], supplies = ["yeast","flour","meat"]
    **Output:** ["bread","sandwich"]
    **Explanation:**
    We can create "bread" since we have the ingredients "yeast" and "flour".
    We can create "sandwich" since we have the ingredient "meat" and can create the ingredient "bread".
    

**Example 3:**
    
    
    **Input:** recipes = ["bread","sandwich","burger"], ingredients = [["yeast","flour"],["bread","meat"],["sandwich","meat","bread"]], supplies = ["yeast","flour","meat"]
    **Output:** ["bread","sandwich","burger"]
    **Explanation:**
    We can create "bread" since we have the ingredients "yeast" and "flour".
    We can create "sandwich" since we have the ingredient "meat" and can create the ingredient "bread".
    We can create "burger" since we have the ingredient "meat" and can create the ingredients "bread" and "sandwich".
    

**Constraints:**

  * `n == recipes.length == ingredients.length`
  * `1 <= n <= 100`
  * `1 <= ingredients[i].length, supplies.length <= 100`
  * `1 <= recipes[i].length, ingredients[i][j].length, supplies[k].length <= 10`
  * `recipes[i], ingredients[i][j]`, and `supplies[k]` consist only of lowercase English letters.
  * All the values of `recipes` and `supplies` combined are unique.
  * Each `ingredients[i]` does not contain any duplicate values.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1_test.py`](../../../../../../test/python/graphs/lc_2115_find_all_possible_recipes_from_given_supplies/Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1_test.py) · [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2_test.py`](../../../../../../test/python/graphs/lc_2115_find_all_possible_recipes_from_given_supplies/Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2_test.py) · [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3_test.py`](../../../../../../test/python/graphs/lc_2115_find_all_possible_recipes_from_given_supplies/Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1.py`](./Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1.py)

```python
class Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach1:
    def findAllRecipes(
        self,
        recipes: list[str],
        ingredients: list[list[str]],
        supplies: list[str],
    ) -> list[str]:
        # Track available ingredients and recipes
        available = set(supplies)

        # Queue to process recipe indices
        recipe_queue = deque(range(len(recipes)))
        created_recipes = []
        last_size = -1  # Tracks last known available count

        # Continue while we keep finding new recipes
        while len(available) > last_size:
            last_size = len(available)
            queue_size = len(recipe_queue)

            # Process all recipes in current queue
            while queue_size > 0:
                queue_size -= 1
                recipe_idx = recipe_queue.popleft()
                if all(
                    ingredient in available
                    for ingredient in ingredients[recipe_idx]
                ):
                    # Recipe can be created - add to available items
                    available.add(recipes[recipe_idx])
                    created_recipes.append(recipes[recipe_idx])
                else:
                    recipe_queue.append(recipe_idx)

        return created_recipes
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2.py`](./Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2.py)

```python
class Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach2:
    def findAllRecipes(
        self,
        recipes: list[str],
        ingredients: list[list[str]],
        supplies: list[str],
    ) -> list[str]:
        # Initialize tracking dictionaries using comprehensions
        can_make = dict.fromkeys(supplies, True)
        recipe_to_idx = {recipe: idx for idx, recipe in enumerate(recipes)}

        def _check_recipe(recipe: str, visited: set) -> bool:
            # Already processed and can be made
            if can_make.get(recipe, False):
                return True

            # Not a valid recipe or cycle detected
            if recipe not in recipe_to_idx or recipe in visited:
                return False

            visited.add(recipe)

            # Check if all ingredients can be made
            can_make[recipe] = all(
                _check_recipe(ingredient, visited)
                for ingredient in ingredients[recipe_to_idx[recipe]]
            )

            return can_make[recipe]

        # Process each recipe and collect those that can be made
        return [recipe for recipe in recipes if _check_recipe(recipe, set())]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3.py`](./Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3.py)

```python
class Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3:
    def findAllRecipes(
        self,
        recipes: list[str],
        ingredients: list[list[str]],
        supplies: list[str],
    ) -> list[str]:
        # Store available supplies
        available_supplies = set(supplies)
        # Map recipe to its index
        recipe_to_index = {recipe: idx for idx, recipe in enumerate(recipes)}
        # Map ingredient to recipes that need it
        dependency_graph = defaultdict(list)
        # Count of non-supply ingredients needed for each recipe
        in_degree = [0] * len(recipes)

        # Build dependency graph
        for recipe_idx, ingredient_list in enumerate(ingredients):
            for ingredient in ingredient_list:
                if ingredient not in available_supplies:
                    dependency_graph[ingredient].append(recipes[recipe_idx])
                    in_degree[recipe_idx] += 1

        # Start with recipes that only need supplies
        queue = deque(idx for idx, count in enumerate(in_degree) if count == 0)
        created_recipes = []

        # Process recipes in topological order
        while queue:
            recipe_idx = queue.popleft()
            recipe = recipes[recipe_idx]
            created_recipes.append(recipe)

            # Skip if no recipes depend on this one
            for dependent_recipe in dependency_graph[recipe]:
                in_degree[recipe_to_index[dependent_recipe]] -= 1
                if in_degree[recipe_to_index[dependent_recipe]] == 0:
                    queue.append(recipe_to_index[dependent_recipe])

        return created_recipes
```
