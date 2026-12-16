import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2900_longest_unequal_adjacent_groups_subsequence_i/python'))

import pytest

from Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3 import Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3


def test_example1():
    assert Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3().getLongestSubsequence(['e', 'a', 'b'], [0, 0, 1]) == ['e', 'b']


def test_example2():
    assert Solution2900_LongestUnequalAdjacentGroupsSubsequenceI_Approach3().getLongestSubsequence(['a', 'b', 'c', 'd'], [1, 0, 1, 1]) == ['a', 'b', 'c']
