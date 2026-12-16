import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3168_minimum_number_of_chairs_in_a_waiting_room/python'))

import pytest

from Solution3168_MinimumNumberOfChairsInAWaitingRoom import Solution3168_MinimumNumberOfChairsInAWaitingRoom


def test_example1():
    assert Solution3168_MinimumNumberOfChairsInAWaitingRoom().minimumChairs('EEEEEEE') == 7


def test_example2():
    assert Solution3168_MinimumNumberOfChairsInAWaitingRoom().minimumChairs('ELELEEL') == 2


def test_example3():
    assert Solution3168_MinimumNumberOfChairsInAWaitingRoom().minimumChairs('ELEELEELLL') == 3
