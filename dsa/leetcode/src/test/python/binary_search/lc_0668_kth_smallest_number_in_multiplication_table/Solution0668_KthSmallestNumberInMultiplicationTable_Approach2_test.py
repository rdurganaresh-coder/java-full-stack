import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0668_kth_smallest_number_in_multiplication_table/python'))

import pytest

from Solution0668_KthSmallestNumberInMultiplicationTable_Approach2 import Solution0668_KthSmallestNumberInMultiplicationTable_Approach2


def test_example1():
    assert Solution0668_KthSmallestNumberInMultiplicationTable_Approach2().findKthNumber(3, 3, 5) == 3


def test_example2():
    assert Solution0668_KthSmallestNumberInMultiplicationTable_Approach2().findKthNumber(2, 3, 6) == 6
