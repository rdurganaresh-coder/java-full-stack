import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1977_number_of_ways_to_separate_numbers/python'))

import pytest

from Solution1977_NumberOfWaysToSeparateNumbers_Approach1 import Solution1977_NumberOfWaysToSeparateNumbers_Approach1


def test_example1():
    assert Solution1977_NumberOfWaysToSeparateNumbers_Approach1().numberOfCombinations('327') == 2


def test_example2():
    assert Solution1977_NumberOfWaysToSeparateNumbers_Approach1().numberOfCombinations('094') == 0


def test_example3():
    assert Solution1977_NumberOfWaysToSeparateNumbers_Approach1().numberOfCombinations('0') == 0
