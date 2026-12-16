import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1124_longest_well_performing_interval/python'))

import pytest

from Solution1124_LongestWellPerformingInterval import Solution1124_LongestWellPerformingInterval


def test_example1():
    assert Solution1124_LongestWellPerformingInterval().longestWPI([9, 9, 6, 0, 6, 6, 9]) == 3


def test_example2():
    assert Solution1124_LongestWellPerformingInterval().longestWPI([6, 6, 6]) == 0
