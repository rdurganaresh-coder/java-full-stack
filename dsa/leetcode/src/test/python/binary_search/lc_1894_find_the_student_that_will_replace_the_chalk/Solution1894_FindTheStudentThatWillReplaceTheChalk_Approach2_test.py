import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1894_find_the_student_that_will_replace_the_chalk/python'))

import pytest

from Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2 import Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2


def test_example1():
    assert Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2().chalkReplacer([5, 1, 5], 22) == 0


def test_example2():
    assert Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2().chalkReplacer([3, 4, 1, 2], 25) == 1
