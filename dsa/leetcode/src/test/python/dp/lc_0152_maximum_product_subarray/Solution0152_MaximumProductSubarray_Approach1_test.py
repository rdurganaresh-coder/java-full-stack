import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0152_maximum_product_subarray/python'))

import pytest

from Solution0152_MaximumProductSubarray_Approach1 import Solution0152_MaximumProductSubarray_Approach1


def test_example1():
    assert Solution0152_MaximumProductSubarray_Approach1().maxProduct([2, 3, -2, 4]) == 6


def test_example2():
    assert Solution0152_MaximumProductSubarray_Approach1().maxProduct([-2, 0, -1]) == 0
