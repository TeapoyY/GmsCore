package com.google.android.gms.rcs.internal;

import com.google.android.gms.rcs.internal.IRcsCallbacks;

/**
 * Callbacks interface for RCS service operations.
 */
oneway interface IRcsCallbacks {
    /**
     * Called with the result of an RCS operation.
     */
    void onResult(boolean success);

    /**
     * Called with an error result.
     */
    void onError(int errorCode);
}