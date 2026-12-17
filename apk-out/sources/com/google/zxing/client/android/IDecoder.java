package com.google.zxing.client.android;

import android.graphics.Bitmap;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Decoder.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/google/zxing/client/android/IDecoder;", "", "decodeImage", "Lcom/google/zxing/client/android/DecodeResult;", ContentType.Image.TYPE, "", "onDecoding", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "FrameworkZxing"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDecoder {
    DecodeResult decodeImage(byte[] image, Function1<? super Bitmap, Unit> onDecoding);
}
