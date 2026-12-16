import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0521_longest_uncommon_subsequence_i/python'))

import pytest

from Solution0521_LongestUncommonSubsequenceI import Solution0521_LongestUncommonSubsequenceI


def test_example1():
    assert Solution0521_LongestUncommonSubsequenceI().findLUSlength('aba', 'cdc') == 3


def test_example2():
    assert Solution0521_LongestUncommonSubsequenceI().findLUSlength('aaa', 'bbb') == 3


def test_example3():
    assert Solution0521_LongestUncommonSubsequenceI().findLUSlength('aaa', 'aaa') == -1
