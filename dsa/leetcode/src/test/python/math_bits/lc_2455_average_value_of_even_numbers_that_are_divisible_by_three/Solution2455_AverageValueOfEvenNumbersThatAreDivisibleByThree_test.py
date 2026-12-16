import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2455_average_value_of_even_numbers_that_are_divisible_by_three/python'))

import pytest

from Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree import Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree


def test_example1():
    assert Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree().averageValue([1, 3, 6, 10, 12, 15]) == 9


def test_example2():
    assert Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree().averageValue([1, 2, 4, 7, 10]) == 0
