import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3494_find_the_minimum_amount_of_time_to_brew_potions/python'))

import pytest

from Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3 import Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3


def test_example1():
    assert Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3().minTime([1, 5, 2, 4], [5, 1, 4, 2]) == 110


def test_example2():
    assert Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3().minTime([1, 1, 1], [1, 1, 1]) == 5


def test_example3():
    assert Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3().minTime([1, 2, 3, 4], [1, 2]) == 21
