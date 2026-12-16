import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0486_predict_the_winner/python'))

import pytest

from Solution0486_PredictTheWinner_Approach2 import Solution0486_PredictTheWinner_Approach2


def test_example1():
    assert Solution0486_PredictTheWinner_Approach2().predictTheWinner([1, 5, 2]) == False


def test_example2():
    assert Solution0486_PredictTheWinner_Approach2().predictTheWinner([1, 5, 233, 7]) == True
