import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2140_solving_questions_with_brainpower/python'))

import pytest

from Solution2140_SolvingQuestionsWithBrainpower_Approach1 import Solution2140_SolvingQuestionsWithBrainpower_Approach1


def test_example1():
    assert Solution2140_SolvingQuestionsWithBrainpower_Approach1().mostPoints([[3, 2], [4, 3], [4, 4], [2, 5]]) == 5


def test_example2():
    assert Solution2140_SolvingQuestionsWithBrainpower_Approach1().mostPoints([[1, 1], [2, 2], [3, 3], [4, 4], [5, 5]]) == 7
