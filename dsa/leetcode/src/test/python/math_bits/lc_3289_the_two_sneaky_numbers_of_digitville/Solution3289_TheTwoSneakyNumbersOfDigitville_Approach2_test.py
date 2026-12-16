import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3289_the_two_sneaky_numbers_of_digitville/python'))

import pytest

from Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2 import Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2


def test_example1():
    assert sorted(map(repr, Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2().getSneakyNumbers([0, 1, 1, 0]))) == sorted(map(repr, [0, 1]))


def test_example2():
    assert sorted(map(repr, Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2().getSneakyNumbers([0, 3, 2, 1, 3, 2]))) == sorted(map(repr, [2, 3]))


def test_example3():
    assert sorted(map(repr, Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2().getSneakyNumbers([7, 1, 5, 4, 3, 4, 6, 0, 9, 5, 8, 2]))) == sorted(map(repr, [4, 5]))
