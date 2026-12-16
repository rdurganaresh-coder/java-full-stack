import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0468_validate_ip_address/python'))

import pytest

from Solution0468_ValidateIpAddress_Approach3 import Solution0468_ValidateIpAddress_Approach3


def test_example1():
    assert Solution0468_ValidateIpAddress_Approach3().validIPAddress('172.16.254.1') == 'IPv4'


def test_example2():
    assert Solution0468_ValidateIpAddress_Approach3().validIPAddress('2001:0db8:85a3:0:0:8A2E:0370:7334') == 'IPv6'


def test_example3():
    assert Solution0468_ValidateIpAddress_Approach3().validIPAddress('256.256.256.256') == 'Neither'
