import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2076_process_restricted_friend_requests/python'))

import pytest

from Solution2076_ProcessRestrictedFriendRequests_Approach1 import Solution2076_ProcessRestrictedFriendRequests_Approach1


def test_example1():
    assert Solution2076_ProcessRestrictedFriendRequests_Approach1().friendRequests(3, [[0, 1]], [[0, 2], [2, 1]]) == [True, False]


def test_example2():
    assert Solution2076_ProcessRestrictedFriendRequests_Approach1().friendRequests(3, [[0, 1]], [[1, 2], [0, 2]]) == [True, False]


def test_example3():
    assert Solution2076_ProcessRestrictedFriendRequests_Approach1().friendRequests(5, [[0, 1], [1, 2], [2, 3]], [[0, 4], [1, 2], [3, 1], [3, 4]]) == [True, False, True, False]
