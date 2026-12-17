package com.cccis.cccone.views.workFile.photoCapture.controller;

import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"UNABLE_TO_ADD_PHOTO_TITLE", "", "MAXIMUM_PHOTOS_REACHED_MESSAGE", "IMPORT_PHOTO_ERROR_MESSAGE", "IMPORT_PHOTO_OFFLINE_ERROR_MESSAGE", "PHOTO_CAPTURE_SESSION_SAVED_STATE_KEY", "REQUEST_IMAGE_CAPTURE", "", "REQUEST_IMAGE_GALLERY", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoCaptureControllerKt {
    public static final String IMPORT_PHOTO_ERROR_MESSAGE = "Failed to import one or more photos.";
    public static final String IMPORT_PHOTO_OFFLINE_ERROR_MESSAGE = "Unable to import from library while offline. Please connect to the internet and try again.";
    public static final String MAXIMUM_PHOTOS_REACHED_MESSAGE = "Maximum photo limit reached. Delete existing photo to capture a new one.";
    public static final String PHOTO_CAPTURE_SESSION_SAVED_STATE_KEY = "photoCaptureController.photoCaptureSession";
    public static final int REQUEST_IMAGE_CAPTURE = 3001;
    public static final int REQUEST_IMAGE_GALLERY = 3002;
    public static final String UNABLE_TO_ADD_PHOTO_TITLE = "Unable to Add Photo";
}
