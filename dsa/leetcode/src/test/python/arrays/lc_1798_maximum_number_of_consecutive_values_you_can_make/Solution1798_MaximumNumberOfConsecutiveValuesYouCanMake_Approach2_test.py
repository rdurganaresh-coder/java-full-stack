import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1798_maximum_number_of_consecutive_values_you_can_make/python'))

import pytest

from Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2 import Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2


def test_example1():
    assert Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2().getMaximumConsecutive([1, 3]) == 2


def test_example2():
    assert Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2().getMaximumConsecutive([1, 1, 1, 4]) == 8


def test_example3():
    assert Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2().getMaximumConsecutive([1, 4, 10, 3, 1]) == 20
