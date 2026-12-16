import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1431_kids_with_the_greatest_number_of_candies/python'))

import pytest

from Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2 import Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2


def test_example1():
    assert Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2().kidsWithCandies([2, 3, 5, 1, 3], 3) == [True, True, True, False, True]


def test_example2():
    assert Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2().kidsWithCandies([4, 2, 1, 1, 2], 1) == [True, False, False, False, False]


def test_example3():
    assert Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2().kidsWithCandies([12, 1, 12], 10) == [True, False, True]
