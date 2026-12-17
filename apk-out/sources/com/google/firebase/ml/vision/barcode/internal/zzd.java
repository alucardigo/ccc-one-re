package com.google.firebase.ml.vision.barcode.internal;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.firebase.ml.vision.barcode.FirebaseVisionBarcode;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes8.dex */
public interface zzd {
    Rect getBoundingBox();

    FirebaseVisionBarcode.CalendarEvent getCalendarEvent();

    FirebaseVisionBarcode.ContactInfo getContactInfo();

    Point[] getCornerPoints();

    String getDisplayValue();

    FirebaseVisionBarcode.DriverLicense getDriverLicense();

    FirebaseVisionBarcode.Email getEmail();

    int getFormat();

    FirebaseVisionBarcode.GeoPoint getGeoPoint();

    FirebaseVisionBarcode.Phone getPhone();

    byte[] getRawBytes();

    String getRawValue();

    FirebaseVisionBarcode.Sms getSms();

    FirebaseVisionBarcode.UrlBookmark getUrl();

    int getValueType();

    FirebaseVisionBarcode.WiFi getWifi();
}
