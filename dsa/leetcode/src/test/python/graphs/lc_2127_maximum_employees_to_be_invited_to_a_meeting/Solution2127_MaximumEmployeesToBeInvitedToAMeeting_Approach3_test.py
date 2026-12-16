import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2127_maximum_employees_to_be_invited_to_a_meeting/python'))

import pytest

from Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3 import Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3


def test_example1():
    assert Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3().maximumInvitations([2, 2, 1, 2]) == 3


def test_example2():
    assert Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3().maximumInvitations([1, 2, 0]) == 3


def test_example3():
    assert Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3().maximumInvitations([3, 0, 1, 4, 1]) == 4
