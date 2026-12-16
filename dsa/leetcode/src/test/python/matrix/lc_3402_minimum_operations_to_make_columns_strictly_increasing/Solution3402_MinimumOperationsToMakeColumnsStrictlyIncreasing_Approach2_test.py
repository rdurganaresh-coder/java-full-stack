import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3402_minimum_operations_to_make_columns_strictly_increasing/python'))

import pytest

from Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2 import Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2


def test_example1():
    assert Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2().minimumOperations([[3, 2], [1, 3], [3, 4], [0, 1]]) == 15


def test_example2():
    assert Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2().minimumOperations([[3, 2, 1], [2, 1, 0], [1, 2, 3]]) == 12
