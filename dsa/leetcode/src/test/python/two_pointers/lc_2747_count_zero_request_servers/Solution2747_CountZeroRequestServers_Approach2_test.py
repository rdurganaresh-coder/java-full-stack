import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2747_count_zero_request_servers/python'))

import pytest

from Solution2747_CountZeroRequestServers_Approach2 import Solution2747_CountZeroRequestServers_Approach2


def test_example1():
    assert Solution2747_CountZeroRequestServers_Approach2().countServers(3, [[1, 3], [2, 6], [1, 5]], 5, [10, 11]) == [1, 2]


def test_example2():
    assert Solution2747_CountZeroRequestServers_Approach2().countServers(3, [[2, 4], [2, 1], [1, 2], [3, 1]], 2, [3, 4]) == [0, 1]
