import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_3255_find_the_power_of_k_size_subarrays_ii/python'))

import pytest

from Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1 import Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1


def test_example1():
    assert Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1().resultsArray([1, 2, 3, 4, 3, 2, 5], 3) == [3, 4, -1, -1, -1]


def test_example2():
    assert Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1().resultsArray([2, 2, 2, 2, 2], 4) == [-1, -1]


def test_example3():
    assert Solution3255_FindThePowerOfKSizeSubarraysIi_Approach1().resultsArray([3, 2, 3, 2, 3, 2], 2) == [-1, 3, -1, 3, -1]
