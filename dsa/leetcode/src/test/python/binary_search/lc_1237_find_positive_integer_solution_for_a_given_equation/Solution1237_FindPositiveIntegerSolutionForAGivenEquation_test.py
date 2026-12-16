import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1237_find_positive_integer_solution_for_a_given_equation/python'))

import pytest

from Solution1237_FindPositiveIntegerSolutionForAGivenEquation import Solution1237_FindPositiveIntegerSolutionForAGivenEquation


def test_example1():
    assert sorted(map(repr, Solution1237_FindPositiveIntegerSolutionForAGivenEquation().findSolution(1, 5))) == sorted(map(repr, [[1, 4], [2, 3], [3, 2], [4, 1]]))


def test_example2():
    assert sorted(map(repr, Solution1237_FindPositiveIntegerSolutionForAGivenEquation().findSolution(2, 5))) == sorted(map(repr, [[1, 5], [5, 1]]))
