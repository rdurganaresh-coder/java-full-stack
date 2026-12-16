import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0115_distinct_subsequences/python'))

import pytest

from Solution0115_DistinctSubsequences_Approach3 import Solution0115_DistinctSubsequences_Approach3


def test_example1():
    assert Solution0115_DistinctSubsequences_Approach3().numDistinct('rabbbit', 'rabbit') == 3


def test_example2():
    assert Solution0115_DistinctSubsequences_Approach3().numDistinct('babgbag', 'bag') == 5
