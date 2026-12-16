import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0129_sum_root_to_leaf_numbers/python'))

import pytest

from Solution0129_SumRootToLeafNumbers_Approach2 import Solution0129_SumRootToLeafNumbers_Approach2


def test_example1():
    assert Solution0129_SumRootToLeafNumbers_Approach2().sumNumbers([1, 2, 3]) == 25


def test_example2():
    assert Solution0129_SumRootToLeafNumbers_Approach2().sumNumbers([4, 9, 0, 5, 1]) == 1026
