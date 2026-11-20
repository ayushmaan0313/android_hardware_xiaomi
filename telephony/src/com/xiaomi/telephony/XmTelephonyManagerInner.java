/*
 * SPDX-FileCopyrightText: The PenguinOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.xiaomi.telephony;

import android.os.ResultReceiver;

/**
 * Stub of MIUI's modem message channel, used by the stock qti-telephony-common
 * and qcrilmsgtunnel. Without MIUI's telephony service every request fails,
 * which the callers treat as the message channel being unavailable.
 */
public class XmTelephonyManagerInner {
    private static final XmTelephonyManagerInner sInstance = new XmTelephonyManagerInner();

    private XmTelephonyManagerInner() {}

    public static XmTelephonyManagerInner getDefault() {
        return sInstance;
    }

    public boolean sendCommMsg(int slotId, int msgId, byte[] data, ResultReceiver receiver) {
        return false;
    }

    public byte[] sendCommMsgSync(int slotId, int msgId, byte[] data) {
        return null;
    }

    public boolean unRegisterCommMsgCallback(int slotId, int msgId, CommMsgCallback callback) {
        return false;
    }
}
