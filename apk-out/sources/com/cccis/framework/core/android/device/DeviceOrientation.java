package com.cccis.framework.core.android.device;

import com.cccis.cccone.constants.Strings;

/* JADX INFO: loaded from: classes7.dex */
public enum DeviceOrientation {
    Unknown,
    Portrait,
    PortraitUpsideDown,
    LandscapeLeft,
    LandscapeRight,
    FaceUp,
    FaceDown;

    public boolean isLandscape() {
        return this == LandscapeLeft || this == LandscapeRight;
    }

    public boolean isPortrait() {
        return this == Portrait || this == PortraitUpsideDown;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (this) {
            case Unknown:
                return Strings.UNKNOWN_STRING;
            case Portrait:
                return "Portrait";
            case PortraitUpsideDown:
                return "Portrait UpsideDown";
            case LandscapeLeft:
                return "Landscape Left";
            case LandscapeRight:
                return "Landscape Right";
            case FaceUp:
                return "Face Up";
            case FaceDown:
                return "Face Down";
            default:
                return "";
        }
    }
}
