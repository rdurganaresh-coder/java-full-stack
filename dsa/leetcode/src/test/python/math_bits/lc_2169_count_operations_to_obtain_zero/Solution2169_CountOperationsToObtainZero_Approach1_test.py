import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2169_count_operations_to_obtain_zero/python'))

import pytest

from Solution2169_CountOperationsToObtainZero_Approach1 import Solution2169_CountOperationsToObtainZero_Approach1


def test_example1():
    assert Solution2169_CountOperationsToObtainZero_Approach1().countOperations(2, 3) == 3


def test_example2():
    assert Solution2169_CountOperationsToObtainZero_Approach1().countOperations(10, 10) == 1
