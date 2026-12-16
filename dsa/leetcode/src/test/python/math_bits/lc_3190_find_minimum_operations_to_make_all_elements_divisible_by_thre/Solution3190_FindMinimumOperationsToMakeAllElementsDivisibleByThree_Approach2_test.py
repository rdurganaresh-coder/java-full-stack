import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3190_find_minimum_operations_to_make_all_elements_divisible_by_thre/python'))

import pytest

from Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2 import Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2


def test_example1():
    assert Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2().minimumOperations([1, 2, 3, 4]) == 3


def test_example2():
    assert Solution3190_FindMinimumOperationsToMakeAllElementsDivisibleByThree_Approach2().minimumOperations([3, 6, 9]) == 0
