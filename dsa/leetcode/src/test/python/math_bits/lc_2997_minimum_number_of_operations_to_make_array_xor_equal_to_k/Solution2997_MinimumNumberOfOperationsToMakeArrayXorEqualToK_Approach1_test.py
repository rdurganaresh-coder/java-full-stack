import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2997_minimum_number_of_operations_to_make_array_xor_equal_to_k/python'))

import pytest

from Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1 import Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1


def test_example1():
    assert Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1().minOperations([2, 1, 3, 4], 1) == 2


def test_example2():
    assert Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach1().minOperations([2, 0, 2, 0], 0) == 0
