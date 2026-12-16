import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0392_is_subsequence/python'))

import pytest

from Solution0392_IsSubsequence_Approach1 import Solution0392_IsSubsequence_Approach1


def test_example1():
    assert Solution0392_IsSubsequence_Approach1().isSubsequence('abc', 'ahbgdc') == True


def test_example2():
    assert Solution0392_IsSubsequence_Approach1().isSubsequence('axc', 'ahbgdc') == False
