import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor/python'))

import pytest

from Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2 import Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2


def test_example1():
    assert Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2().countTriplets([2, 3, 1, 6, 7]) == 4


def test_example2():
    assert Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2().countTriplets([1, 1, 1, 1, 1]) == 10
