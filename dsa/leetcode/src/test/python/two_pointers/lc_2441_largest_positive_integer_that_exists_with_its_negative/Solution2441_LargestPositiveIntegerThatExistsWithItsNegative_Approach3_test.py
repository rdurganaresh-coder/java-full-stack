import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2441_largest_positive_integer_that_exists_with_its_negative/python'))

import pytest

from Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3 import Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3


def test_example1():
    assert Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3().findMaxK([-1, 2, -3, 3]) == 3


def test_example2():
    assert Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3().findMaxK([-1, 10, 6, 7, -7, 1]) == 7


def test_example3():
    assert Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3().findMaxK([-10, 8, 6, 7, -2, -3]) == -1
