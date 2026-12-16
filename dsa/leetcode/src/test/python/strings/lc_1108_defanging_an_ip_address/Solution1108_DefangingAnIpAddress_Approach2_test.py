import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1108_defanging_an_ip_address/python'))

import pytest

from Solution1108_DefangingAnIpAddress_Approach2 import Solution1108_DefangingAnIpAddress_Approach2


def test_example1():
    assert Solution1108_DefangingAnIpAddress_Approach2().defangIPaddr('1.1.1.1') == '1[.]1[.]1[.]1'


def test_example2():
    assert Solution1108_DefangingAnIpAddress_Approach2().defangIPaddr('255.100.50.0') == '255[.]100[.]50[.]0'
