import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1353_maximum_number_of_events_that_can_be_attended/python'))

import pytest

from Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2 import Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2


def test_example1():
    assert Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2().maxEvents([[1, 2], [2, 3], [3, 4]]) == 3


def test_example2():
    assert Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2().maxEvents([[1, 2], [2, 3], [3, 4], [1, 2]]) == 4
