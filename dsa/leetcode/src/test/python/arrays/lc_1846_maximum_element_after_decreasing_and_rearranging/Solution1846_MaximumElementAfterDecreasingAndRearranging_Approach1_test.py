import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1846_maximum_element_after_decreasing_and_rearranging/python'))

import pytest

from Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1 import Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1


def test_example1():
    assert Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1().maximumElementAfterDecrementingAndRearranging([2, 2, 1, 2, 1]) == 2


def test_example2():
    assert Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1().maximumElementAfterDecrementingAndRearranging([100, 1, 1000]) == 3


def test_example3():
    assert Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1().maximumElementAfterDecrementingAndRearranging([1, 2, 3, 4, 5]) == 5
