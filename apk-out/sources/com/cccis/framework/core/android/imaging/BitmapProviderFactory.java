package com.cccis.framework.core.android.imaging;

import android.graphics.Bitmap;
import com.cccis.framework.core.common.async.AsyncProvider;

/* JADX INFO: loaded from: classes7.dex */
public interface BitmapProviderFactory {
    AsyncProvider<Bitmap> create(String str, boolean z);
}
