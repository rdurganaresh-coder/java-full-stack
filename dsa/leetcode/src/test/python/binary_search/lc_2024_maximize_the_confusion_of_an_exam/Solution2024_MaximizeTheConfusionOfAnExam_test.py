import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2024_maximize_the_confusion_of_an_exam/python'))

import pytest

from Solution2024_MaximizeTheConfusionOfAnExam import Solution2024_MaximizeTheConfusionOfAnExam


def test_example1():
    assert Solution2024_MaximizeTheConfusionOfAnExam().maxConsecutiveAnswers('TTFF', 2) == 4


def test_example2():
    assert Solution2024_MaximizeTheConfusionOfAnExam().maxConsecutiveAnswers('TFFT', 1) == 3


def test_example3():
    assert Solution2024_MaximizeTheConfusionOfAnExam().maxConsecutiveAnswers('TTFTTFTT', 1) == 5
