import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0792_number_of_matching_subsequences/python'))

import pytest

from Solution0792_NumberOfMatchingSubsequences import Solution0792_NumberOfMatchingSubsequences


def test_example1():
    assert Solution0792_NumberOfMatchingSubsequences().numMatchingSubseq('abcde', ['a', 'bb', 'acd', 'ace']) == 3


def test_example2():
    assert Solution0792_NumberOfMatchingSubsequences().numMatchingSubseq('dsahjpjauf', ['ahjpjau', 'ja', 'ahbwzgqnuk', 'tnmlanowax']) == 2
