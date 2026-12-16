import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0754_reach_a_number/python'))

import pytest

from Solution0754_ReachANumber_Approach2 import Solution0754_ReachANumber_Approach2


def test_example1():
    assert Solution0754_ReachANumber_Approach2().reachNumber(2) == 3


def test_example2():
    assert Solution0754_ReachANumber_Approach2().reachNumber(3) == 2
