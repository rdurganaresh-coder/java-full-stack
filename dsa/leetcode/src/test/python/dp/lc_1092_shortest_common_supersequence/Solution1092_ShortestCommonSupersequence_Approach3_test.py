import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1092_shortest_common_supersequence/python'))

import pytest

from Solution1092_ShortestCommonSupersequence_Approach3 import Solution1092_ShortestCommonSupersequence_Approach3


def test_example1():
    assert Solution1092_ShortestCommonSupersequence_Approach3().shortestCommonSupersequence('abac', 'cab') == 'cabac'


def test_example2():
    assert Solution1092_ShortestCommonSupersequence_Approach3().shortestCommonSupersequence('aaaaaaaa', 'aaaaaaaa') == 'aaaaaaaa'
