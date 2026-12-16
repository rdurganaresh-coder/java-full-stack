import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0070_climbing_stairs/python'))

import pytest

from Solution0070_ClimbingStairs_Approach2 import Solution0070_ClimbingStairs_Approach2


def test_example1():
    assert Solution0070_ClimbingStairs_Approach2().climbStairs(2) == 2


def test_example2():
    assert Solution0070_ClimbingStairs_Approach2().climbStairs(3) == 3
