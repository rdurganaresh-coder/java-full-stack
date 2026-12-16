import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2208_minimum_operations_to_halve_array_sum/python'))

import pytest

from Solution2208_MinimumOperationsToHalveArraySum_Approach2 import Solution2208_MinimumOperationsToHalveArraySum_Approach2


def test_example1():
    assert Solution2208_MinimumOperationsToHalveArraySum_Approach2().halveArray([5, 19, 8, 1]) == 3


def test_example2():
    assert Solution2208_MinimumOperationsToHalveArraySum_Approach2().halveArray([3, 8, 20]) == 3
