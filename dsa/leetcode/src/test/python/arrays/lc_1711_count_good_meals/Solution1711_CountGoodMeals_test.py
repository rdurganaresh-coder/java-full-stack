import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1711_count_good_meals/python'))

import pytest

from Solution1711_CountGoodMeals import Solution1711_CountGoodMeals


def test_example1():
    assert Solution1711_CountGoodMeals().countPairs([1, 3, 5, 7, 9]) == 4


def test_example2():
    assert Solution1711_CountGoodMeals().countPairs([1, 1, 1, 3, 3, 3, 7]) == 15
