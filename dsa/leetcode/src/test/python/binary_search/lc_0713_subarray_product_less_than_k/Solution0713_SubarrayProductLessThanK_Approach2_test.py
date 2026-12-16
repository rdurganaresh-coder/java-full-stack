import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0713_subarray_product_less_than_k/python'))

import pytest

from Solution0713_SubarrayProductLessThanK_Approach2 import Solution0713_SubarrayProductLessThanK_Approach2


def test_example1():
    assert Solution0713_SubarrayProductLessThanK_Approach2().numSubarrayProductLessThanK([10, 5, 2, 6], 100) == 8


def test_example2():
    assert Solution0713_SubarrayProductLessThanK_Approach2().numSubarrayProductLessThanK([1, 2, 3], 0) == 0
