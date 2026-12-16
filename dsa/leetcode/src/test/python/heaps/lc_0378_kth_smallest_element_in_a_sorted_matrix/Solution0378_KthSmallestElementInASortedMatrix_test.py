import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0378_kth_smallest_element_in_a_sorted_matrix/python'))

import pytest

from Solution0378_KthSmallestElementInASortedMatrix import Solution0378_KthSmallestElementInASortedMatrix


def test_example1():
    assert Solution0378_KthSmallestElementInASortedMatrix().kthSmallest([[1, 5, 9], [10, 11, 13], [12, 13, 15]], 8) == 13


def test_example2():
    assert Solution0378_KthSmallestElementInASortedMatrix().kthSmallest([[-5]], 1) == -5
