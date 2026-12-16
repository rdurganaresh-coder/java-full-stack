import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0636_exclusive_time_of_functions/python'))

import pytest

from Solution0636_ExclusiveTimeOfFunctions import Solution0636_ExclusiveTimeOfFunctions


def test_example1():
    assert Solution0636_ExclusiveTimeOfFunctions().exclusiveTime(2, ['0:start:0', '1:start:2', '1:end:5', '0:end:6']) == [3, 4]


def test_example2():
    assert Solution0636_ExclusiveTimeOfFunctions().exclusiveTime(1, ['0:start:0', '0:start:2', '0:end:5', '0:start:6', '0:end:6', '0:end:7']) == [8]


def test_example3():
    assert Solution0636_ExclusiveTimeOfFunctions().exclusiveTime(2, ['0:start:0', '0:start:2', '0:end:5', '1:start:6', '1:end:6', '0:end:7']) == [7, 1]
