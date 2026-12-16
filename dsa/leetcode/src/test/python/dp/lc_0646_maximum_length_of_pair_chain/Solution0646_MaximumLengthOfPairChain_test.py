import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0646_maximum_length_of_pair_chain/python'))

import pytest

from Solution0646_MaximumLengthOfPairChain import Solution0646_MaximumLengthOfPairChain


def test_example1():
    assert Solution0646_MaximumLengthOfPairChain().findLongestChain([[1, 2], [2, 3], [3, 4]]) == 2


def test_example2():
    assert Solution0646_MaximumLengthOfPairChain().findLongestChain([[1, 2], [7, 8], [4, 5]]) == 3
