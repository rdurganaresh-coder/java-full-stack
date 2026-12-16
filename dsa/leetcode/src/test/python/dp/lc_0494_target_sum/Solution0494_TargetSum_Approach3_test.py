import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0494_target_sum/python'))

import pytest

from Solution0494_TargetSum_Approach3 import Solution0494_TargetSum_Approach3


def test_example1():
    assert Solution0494_TargetSum_Approach3().findTargetSumWays([1, 1, 1, 1, 1], 3) == 5


def test_example2():
    assert Solution0494_TargetSum_Approach3().findTargetSumWays([1], 1) == 1
