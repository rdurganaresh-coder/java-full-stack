import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2446_determine_if_two_events_have_conflict/python'))

import pytest

from Solution2446_DetermineIfTwoEventsHaveConflict_Approach2 import Solution2446_DetermineIfTwoEventsHaveConflict_Approach2


def test_example1():
    assert Solution2446_DetermineIfTwoEventsHaveConflict_Approach2().haveConflict(['01:15', '02:00'], ['02:00', '03:00']) == True


def test_example2():
    assert Solution2446_DetermineIfTwoEventsHaveConflict_Approach2().haveConflict(['01:00', '02:00'], ['01:20', '03:00']) == True


def test_example3():
    assert Solution2446_DetermineIfTwoEventsHaveConflict_Approach2().haveConflict(['10:00', '11:00'], ['14:00', '15:00']) == False
