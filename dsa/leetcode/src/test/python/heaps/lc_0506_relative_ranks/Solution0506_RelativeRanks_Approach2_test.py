import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0506_relative_ranks/python'))

import pytest

from Solution0506_RelativeRanks_Approach2 import Solution0506_RelativeRanks_Approach2


def test_example1():
    assert Solution0506_RelativeRanks_Approach2().findRelativeRanks([5, 4, 3, 2, 1]) == ['Gold Medal', 'Silver Medal', 'Bronze Medal', '4', '5']


def test_example2():
    assert Solution0506_RelativeRanks_Approach2().findRelativeRanks([10, 3, 8, 9, 4]) == ['Gold Medal', '5', 'Bronze Medal', 'Silver Medal', '4']
