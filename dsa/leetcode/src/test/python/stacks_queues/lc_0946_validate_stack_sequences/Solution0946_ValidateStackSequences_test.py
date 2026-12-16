import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0946_validate_stack_sequences/python'))

import pytest

from Solution0946_ValidateStackSequences import Solution0946_ValidateStackSequences


def test_example1():
    assert Solution0946_ValidateStackSequences().validateStackSequences([1, 2, 3, 4, 5], [4, 5, 3, 2, 1]) == True


def test_example2():
    assert Solution0946_ValidateStackSequences().validateStackSequences([1, 2, 3, 4, 5], [4, 3, 5, 1, 2]) == False
