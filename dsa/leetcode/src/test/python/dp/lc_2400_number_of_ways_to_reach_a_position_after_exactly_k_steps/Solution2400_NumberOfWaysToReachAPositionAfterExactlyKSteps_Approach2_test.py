import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2400_number_of_ways_to_reach_a_position_after_exactly_k_steps/python'))

import pytest

from Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2 import Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2


def test_example1():
    assert Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2().numberOfWays(1, 2, 3) == 3


def test_example2():
    assert Solution2400_NumberOfWaysToReachAPositionAfterExactlyKSteps_Approach2().numberOfWays(2, 5, 10) == 0
