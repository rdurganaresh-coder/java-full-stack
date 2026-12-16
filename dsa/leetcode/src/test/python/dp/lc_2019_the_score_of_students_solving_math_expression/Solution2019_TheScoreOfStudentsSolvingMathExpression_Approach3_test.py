import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2019_the_score_of_students_solving_math_expression/python'))

import pytest

from Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3 import Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3


def test_example1():
    assert Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3().scoreOfStudents('7+3*1*2', [20, 13, 42]) == 7


def test_example2():
    assert Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3().scoreOfStudents('3+5*2', [13, 0, 10, 13, 13, 16, 16]) == 19


def test_example3():
    assert Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3().scoreOfStudents('6+0*1', [12, 9, 6, 4, 8, 6]) == 10
