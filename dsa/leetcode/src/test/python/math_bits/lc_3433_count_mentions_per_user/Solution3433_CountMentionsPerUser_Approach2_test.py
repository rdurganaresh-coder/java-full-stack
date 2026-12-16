import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3433_count_mentions_per_user/python'))

import pytest

from Solution3433_CountMentionsPerUser_Approach2 import Solution3433_CountMentionsPerUser_Approach2


def test_example1():
    assert Solution3433_CountMentionsPerUser_Approach2().countMentions(2, [['MESSAGE', '10', 'id1 id0'], ['OFFLINE', '11', '0'], ['MESSAGE', '71', 'HERE']]) == [2, 2]


def test_example2():
    assert Solution3433_CountMentionsPerUser_Approach2().countMentions(2, [['MESSAGE', '10', 'id1 id0'], ['OFFLINE', '11', '0'], ['MESSAGE', '12', 'ALL']]) == [2, 2]


def test_example3():
    assert Solution3433_CountMentionsPerUser_Approach2().countMentions(2, [['OFFLINE', '10', '0'], ['MESSAGE', '12', 'HERE']]) == [0, 1]
