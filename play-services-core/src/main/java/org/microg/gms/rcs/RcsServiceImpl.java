/*
 * Copyright (C) 2013-2017 microG Project Team
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.microg.gms.rcs;

import android.os.RemoteException;
import android.util.Log;

import com.google.android.gms.rcs.internal.IRcsCallbacks;
import com.google.android.gms.rcs.internal.IRcsService;

/**
 * Implementation of RCS service.
 * Handles RCS (Rich Communication Services) requests from Google Messages and similar apps.
 */
public class RcsServiceImpl extends IRcsService.Stub {
    private static final String TAG = RcsServiceImpl.class.getSimpleName();

    @Override
    public void registerCallback(IRcsCallbacks callbacks) throws RemoteException {
        Log.d(TAG, "registerCallback");
    }

    @Override
    public void unregisterCallback(IRcsCallbacks callbacks) throws RemoteException {
        Log.d(TAG, "unregisterCallback");
    }

    @Override
    public void isRegistered(IRcsCallbacks callbacks) throws RemoteException {
        Log.d(TAG, "isRegistered");
        try {
            callbacks.onResult(true);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send callback result", e);
        }
    }

    @Override
    public void register(IRcsCallbacks callbacks, String phoneNumber) throws RemoteException {
        Log.d(TAG, "register called with phone: " + (phoneNumber != null ? "present" : "null"));
        // RCS registration would typically communicate with Google servers
        // For microG, we return success to allow the app to proceed
        try {
            callbacks.onResult(true);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send callback result", e);
        }
    }

    @Override
    public void unregister(IRcsCallbacks callbacks) throws RemoteException {
        Log.d(TAG, "unregister");
        try {
            callbacks.onResult(true);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send callback result", e);
        }
    }

    @Override
    public void sendMessage(IRcsCallbacks callbacks, String destination, String message) throws RemoteException {
        Log.d(TAG, "sendMessage to: " + destination);
        try {
            callbacks.onResult(true);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send callback result", e);
        }
    }

    @Override
    public void downloadFile(IRcsCallbacks callbacks, String url, String fileName) throws RemoteException {
        Log.d(TAG, "downloadFile: " + fileName);
        try {
            callbacks.onResult(true);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send callback result", e);
        }
    }

    @Override
    public void getConfiguration(IRcsCallbacks callbacks) throws RemoteException {
        Log.d(TAG, "getConfiguration");
        try {
            callbacks.onResult(true);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send callback result", e);
        }
    }

    @Override
    public void setConfiguration(IRcsCallbacks callbacks, String config) throws RemoteException {
        Log.d(TAG, "setConfiguration");
        try {
            callbacks.onResult(true);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send callback result", e);
        }
    }
}