/*
 * SPDX-FileCopyrightText: The PenguinOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package android.net.wifi;

/**
 * Stub of MIUI's AmlMiuiWifiManager. The stock qti-telephony-common casts the
 * "AmlMiuiWifiService" system service to it and skips it when the service is
 * absent, as it is here; the class only has to resolve.
 */
public class AmlMiuiWifiManager {
    private AmlMiuiWifiManager() {}

    public void setSARLimit(int limit) {}

    public void getWifiHostapdXmIface(int iface) {}
}
