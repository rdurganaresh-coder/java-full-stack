import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1478_allocate_mailboxes/python'))

import pytest

from Solution1478_AllocateMailboxes import Solution1478_AllocateMailboxes


def test_example1():
    assert Solution1478_AllocateMailboxes().minDistance([1, 4, 8, 10, 20], 3) == 5


def test_example2():
    assert Solution1478_AllocateMailboxes().minDistance([2, 3, 5, 12, 18], 2) == 9
