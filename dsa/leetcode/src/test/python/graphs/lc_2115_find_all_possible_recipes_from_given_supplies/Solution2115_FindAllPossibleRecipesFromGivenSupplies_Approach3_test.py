import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2115_find_all_possible_recipes_from_given_supplies/python'))

import pytest

from Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3 import Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3


def test_example1():
    assert sorted(map(repr, Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3().findAllRecipes(['bread'], [['yeast', 'flour']], ['yeast', 'flour', 'corn']))) == sorted(map(repr, ['bread']))


def test_example2():
    assert sorted(map(repr, Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3().findAllRecipes(['bread', 'sandwich'], [['yeast', 'flour'], ['bread', 'meat']], ['yeast', 'flour', 'meat']))) == sorted(map(repr, ['bread', 'sandwich']))


def test_example3():
    assert sorted(map(repr, Solution2115_FindAllPossibleRecipesFromGivenSupplies_Approach3().findAllRecipes(['bread', 'sandwich', 'burger'], [['yeast', 'flour'], ['bread', 'meat'], ['sandwich', 'meat', 'bread']], ['yeast', 'flour', 'meat']))) == sorted(map(repr, ['bread', 'sandwich', 'burger']))
