import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2170_minimum_operations_to_make_the_array_alternating/python'))

import pytest

from Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2 import Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2


def test_example1():
    assert Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2().minimumOperations([3, 1, 3, 2, 4, 3]) == 3


def test_example2():
    assert Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2().minimumOperations([1, 2, 2, 2, 2]) == 2
