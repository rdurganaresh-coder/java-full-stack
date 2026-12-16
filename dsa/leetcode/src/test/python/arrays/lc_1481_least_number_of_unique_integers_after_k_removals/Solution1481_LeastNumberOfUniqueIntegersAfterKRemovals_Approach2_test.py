import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1481_least_number_of_unique_integers_after_k_removals/python'))

import pytest

from Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2 import Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2


def test_example1():
    assert Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2().findLeastNumOfUniqueInts([5, 5, 4], 1) == 1


def test_example2():
    assert Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach2().findLeastNumOfUniqueInts([4, 3, 1, 1, 3, 3, 2], 3) == 2
