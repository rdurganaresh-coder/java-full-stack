import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3575_maximum_good_subtree_score/python'))

import pytest

from Solution3575_MaximumGoodSubtreeScore_Approach3 import Solution3575_MaximumGoodSubtreeScore_Approach3


def test_example1():
    assert Solution3575_MaximumGoodSubtreeScore_Approach3().goodSubtreeSum([2, 3], [-1, 0]) == 8


def test_example2():
    assert Solution3575_MaximumGoodSubtreeScore_Approach3().goodSubtreeSum([1, 5, 2], [-1, 0, 0]) == 15


def test_example3():
    assert Solution3575_MaximumGoodSubtreeScore_Approach3().goodSubtreeSum([34, 1, 2], [-1, 0, 1]) == 42


def test_example4():
    assert Solution3575_MaximumGoodSubtreeScore_Approach3().goodSubtreeSum([3, 22, 5], [-1, 0, 1]) == 18
