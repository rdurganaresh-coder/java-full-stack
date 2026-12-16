import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0743_network_delay_time/python'))

import pytest

from Solution0743_NetworkDelayTime_Approach2 import Solution0743_NetworkDelayTime_Approach2


def test_example1():
    assert Solution0743_NetworkDelayTime_Approach2().networkDelayTime([[2, 1, 1], [2, 3, 1], [3, 4, 1]], 4, 2) == 2


def test_example2():
    assert Solution0743_NetworkDelayTime_Approach2().networkDelayTime([[1, 2, 1]], 2, 1) == 1


def test_example3():
    assert Solution0743_NetworkDelayTime_Approach2().networkDelayTime([[1, 2, 1]], 2, 2) == -1
