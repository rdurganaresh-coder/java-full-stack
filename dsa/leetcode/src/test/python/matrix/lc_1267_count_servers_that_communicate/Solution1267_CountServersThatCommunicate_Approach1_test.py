import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1267_count_servers_that_communicate/python'))

import pytest

from Solution1267_CountServersThatCommunicate_Approach1 import Solution1267_CountServersThatCommunicate_Approach1


def test_example1():
    assert Solution1267_CountServersThatCommunicate_Approach1().countServers([[1, 0], [0, 1]]) == 0


def test_example2():
    assert Solution1267_CountServersThatCommunicate_Approach1().countServers([[1, 0], [1, 1]]) == 3


def test_example3():
    assert Solution1267_CountServersThatCommunicate_Approach1().countServers([[1, 1, 0, 0], [0, 0, 1, 0], [0, 0, 1, 0], [0, 0, 0, 1]]) == 4
