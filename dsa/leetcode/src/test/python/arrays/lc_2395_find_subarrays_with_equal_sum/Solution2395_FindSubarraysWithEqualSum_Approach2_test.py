import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2395_find_subarrays_with_equal_sum/python'))

import pytest

from Solution2395_FindSubarraysWithEqualSum_Approach2 import Solution2395_FindSubarraysWithEqualSum_Approach2


def test_example1():
    assert Solution2395_FindSubarraysWithEqualSum_Approach2().findSubarrays([4, 2, 4]) == True


def test_example2():
    assert Solution2395_FindSubarraysWithEqualSum_Approach2().findSubarrays([1, 2, 3, 4, 5]) == False


def test_example3():
    assert Solution2395_FindSubarraysWithEqualSum_Approach2().findSubarrays([0, 0, 0]) == True
