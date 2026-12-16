import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3012_minimize_length_of_array_using_operations/python'))

import pytest

from Solution3012_MinimizeLengthOfArrayUsingOperations import Solution3012_MinimizeLengthOfArrayUsingOperations


def test_example1():
    assert Solution3012_MinimizeLengthOfArrayUsingOperations().minimumArrayLength([1, 4, 3, 1]) == 1


def test_example2():
    assert Solution3012_MinimizeLengthOfArrayUsingOperations().minimumArrayLength([5, 5, 5, 10, 5]) == 2


def test_example3():
    assert Solution3012_MinimizeLengthOfArrayUsingOperations().minimumArrayLength([2, 3, 4]) == 1
