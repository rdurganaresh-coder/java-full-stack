import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3420_count_non_decreasing_subarrays_after_k_operations/python'))

import pytest

from Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1 import Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1


def test_example1():
    assert Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1().countNonDecreasingSubarrays([6, 3, 1, 2, 4, 4], 7) == 17


def test_example2():
    assert Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1().countNonDecreasingSubarrays([6, 3, 1, 3, 6], 4) == 12
