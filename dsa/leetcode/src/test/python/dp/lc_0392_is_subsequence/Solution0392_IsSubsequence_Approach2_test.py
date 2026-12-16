import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0392_is_subsequence/python'))

import pytest

from Solution0392_IsSubsequence_Approach2 import Solution0392_IsSubsequence_Approach2


def test_example1():
    assert Solution0392_IsSubsequence_Approach2().isSubsequence('abc', 'ahbgdc') == True


def test_example2():
    assert Solution0392_IsSubsequence_Approach2().isSubsequence('axc', 'ahbgdc') == False
