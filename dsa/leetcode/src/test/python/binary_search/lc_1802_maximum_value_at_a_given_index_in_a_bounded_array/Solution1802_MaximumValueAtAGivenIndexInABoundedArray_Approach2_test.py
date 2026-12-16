import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1802_maximum_value_at_a_given_index_in_a_bounded_array/python'))

import pytest

from Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2 import Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2


def test_example1():
    assert Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2().maxValue(4, 2, 6) == 2


def test_example2():
    assert Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2().maxValue(6, 1, 10) == 3
