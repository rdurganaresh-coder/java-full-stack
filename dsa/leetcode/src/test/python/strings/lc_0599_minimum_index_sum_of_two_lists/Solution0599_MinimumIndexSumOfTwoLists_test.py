import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0599_minimum_index_sum_of_two_lists/python'))

import pytest

from Solution0599_MinimumIndexSumOfTwoLists import Solution0599_MinimumIndexSumOfTwoLists


def test_example1():
    assert sorted(map(repr, Solution0599_MinimumIndexSumOfTwoLists().findRestaurant(['Shogun', 'Tapioca Express', 'Burger King', 'KFC'], ['Piatti', 'The Grill at Torrey Pines', 'Hungry Hunter Steakhouse', 'Shogun']))) == sorted(map(repr, ['Shogun']))


def test_example2():
    assert sorted(map(repr, Solution0599_MinimumIndexSumOfTwoLists().findRestaurant(['Shogun', 'Tapioca Express', 'Burger King', 'KFC'], ['KFC', 'Shogun', 'Burger King']))) == sorted(map(repr, ['Shogun']))


def test_example3():
    assert sorted(map(repr, Solution0599_MinimumIndexSumOfTwoLists().findRestaurant(['happy', 'sad', 'good'], ['sad', 'happy', 'good']))) == sorted(map(repr, ['sad', 'happy']))
