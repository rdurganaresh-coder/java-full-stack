import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2654_minimum_number_of_operations_to_make_all_array_elements_equal/python'))

import pytest

from Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3 import Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3


def test_example1():
    assert Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3().minOperations([2, 6, 3, 4]) == 4


def test_example2():
    assert Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach3().minOperations([2, 10, 6, 14]) == -1
