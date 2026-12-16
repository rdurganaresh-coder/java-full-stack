import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1333_filter_restaurants_by_vegan_friendly_price_and_distance/python'))

import pytest

from Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance import Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance


def test_example1():
    assert Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance().filterRestaurants([[1, 4, 1, 40, 10], [2, 8, 0, 50, 5], [3, 8, 1, 30, 4], [4, 10, 0, 10, 3], [5, 1, 1, 15, 1]], 1, 50, 10) == [3, 1, 5]


def test_example2():
    assert Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance().filterRestaurants([[1, 4, 1, 40, 10], [2, 8, 0, 50, 5], [3, 8, 1, 30, 4], [4, 10, 0, 10, 3], [5, 1, 1, 15, 1]], 0, 50, 10) == [4, 3, 2, 1, 5]


def test_example3():
    assert Solution1333_FilterRestaurantsByVeganFriendlyPriceAndDistance().filterRestaurants([[1, 4, 1, 40, 10], [2, 8, 0, 50, 5], [3, 8, 1, 30, 4], [4, 10, 0, 10, 3], [5, 1, 1, 15, 1]], 0, 30, 3) == [4, 5]
