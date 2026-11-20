/*
 * SPDX-FileCopyrightText: The PenguinOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.internal.telephony.data;

/**
 * Stub of MIUI's phone switcher hook, called by the stock qti-telephony-common
 * (QtiPhoneSwitcher.updatePreferredDataPhoneId). Returning false leaves the
 * preferred data phone to the Qualcomm logic, as on a non-MIUI system.
 */
public class MiuiPhoneSwitcherStub {
    public interface IMiuiPhoneSwitcher {
        boolean updatePreferredDataPhoneId();
    }

    private static final IMiuiPhoneSwitcher sDefault = () -> false;

    private MiuiPhoneSwitcherStub() {}

    public static IMiuiPhoneSwitcher get() {
        return sDefault;
    }
}
