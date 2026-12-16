import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1467_probability_of_a_two_boxes_having_the_same_number_of_distinct/python'))

import pytest

from Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3 import Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3


def test_example1():
    assert Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3().getProbability([1, 1]) == pytest.approx(1.0, abs=1e-5)


def test_example2():
    assert Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3().getProbability([2, 1, 1]) == pytest.approx(0.66667, abs=1e-5)


def test_example3():
    assert Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3().getProbability([1, 2, 1, 2]) == pytest.approx(0.6, abs=1e-5)
