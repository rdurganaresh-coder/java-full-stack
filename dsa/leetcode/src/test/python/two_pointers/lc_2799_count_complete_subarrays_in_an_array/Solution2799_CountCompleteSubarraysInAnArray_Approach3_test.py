import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2799_count_complete_subarrays_in_an_array/python'))

import pytest

from Solution2799_CountCompleteSubarraysInAnArray_Approach3 import Solution2799_CountCompleteSubarraysInAnArray_Approach3


def test_example1():
    assert Solution2799_CountCompleteSubarraysInAnArray_Approach3().countCompleteSubarrays([1, 3, 1, 2, 2]) == 4


def test_example2():
    assert Solution2799_CountCompleteSubarraysInAnArray_Approach3().countCompleteSubarrays([5, 5, 5, 5]) == 10
