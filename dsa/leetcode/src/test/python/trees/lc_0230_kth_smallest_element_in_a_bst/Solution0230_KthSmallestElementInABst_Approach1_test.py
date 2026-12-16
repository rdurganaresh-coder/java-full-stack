import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0230_kth_smallest_element_in_a_bst/python'))

import pytest

from Solution0230_KthSmallestElementInABst_Approach1 import Solution0230_KthSmallestElementInABst_Approach1


def test_example1():
    assert Solution0230_KthSmallestElementInABst_Approach1().kthSmallest([3, 1, 4, None, 2], 1) == 1


def test_example2():
    assert Solution0230_KthSmallestElementInABst_Approach1().kthSmallest([5, 3, 6, 2, 4, None, None, 1], 3) == 3
