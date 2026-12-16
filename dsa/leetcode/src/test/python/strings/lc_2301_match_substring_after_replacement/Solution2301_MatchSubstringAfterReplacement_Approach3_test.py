import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2301_match_substring_after_replacement/python'))

import pytest

from Solution2301_MatchSubstringAfterReplacement_Approach3 import Solution2301_MatchSubstringAfterReplacement_Approach3


def test_example1():
    assert Solution2301_MatchSubstringAfterReplacement_Approach3().matchReplacement('fool3e7bar', 'leet', [['e', '3'], ['t', '7'], ['t', '8']]) == True


def test_example2():
    assert Solution2301_MatchSubstringAfterReplacement_Approach3().matchReplacement('fooleetbar', 'f00l', [['o', '0']]) == False


def test_example3():
    assert Solution2301_MatchSubstringAfterReplacement_Approach3().matchReplacement('Fool33tbaR', 'leetd', [['e', '3'], ['t', '7'], ['t', '8'], ['d', 'b'], ['p', 'b']]) == True
