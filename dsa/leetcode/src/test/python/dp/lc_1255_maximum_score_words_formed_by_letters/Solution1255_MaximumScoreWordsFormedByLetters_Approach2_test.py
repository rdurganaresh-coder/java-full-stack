import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1255_maximum_score_words_formed_by_letters/python'))

import pytest

from Solution1255_MaximumScoreWordsFormedByLetters_Approach2 import Solution1255_MaximumScoreWordsFormedByLetters_Approach2


def test_example1():
    assert Solution1255_MaximumScoreWordsFormedByLetters_Approach2().maxScoreWords(['dog', 'cat', 'dad', 'good'], ['a', 'a', 'c', 'd', 'd', 'd', 'g', 'o', 'o'], [1, 0, 9, 5, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]) == 23


def test_example2():
    assert Solution1255_MaximumScoreWordsFormedByLetters_Approach2().maxScoreWords(['xxxz', 'ax', 'bx', 'cx'], ['z', 'a', 'b', 'c', 'x', 'x', 'x'], [4, 4, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 0, 10]) == 27


def test_example3():
    assert Solution1255_MaximumScoreWordsFormedByLetters_Approach2().maxScoreWords(['leetcode'], ['l', 'e', 't', 'c', 'o', 'd'], [0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0]) == 0
