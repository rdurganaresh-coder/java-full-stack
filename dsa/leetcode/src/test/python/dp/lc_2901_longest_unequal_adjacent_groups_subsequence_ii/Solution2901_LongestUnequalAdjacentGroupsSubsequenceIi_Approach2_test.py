import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2901_longest_unequal_adjacent_groups_subsequence_ii/python'))

import pytest

from Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2 import Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2


def test_example1():
    assert Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2().getWordsInLongestSubsequence(['bab', 'dab', 'cab'], [1, 2, 2]) == ['bab', 'cab']


def test_example2():
    assert Solution2901_LongestUnequalAdjacentGroupsSubsequenceIi_Approach2().getWordsInLongestSubsequence(['a', 'b', 'c', 'd'], [1, 2, 3, 4]) == ['a', 'b', 'c', 'd']
