import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1169_invalid_transactions/python'))

import pytest

from Solution1169_InvalidTransactions import Solution1169_InvalidTransactions


def test_example1():
    assert sorted(map(repr, Solution1169_InvalidTransactions().invalidTransactions(['alice,20,800,mtv', 'alice,50,100,beijing']))) == sorted(map(repr, ['alice,20,800,mtv', 'alice,50,100,beijing']))


def test_example2():
    assert sorted(map(repr, Solution1169_InvalidTransactions().invalidTransactions(['alice,20,800,mtv', 'alice,50,1200,mtv']))) == sorted(map(repr, ['alice,50,1200,mtv']))


def test_example3():
    assert sorted(map(repr, Solution1169_InvalidTransactions().invalidTransactions(['alice,20,800,mtv', 'bob,50,1200,mtv']))) == sorted(map(repr, ['bob,50,1200,mtv']))
