import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0940_distinct_subsequences_ii/python'))

import pytest

from Solution0940_DistinctSubsequencesIi_Approach3 import Solution0940_DistinctSubsequencesIi_Approach3


def test_example1():
    assert Solution0940_DistinctSubsequencesIi_Approach3().distinctSubseqII('abc') == 7


def test_example2():
    assert Solution0940_DistinctSubsequencesIi_Approach3().distinctSubseqII('aba') == 6


def test_example3():
    assert Solution0940_DistinctSubsequencesIi_Approach3().distinctSubseqII('aaa') == 3
