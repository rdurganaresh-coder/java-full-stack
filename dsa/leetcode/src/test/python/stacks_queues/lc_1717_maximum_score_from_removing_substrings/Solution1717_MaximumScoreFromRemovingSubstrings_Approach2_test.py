import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1717_maximum_score_from_removing_substrings/python'))

import pytest

from Solution1717_MaximumScoreFromRemovingSubstrings_Approach2 import Solution1717_MaximumScoreFromRemovingSubstrings_Approach2


def test_example1():
    assert Solution1717_MaximumScoreFromRemovingSubstrings_Approach2().maximumGain('cdbcbbaaabab', 4, 5) == 19


def test_example2():
    assert Solution1717_MaximumScoreFromRemovingSubstrings_Approach2().maximumGain('aabbaaxybbaabb', 5, 4) == 20
