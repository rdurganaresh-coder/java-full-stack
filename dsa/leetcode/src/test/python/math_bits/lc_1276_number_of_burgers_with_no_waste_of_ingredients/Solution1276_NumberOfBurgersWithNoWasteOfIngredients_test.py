import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1276_number_of_burgers_with_no_waste_of_ingredients/python'))

import pytest

from Solution1276_NumberOfBurgersWithNoWasteOfIngredients import Solution1276_NumberOfBurgersWithNoWasteOfIngredients


def test_example1():
    assert Solution1276_NumberOfBurgersWithNoWasteOfIngredients().numOfBurgers(16, 7) == [1, 6]


def test_example2():
    assert Solution1276_NumberOfBurgersWithNoWasteOfIngredients().numOfBurgers(17, 4) == []


def test_example3():
    assert Solution1276_NumberOfBurgersWithNoWasteOfIngredients().numOfBurgers(4, 17) == []
