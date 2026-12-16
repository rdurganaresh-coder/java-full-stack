import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0949_largest_time_for_given_digits/python'))

import pytest

from Solution0949_LargestTimeForGivenDigits import Solution0949_LargestTimeForGivenDigits


def test_example1():
    assert Solution0949_LargestTimeForGivenDigits().largestTimeFromDigits([1, 2, 3, 4]) == '23:41'


def test_example2():
    assert Solution0949_LargestTimeForGivenDigits().largestTimeFromDigits([5, 5, 5, 5]) == ''
