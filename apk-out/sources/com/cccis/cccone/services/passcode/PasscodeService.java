package com.cccis.cccone.services.passcode;

/* JADX INFO: loaded from: classes6.dex */
public interface PasscodeService {
    boolean clearPasscode();

    String getPasscode();

    boolean hasPinLoggedIn();

    void invalidateLastPinLogin();

    boolean isPasscodeValid(String str);

    boolean passcodeExists();

    void pinLogout(boolean z);

    void setPasscode(String str);

    void timestampPinCodeLogin();
}
