import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3444_minimum_increments_for_target_multiples_in_an_array/python'))

import pytest

from Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1 import Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1


def test_example1():
    assert Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1().minimumIncrements([1, 2, 3], [4]) == 1


def test_example2():
    assert Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1().minimumIncrements([8, 4], [10, 5]) == 2


def test_example3():
    assert Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach1().minimumIncrements([7, 9, 10], [7]) == 0
