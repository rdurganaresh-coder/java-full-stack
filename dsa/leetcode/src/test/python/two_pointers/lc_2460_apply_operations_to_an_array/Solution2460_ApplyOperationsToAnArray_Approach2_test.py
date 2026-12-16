import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2460_apply_operations_to_an_array/python'))

import pytest

from Solution2460_ApplyOperationsToAnArray_Approach2 import Solution2460_ApplyOperationsToAnArray_Approach2


def test_example1():
    assert Solution2460_ApplyOperationsToAnArray_Approach2().applyOperations([1, 2, 2, 1, 1, 0]) == [1, 4, 2, 0, 0, 0]


def test_example2():
    assert Solution2460_ApplyOperationsToAnArray_Approach2().applyOperations([0, 1]) == [1, 0]
