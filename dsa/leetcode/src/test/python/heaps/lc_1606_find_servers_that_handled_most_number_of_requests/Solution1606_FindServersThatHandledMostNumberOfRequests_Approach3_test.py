import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1606_find_servers_that_handled_most_number_of_requests/python'))

import pytest

from Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3 import Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3


def test_example1():
    assert sorted(map(repr, Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3().busiestServers(3, [1, 2, 3, 4, 5], [5, 2, 3, 3, 3]))) == sorted(map(repr, [1]))


def test_example2():
    assert sorted(map(repr, Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3().busiestServers(3, [1, 2, 3, 4], [1, 2, 1, 2]))) == sorted(map(repr, [0]))


def test_example3():
    assert sorted(map(repr, Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3().busiestServers(3, [1, 2, 3], [10, 12, 11]))) == sorted(map(repr, [0, 1, 2]))
