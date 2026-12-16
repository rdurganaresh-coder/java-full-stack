import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1202_smallest_string_with_swaps/python'))

import pytest

from Solution1202_SmallestStringWithSwaps_Approach1 import Solution1202_SmallestStringWithSwaps_Approach1


def test_example1():
    assert Solution1202_SmallestStringWithSwaps_Approach1().smallestStringWithSwaps('dcab', [[0, 3], [1, 2]]) == 'bacd'


def test_example2():
    assert Solution1202_SmallestStringWithSwaps_Approach1().smallestStringWithSwaps('dcab', [[0, 3], [1, 2], [0, 2]]) == 'abcd'


def test_example3():
    assert Solution1202_SmallestStringWithSwaps_Approach1().smallestStringWithSwaps('cba', [[0, 1], [1, 2]]) == 'abc'
