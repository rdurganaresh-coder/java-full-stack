import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1464_maximum_product_of_two_elements_in_an_array/python'))

import pytest

from Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2 import Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2


def test_example1():
    assert Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2().maxProduct([3, 4, 5, 2]) == 12


def test_example2():
    assert Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2().maxProduct([1, 5, 4, 5]) == 16


def test_example3():
    assert Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2().maxProduct([3, 7]) == 12
