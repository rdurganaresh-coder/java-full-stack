import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2385_amount_of_time_for_binary_tree_to_be_infected/python'))

import pytest

from Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2 import Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2


def test_example1():
    assert Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2().amountOfTime([1, 5, 3, None, 4, 10, 6, 9, 2], 3) == 4


def test_example2():
    assert Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2().amountOfTime([1], 1) == 0
