import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2874_maximum_value_of_an_ordered_triplet_ii/python'))

import pytest

from Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2 import Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2


def test_example1():
    assert Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2().maximumTripletValue([12, 6, 1, 2, 7]) == 77


def test_example2():
    assert Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2().maximumTripletValue([1, 10, 3, 4, 19]) == 133


def test_example3():
    assert Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2().maximumTripletValue([1, 2, 3]) == 0
