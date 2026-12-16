import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0930_binary_subarrays_with_sum/python'))

import pytest

from Solution0930_BinarySubarraysWithSum_Approach1 import Solution0930_BinarySubarraysWithSum_Approach1


def test_example1():
    assert Solution0930_BinarySubarraysWithSum_Approach1().numSubarraysWithSum([1, 0, 1, 0, 1], 2) == 4


def test_example2():
    assert Solution0930_BinarySubarraysWithSum_Approach1().numSubarraysWithSum([0, 0, 0, 0, 0], 0) == 15
