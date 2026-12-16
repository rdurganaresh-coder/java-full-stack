import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3022_minimize_or_of_remaining_elements_using_operations/python'))

import pytest

from Solution3022_MinimizeOrOfRemainingElementsUsingOperations import Solution3022_MinimizeOrOfRemainingElementsUsingOperations


def test_example1():
    assert Solution3022_MinimizeOrOfRemainingElementsUsingOperations().minOrAfterOperations([3, 5, 3, 2, 7], 2) == 3


def test_example2():
    assert Solution3022_MinimizeOrOfRemainingElementsUsingOperations().minOrAfterOperations([7, 3, 15, 14, 2, 8], 4) == 2


def test_example3():
    assert Solution3022_MinimizeOrOfRemainingElementsUsingOperations().minOrAfterOperations([10, 7, 10, 3, 9, 14, 9, 4], 1) == 15
