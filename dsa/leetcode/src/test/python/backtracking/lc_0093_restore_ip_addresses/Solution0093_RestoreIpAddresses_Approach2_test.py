import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0093_restore_ip_addresses/python'))

import pytest

from Solution0093_RestoreIpAddresses_Approach2 import Solution0093_RestoreIpAddresses_Approach2


def test_example1():
    assert sorted(map(repr, Solution0093_RestoreIpAddresses_Approach2().restoreIpAddresses('25525511135'))) == sorted(map(repr, ['255.255.11.135', '255.255.111.35']))


def test_example2():
    assert sorted(map(repr, Solution0093_RestoreIpAddresses_Approach2().restoreIpAddresses('0000'))) == sorted(map(repr, ['0.0.0.0']))


def test_example3():
    assert sorted(map(repr, Solution0093_RestoreIpAddresses_Approach2().restoreIpAddresses('101023'))) == sorted(map(repr, ['1.0.10.23', '1.0.102.3', '10.1.0.23', '10.10.2.3', '101.0.2.3']))
