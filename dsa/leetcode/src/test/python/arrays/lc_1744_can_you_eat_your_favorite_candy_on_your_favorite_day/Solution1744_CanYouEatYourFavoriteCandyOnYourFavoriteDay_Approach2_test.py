import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1744_can_you_eat_your_favorite_candy_on_your_favorite_day/python'))

import pytest

from Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2 import Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2


def test_example1():
    assert Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2().canEat([7, 4, 5, 3, 8], [[0, 2, 2], [4, 2, 4], [2, 13, 1000000000]]) == [True, False, True]


def test_example2():
    assert Solution1744_CanYouEatYourFavoriteCandyOnYourFavoriteDay_Approach2().canEat([5, 2, 6, 4, 1], [[3, 1, 2], [4, 10, 3], [3, 10, 100], [4, 100, 30], [1, 3, 1]]) == [False, True, True, False, False]
