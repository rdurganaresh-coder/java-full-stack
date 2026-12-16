import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1816_truncate_sentence/python'))

import pytest

from Solution1816_TruncateSentence_Approach1 import Solution1816_TruncateSentence_Approach1


def test_example1():
    assert Solution1816_TruncateSentence_Approach1().truncateSentence('Hello how are you Contestant', 4) == 'Hello how are you'


def test_example2():
    assert Solution1816_TruncateSentence_Approach1().truncateSentence('What is the solution to this problem', 4) == 'What is the solution'


def test_example3():
    assert Solution1816_TruncateSentence_Approach1().truncateSentence('chopper is not a tanuki', 5) == 'chopper is not a tanuki'
