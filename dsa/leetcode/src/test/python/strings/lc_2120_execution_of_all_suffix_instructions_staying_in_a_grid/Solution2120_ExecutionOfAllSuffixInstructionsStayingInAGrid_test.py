import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid/python'))

import pytest

from Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid import Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid


def test_example1():
    assert Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid().executeInstructions(3, [0, 1], 'RRDDLU') == [1, 5, 4, 3, 1, 0]


def test_example2():
    assert Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid().executeInstructions(2, [1, 1], 'LURD') == [4, 1, 0, 0]


def test_example3():
    assert Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid().executeInstructions(1, [0, 0], 'LRUD') == [0, 0, 0, 0]
