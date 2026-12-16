import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0238_product_of_array_except_self/python'))

import pytest

from Solution0238_ProductOfArrayExceptSelf_Approach1 import Solution0238_ProductOfArrayExceptSelf_Approach1


def test_example1():
    assert Solution0238_ProductOfArrayExceptSelf_Approach1().productExceptSelf([1, 2, 3, 4]) == [24, 12, 8, 6]


def test_example2():
    assert Solution0238_ProductOfArrayExceptSelf_Approach1().productExceptSelf([-1, 1, 0, -3, 3]) == [0, 0, 9, 0, 0]
