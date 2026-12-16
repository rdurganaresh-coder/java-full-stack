import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0215_kth_largest_element_in_an_array/python'))

import pytest

from Solution0215_KthLargestElementInAnArray_Approach1 import Solution0215_KthLargestElementInAnArray_Approach1


def test_example1():
    assert Solution0215_KthLargestElementInAnArray_Approach1().findKthLargest([3, 2, 1, 5, 6, 4], 2) == 5


def test_example2():
    assert Solution0215_KthLargestElementInAnArray_Approach1().findKthLargest([3, 2, 3, 1, 2, 4, 5, 5, 6], 4) == 4
