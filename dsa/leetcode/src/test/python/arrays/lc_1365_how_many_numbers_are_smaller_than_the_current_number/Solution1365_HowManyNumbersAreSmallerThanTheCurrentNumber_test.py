import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1365_how_many_numbers_are_smaller_than_the_current_number/python'))

import pytest

from Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber import Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber


def test_example1():
    assert Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber().smallerNumbersThanCurrent([8, 1, 2, 2, 3]) == [4, 0, 1, 1, 3]


def test_example2():
    assert Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber().smallerNumbersThanCurrent([6, 5, 4, 8]) == [2, 1, 0, 3]


def test_example3():
    assert Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber().smallerNumbersThanCurrent([7, 7, 7, 7]) == [0, 0, 0, 0]
