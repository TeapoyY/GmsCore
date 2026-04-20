package com.google.android.gms.rcs.internal;

import com.google.android.gms.rcs.internal.IRcsCallbacks;

/**
 * RCS Service interface for Rich Communication Services.
 */
interface IRcsService {
    /**
     * Register a callback listener for RCS events.
     */
    void registerCallback(IRcsCallbacks callbacks);

    /**
     * Unregister a callback listener.
     */
    void unregisterCallback(IRcsCallbacks callbacks);

    /**
     * Check if RCS is registered.
     */
    void isRegistered(IRcsCallbacks callbacks);

    /**
     * Register for RCS service with phone number.
     */
    void register(IRcsCallbacks callbacks, String phoneNumber);

    /**
     * Unregister from RCS service.
     */
    void unregister(IRcsCallbacks callbacks);

    /**
     * Send an RCS message.
     */
    void sendMessage(IRcsCallbacks callbacks, String destination, String message);

    /**
     * Download a file via RCS.
     */
    void downloadFile(IRcsCallbacks callbacks, String url, String fileName);

    /**
     * Get RCS configuration.
     */
    void getConfiguration(IRcsCallbacks callbacks);

    /**
     * Set RCS configuration.
     */
    void setConfiguration(IRcsCallbacks callbacks, String config);
}