import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2040_kth_smallest_product_of_two_sorted_arrays/python'))

import pytest

from Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3 import Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3


def test_example1():
    assert Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3().kthSmallestProduct([2, 5], [3, 4], 2) == 8


def test_example2():
    assert Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3().kthSmallestProduct([-4, -2, 0, 3], [2, 4], 6) == 0


def test_example3():
    assert Solution2040_KthSmallestProductOfTwoSortedArrays_Approach3().kthSmallestProduct([-2, -1, 0, 1, 2], [-3, -1, 2, 4, 5], 3) == -6
