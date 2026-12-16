import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3229_minimum_operations_to_make_array_equal_to_target/python'))

import pytest

from Solution3229_MinimumOperationsToMakeArrayEqualToTarget import Solution3229_MinimumOperationsToMakeArrayEqualToTarget


def test_example1():
    assert Solution3229_MinimumOperationsToMakeArrayEqualToTarget().minimumOperations([3, 5, 1, 2], [4, 6, 2, 4]) == 2


def test_example2():
    assert Solution3229_MinimumOperationsToMakeArrayEqualToTarget().minimumOperations([1, 3, 2], [2, 1, 4]) == 5
