import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2386_find_the_k_sum_of_an_array/python'))

import pytest

from Solution2386_FindTheKSumOfAnArray_Approach2 import Solution2386_FindTheKSumOfAnArray_Approach2


def test_example1():
    assert Solution2386_FindTheKSumOfAnArray_Approach2().kSum([2, 4, -2], 5) == 2


def test_example2():
    assert Solution2386_FindTheKSumOfAnArray_Approach2().kSum([1, -2, 3, 4, -10, 12], 16) == 10
