import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3093_longest_common_suffix_queries/python'))

import pytest

from Solution3093_LongestCommonSuffixQueries_Approach3 import Solution3093_LongestCommonSuffixQueries_Approach3


def test_example1():
    assert Solution3093_LongestCommonSuffixQueries_Approach3().stringIndices(['abcd', 'bcd', 'xbcd'], ['cd', 'bcd', 'xyz']) == [1, 1, 1]


def test_example2():
    assert Solution3093_LongestCommonSuffixQueries_Approach3().stringIndices(['abcdefgh', 'poiuygh', 'ghghgh'], ['gh', 'acbfgh', 'acbfegh']) == [2, 0, 2]
