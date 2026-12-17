package sdk.pendo.io.r5;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.tensorflow.lite.schema.BuiltinOptions;
import sdk.pendo.io.e2.c0;
import sdk.pendo.io.e2.x;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.network.responses.converters.gson.PendoGsonRequestBodyConverter;
import sdk.pendo.io.w7.o;

/* JADX INFO: loaded from: classes10.dex */
class d extends c0 {
    private static final byte[] e = {BuiltinOptions.HardSwishOptions};
    private static final byte[] f = {BuiltinOptions.WhileOptions};
    private static final byte[] g = {BuiltinOptions.BitwiseXorOptions, BuiltinOptions.BitcastOptions, BuiltinOptions.SignOptions};
    private static final byte[] h = {BuiltinOptions.IfOptions, BuiltinOptions.DynamicUpdateSliceOptions, BuiltinOptions.SliceOptions, BuiltinOptions.SliceOptions, BuiltinOptions.SliceOptions, BuiltinOptions.SliceOptions};
    private static final int i = 6;
    private final File b;
    private final long c;
    private final long d;

    d(File file, long j, long j2) {
        this.b = file;
        this.c = j;
        this.d = j2;
    }

    @Override // sdk.pendo.io.e2.c0
    public long a() {
        return -1L;
    }

    @Override // sdk.pendo.io.e2.c0
    /* JADX INFO: renamed from: b */
    public x getB() {
        return PendoGsonRequestBodyConverter.JSON_MEDIA_TYPE;
    }

    @Override // sdk.pendo.io.e2.c0
    public void a(sdk.pendo.io.s2.e eVar) throws Throwable {
        RandomAccessFile randomAccessFile;
        int i2;
        int length;
        eVar.write(e);
        try {
            randomAccessFile = new RandomAccessFile(this.b.getPath(), "r");
            try {
                randomAccessFile.seek(this.c);
                long j = this.d - this.c;
                byte[] bArr = new byte[i + 65535];
                int i3 = 0;
                while (j > 0 && (i2 = randomAccessFile.read(bArr, i3, (int) Math.min(65536L, j))) != -1) {
                    j -= (long) i2;
                    int i4 = i3 + i2;
                    int i5 = j <= 0 ? i4 : i4 - (i - 1);
                    int i6 = 0;
                    while (i6 < i5) {
                        byte[] bArr2 = g;
                        if (o.a(bArr, i6, i4, bArr2)) {
                            eVar.writeByte(44);
                            length = bArr2.length;
                        } else {
                            byte[] bArr3 = h;
                            if (o.a(bArr, i6, i4, bArr3)) {
                                length = bArr3.length;
                            } else {
                                eVar.writeByte(bArr[i6]);
                                i6++;
                            }
                        }
                        i6 += length;
                    }
                    i3 = i4 - i6;
                    if (i3 > 0) {
                        System.arraycopy(bArr, i6, bArr, 0, i3);
                    }
                }
                try {
                    randomAccessFile.close();
                } catch (IOException e2) {
                    PendoLogger.w("AnalyticEventsRequestBody", "writeTo close failed: " + e2.getMessage());
                }
                eVar.write(f);
            } catch (Throwable th) {
                th = th;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e3) {
                        PendoLogger.w("AnalyticEventsRequestBody", "writeTo close failed: " + e3.getMessage());
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }
}
