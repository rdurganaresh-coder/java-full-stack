import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_1441_build_an_array_with_stack_operations/python'))

import pytest

from Solution1441_BuildAnArrayWithStackOperations import Solution1441_BuildAnArrayWithStackOperations


def test_example1():
    assert Solution1441_BuildAnArrayWithStackOperations().buildArray([1, 3], 3) == ['Push', 'Push', 'Pop', 'Push']


def test_example2():
    assert Solution1441_BuildAnArrayWithStackOperations().buildArray([1, 2, 3], 3) == ['Push', 'Push', 'Push']


def test_example3():
    assert Solution1441_BuildAnArrayWithStackOperations().buildArray([1, 2], 4) == ['Push', 'Push']
