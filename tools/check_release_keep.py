#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""Verify that a minified (release) MiAuto APK still contains every class the injected
ICCOA SDK dex needs at runtime.

Background
----------
app/libs/icar-sdk.dex is appended to the APK *after* R8 has run, so R8 cannot see which
app-side classes the SDK reaches into. Upstream already shipped one startup crash from
this (NoClassDefFoundError: androidx.collection.ArrayMap). scripts/r8_keep_scan.py emits
the keep rules; this script checks the resulting APK actually honours them.

Method (same dex-table trick as r8_keep_scan.py)
------------------------------------------------
    external = type_ids(sdk)   - class_defs(sdk)          # SDK referenced but not defined
    program  = class_defs(debug APK) - class_defs(sdk)    # unminified app classes
    needed   = external & program                          # R8 could strip these

Then every class in `needed` must still be *defined* in the release APK's own dexes.
Anything in `needed - defined(release)` was renamed or removed by R8 and will blow up at
runtime with NoClassDefFoundError.

Usage
-----
    python tools/check_release_keep.py \\
        source/app/libs/icar-sdk.dex \\
        source/app/build/outputs/apk/github/debug/<debug>.apk \\
        source/app/build/outputs/apk/github/release/<release>.apk

Exit code 0 = OK, 1 = missing classes, 2 = bad arguments.
"""
import struct
import sys
import zipfile


def uleb128(b, off):
    result = 0
    shift = 0
    while True:
        byte = b[off]
        off += 1
        result |= (byte & 0x7F) << shift
        if not (byte & 0x80):
            break
        shift += 7
    return result, off


def dex_tables(b):
    """Return (all type descriptors, defined class descriptors) for one dex image."""
    class_defs_size, class_defs_off = struct.unpack_from('<II', b, 96)
    type_ids_size, type_ids_off = struct.unpack_from('<II', b, 64)
    string_ids_size, string_ids_off = struct.unpack_from('<II', b, 56)
    if type_ids_size == 0:
        return set(), set()

    type_ids = struct.unpack_from('<%dI' % type_ids_size, b, type_ids_off)
    string_ids = struct.unpack_from('<%dI' % string_ids_size, b, string_ids_off)

    def string_at(idx):
        off = string_ids[idx]
        _, p = uleb128(b, off)
        end = b.index(b'\x00', p)
        return b[p:end].decode('utf-8', 'replace')

    types = {string_at(t) for t in type_ids}
    defined = set()
    for i in range(class_defs_size):
        class_idx = struct.unpack_from('<I', b, class_defs_off + i * 32)[0]
        defined.add(string_at(type_ids[class_idx]))
    return types, defined


def iter_dex(path):
    if path.lower().endswith(('.apk', '.zip')):
        with zipfile.ZipFile(path) as z:
            for n in sorted(z.namelist(), key=lambda s: (len(s), s)):
                if n.startswith('classes') and n.endswith('.dex'):
                    yield n, z.read(n)
    else:
        with open(path, 'rb') as f:
            yield path, f.read()


def collect(path):
    types, defined = set(), set()
    for _, blob in iter_dex(path):
        t, d = dex_tables(blob)
        types |= t
        defined |= d
    return types, defined


def main(argv):
    if len(argv) < 4:
        print(__doc__)
        return 2
    sdk_path, debug_apk, release_apk = argv[1], argv[2], argv[3]

    sdk_types, sdk_defined = collect(sdk_path)
    _, dbg_defined = collect(debug_apk)
    _, rel_defined = collect(release_apk)

    dbg_defined -= sdk_defined          # the debug APK carries the injected SDK dex too
    rel_defined -= sdk_defined          # likewise for release

    external = {t for t in sdk_types if t not in sdk_defined}
    needed = sorted(external & dbg_defined)
    missing = [d for d in needed if d not in rel_defined]

    print('SDK dex        : %s' % sdk_path)
    print('  SDK types    : %d (%d defined, %d referenced)' % (len(sdk_types), len(sdk_defined), len(external)))
    print('debug APK      : %s  (%d app classes)' % (debug_apk, len(dbg_defined)))
    print('release APK    : %s  (%d app classes)' % (release_apk, len(rel_defined)))
    print()
    print('SDK-referenced app classes (must survive R8): %d' % len(needed))
    if missing:
        print('MISSING IN RELEASE: %d' % len(missing))
        for d in missing:
            print('  - %s' % d)
        return 1
    print('OK - all %d classes still defined in the release APK.' % len(needed))
    return 0


if __name__ == '__main__':
    sys.exit(main(sys.argv))
