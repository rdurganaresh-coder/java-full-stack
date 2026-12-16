import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0752_open_the_lock/python'))

import pytest

from Solution0752_OpenTheLock_Approach1 import Solution0752_OpenTheLock_Approach1


def test_example1():
    assert Solution0752_OpenTheLock_Approach1().openLock(['0201', '0101', '0102', '1212', '2002'], '0202') == 6


def test_example2():
    assert Solution0752_OpenTheLock_Approach1().openLock(['8888'], '0009') == 1


def test_example3():
    assert Solution0752_OpenTheLock_Approach1().openLock(['8887', '8889', '8878', '8898', '8788', '8988', '7888', '9888'], '8888') == -1
