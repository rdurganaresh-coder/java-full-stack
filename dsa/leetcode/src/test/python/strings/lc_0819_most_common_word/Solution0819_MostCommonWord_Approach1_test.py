import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0819_most_common_word/python'))

import pytest

from Solution0819_MostCommonWord_Approach1 import Solution0819_MostCommonWord_Approach1


def test_example1():
    assert Solution0819_MostCommonWord_Approach1().mostCommonWord('Bob hit a ball, the hit BALL flew far after it was hit.', ['hit']) == 'ball'


def test_example2():
    assert Solution0819_MostCommonWord_Approach1().mostCommonWord('a.', []) == 'a'
