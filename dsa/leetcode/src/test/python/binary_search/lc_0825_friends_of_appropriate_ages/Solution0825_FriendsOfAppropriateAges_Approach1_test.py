import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0825_friends_of_appropriate_ages/python'))

import pytest

from Solution0825_FriendsOfAppropriateAges_Approach1 import Solution0825_FriendsOfAppropriateAges_Approach1


def test_example1():
    assert Solution0825_FriendsOfAppropriateAges_Approach1().numFriendRequests([16, 16]) == 2


def test_example2():
    assert Solution0825_FriendsOfAppropriateAges_Approach1().numFriendRequests([16, 17, 18]) == 2


def test_example3():
    assert Solution0825_FriendsOfAppropriateAges_Approach1().numFriendRequests([20, 30, 100, 110, 120]) == 3
