import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2770_maximum_number_of_jumps_to_reach_the_last_index/python'))

import pytest

from Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1 import Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1


def test_example1():
    assert Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1().maximumJumps([1, 3, 6, 4, 1, 2], 2) == 3


def test_example2():
    assert Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1().maximumJumps([1, 3, 6, 4, 1, 2], 3) == 5


def test_example3():
    assert Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1().maximumJumps([1, 3, 6, 4, 1, 2], 0) == -1
