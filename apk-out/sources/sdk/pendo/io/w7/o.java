package sdk.pendo.io.w7;

import android.content.Context;
import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
public class o {

    public interface a {
        void a(long j);
    }

    public static void a(File file) {
        try {
            try {
                RandomAccessFile randomAccessFileA = a(file, "rwd");
                if (randomAccessFileA != null) {
                    randomAccessFileA.setLength(0L);
                } else {
                    PendoLogger.d("Could not clear buffer file due to an IOException and it being null.", new Object[0]);
                }
                a(randomAccessFileA);
            } catch (Exception e) {
                PendoLogger.e(e, e.getMessage(), new Object[0]);
                a((Closeable) null);
            }
        } catch (Throwable th) {
            a((Closeable) null);
            throw th;
        }
    }

    public static boolean b(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            File file = new File(context.getCacheDir(), str);
            if (file.exists()) {
                return file.delete();
            }
        }
        return false;
    }

    public static synchronized boolean c(Context context, String str) {
        boolean zDelete;
        if (context != null) {
            try {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        zDelete = a(context, str).delete();
                        if (zDelete) {
                            PendoLogger.i("Deleted cache file.", new Object[0]);
                        } else {
                            PendoLogger.w("Could not delete the file!", new Object[0]);
                        }
                    }
                } catch (IOException e) {
                    PendoLogger.e(e, "Could not delete the file!", "file: " + str);
                    return false;
                }
            } catch (Exception e2) {
                PendoLogger.e(e2, e2.getMessage(), "file: " + str);
                return false;
            }
        }
        throw new sdk.pendo.io.y5.i("Could not delete the file! check context/filename ");
        return zDelete;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00b6: MOVE (r0 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:49:0x00b6 */
    public static String d(Context context, String str) throws Throwable {
        IOException e;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        InputStreamReader inputStreamReader3 = null;
        if (context == null || TextUtils.isEmpty(str) || !new File(context.getFilesDir(), str).exists()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput(str);
            try {
                try {
                    inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput, Charset.forName(Key.STRING_CHARSET_NAME));
                    try {
                        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        }
                        bufferedReader.close();
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (Exception e2) {
                            PendoLogger.w(e2, e2.getMessage(), new Object[0]);
                        }
                        try {
                            inputStreamReader.close();
                        } catch (IOException e3) {
                            PendoLogger.w(e3, e3.getMessage(), new Object[0]);
                        }
                    } catch (IOException e4) {
                        e = e4;
                        PendoLogger.e(e, e.getMessage(), "error reading: " + str);
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (Exception e5) {
                            PendoLogger.w(e5, e5.getMessage(), new Object[0]);
                        }
                        try {
                            inputStreamReader.close();
                        } catch (IOException e6) {
                            PendoLogger.w(e6, e6.getMessage(), new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStreamReader3 = inputStreamReader2;
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (Exception e7) {
                        PendoLogger.w(e7, e7.getMessage(), new Object[0]);
                    }
                    try {
                        inputStreamReader3.close();
                        throw th;
                    } catch (IOException e8) {
                        PendoLogger.w(e8, e8.getMessage(), new Object[0]);
                        throw th;
                    }
                }
            } catch (IOException e9) {
                e = e9;
                inputStreamReader = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStreamOpenFileInput.close();
                inputStreamReader3.close();
                throw th;
            }
            if (!TextUtils.isEmpty(sb.toString())) {
                return sb.toString();
            }
            PendoLogger.i("No stored information", new Object[0]);
            return null;
        } catch (FileNotFoundException e10) {
            PendoLogger.e(e10, e10.getMessage(), "file: " + str + " not found");
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.BufferedReader] */
    public static String e(Context context, String str) throws Throwable {
        Throwable th;
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(context.getCacheDir(), (String) str);
        try {
            try {
                str = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charset.defaultCharset()));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = str.readLine();
                        if (line == null) {
                            String string = sb.toString();
                            try {
                                str.close();
                                return string;
                            } catch (IOException unused) {
                                PendoLogger.e("FileUtils - Unable to close cache file", new Object[0]);
                                return string;
                            }
                        }
                        sb.append(line);
                    }
                } catch (FileNotFoundException unused2) {
                    try {
                        if (file.createNewFile()) {
                            PendoLogger.i("FileUtils - file has been created", new Object[0]);
                        }
                    } catch (IOException unused3) {
                        PendoLogger.e("FileUtils - Error occurred while create cache file", new Object[0]);
                    }
                    if (str != 0) {
                        try {
                            str.close();
                        } catch (IOException unused4) {
                            PendoLogger.e("FileUtils - Unable to close cache file", new Object[0]);
                        }
                    }
                    return null;
                } catch (Exception unused5) {
                    PendoLogger.e("FileUtils - Error occurred while reading cache file", new Object[0]);
                    if (str != 0) {
                        try {
                            str.close();
                        } catch (IOException unused6) {
                            PendoLogger.e("FileUtils - Unable to close cache file", new Object[0]);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (str != 0) {
                    try {
                        str.close();
                    } catch (IOException unused7) {
                        PendoLogger.e("FileUtils - Unable to close cache file", new Object[0]);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused8) {
            str = 0;
        } catch (Exception unused9) {
            str = 0;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
            if (str != 0) {
                str.close();
            }
            throw th;
        }
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                PendoLogger.w("FileUils->", "closeFile, " + e.getMessage());
            }
        }
    }

    public static long b(File file, byte[] bArr) {
        return a(file, bArr, 0L);
    }

    public static long c(File file, byte[] bArr) {
        if (file == null || bArr == null || bArr.length == 0) {
            return -1L;
        }
        RandomAccessFile randomAccessFileA = null;
        try {
            try {
                randomAccessFileA = a(file, "r");
                if (randomAccessFileA != null) {
                    long length = randomAccessFileA.length();
                    int length2 = bArr.length;
                    int i = length2 - 1;
                    byte[] bArr2 = new byte[length2 - (-65535)];
                    long j = length;
                    while (j > 0) {
                        long jMax = Math.max(0L, j - 65536);
                        int i2 = (int) (j - jMax);
                        int iMin = (int) Math.min(i, length - j);
                        randomAccessFileA.seek(jMax);
                        int i3 = iMin + i2;
                        randomAccessFileA.readFully(bArr2, 0, i3);
                        for (int i4 = i2 - 1; i4 >= 0; i4--) {
                            if (bArr.length + i4 <= i3 && a(bArr2, i4, bArr)) {
                                return jMax + ((long) i4);
                            }
                        }
                        j = jMax;
                    }
                }
            } catch (Exception e) {
                PendoLogger.e(e, e.getMessage(), new Object[0]);
            }
            return -1L;
        } finally {
            a(randomAccessFileA);
        }
    }

    public static boolean d(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                if (file == null) {
                    PendoLogger.d("Could not write to file because of an IOException causing buffer file to be null.", new Object[0]);
                    a(fileOutputStream2);
                    return false;
                }
                fileOutputStream = new FileOutputStream(file.getPath(), true);
                try {
                    fileOutputStream.write(bArr);
                    a(fileOutputStream);
                    return true;
                } catch (Exception e) {
                    e = e;
                    fileOutputStream2 = fileOutputStream;
                    PendoLogger.e(e, e.getMessage(), "file: " + file.getAbsolutePath());
                    a(fileOutputStream2);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    a(fileOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
    }

    public static boolean a(File file, long j, long j2, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        RandomAccessFile randomAccessFile;
        if (file == null || file2 == null || j < 0 || j2 < j) {
            return false;
        }
        RandomAccessFile randomAccessFile2 = null;
        FileOutputStream fileOutputStream2 = null;
        randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file.getPath(), "r");
            try {
                fileOutputStream = new FileOutputStream(file2, false);
                try {
                    FileChannel channel = randomAccessFile.getChannel();
                    FileChannel channel2 = fileOutputStream.getChannel();
                    long j3 = j2 - j;
                    long j4 = j;
                    while (j3 > 0) {
                        long jTransferTo = channel.transferTo(j4, j3, channel2);
                        if (jTransferTo <= 0) {
                            break;
                        }
                        j4 += jTransferTo;
                        j3 -= jTransferTo;
                    }
                    boolean z = j3 == 0;
                    a(fileOutputStream);
                    a(randomAccessFile);
                    return z;
                } catch (Exception e) {
                    e = e;
                    randomAccessFile2 = randomAccessFile;
                    try {
                        PendoLogger.e(e, e.getMessage(), new Object[0]);
                        a(fileOutputStream);
                        a(randomAccessFile2);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        randomAccessFile = randomAccessFile2;
                        fileOutputStream2 = fileOutputStream;
                        a(fileOutputStream2);
                        a(randomAccessFile);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream;
                    a(fileOutputStream2);
                    a(randomAccessFile);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                a(fileOutputStream2);
                a(randomAccessFile);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            randomAccessFile = randomAccessFile2;
            fileOutputStream2 = fileOutputStream;
            a(fileOutputStream2);
            a(randomAccessFile);
            throw th;
        }
    }

    public static int a(File file, byte[] bArr) {
        int i;
        int i2 = 0;
        if (file == null || bArr == null || bArr.length == 0) {
            return 0;
        }
        RandomAccessFile randomAccessFileA = null;
        try {
            try {
                randomAccessFileA = a(file, "r");
                if (randomAccessFileA != null) {
                    byte[] bArr2 = new byte[bArr.length + 65535];
                    int i3 = 0;
                    i = 0;
                    while (true) {
                        try {
                            int i4 = randomAccessFileA.read(bArr2, i3, 65536);
                            if (i4 == -1) {
                                break;
                            }
                            int i5 = i3 + i4;
                            int length = (i5 - bArr.length) + 1;
                            int length2 = 0;
                            while (length2 < length) {
                                if (a(bArr2, length2, bArr)) {
                                    i++;
                                    length2 += bArr.length;
                                } else {
                                    length2++;
                                }
                            }
                            i3 = i5 - length2;
                            if (i3 > 0) {
                                System.arraycopy(bArr2, length2, bArr2, 0, i3);
                            }
                        } catch (Exception e) {
                            e = e;
                            PendoLogger.e(e, e.getMessage(), new Object[0]);
                            a(randomAccessFileA);
                            return i;
                        }
                    }
                    i2 = i;
                } else {
                    PendoLogger.d("Could not count occurrences because buffer file is null due to an IOException.", new Object[0]);
                }
                a(randomAccessFileA);
                return i2;
            } catch (Throwable th) {
                a((Closeable) null);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
    }

    public static File a(Context context, String str) throws sdk.pendo.io.y5.f {
        if (context == null || TextUtils.isEmpty(str)) {
            throw new sdk.pendo.io.y5.i("Cannot create cache file check context/filename ");
        }
        File file = new File(context.getFilesDir(), str);
        if (file.exists() || file.createNewFile()) {
            return file;
        }
        throw new sdk.pendo.io.y5.f("Cannot create cache file");
    }

    public static void a(Context context, byte[] bArr, String str) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                a(context, str);
                fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
                fileOutputStreamOpenFileOutput.write(bArr);
                fileOutputStreamOpenFileOutput.flush();
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e) {
                    PendoLogger.e(e, e.getMessage(), new Object[0]);
                }
            } catch (Throwable th) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e2) {
                        PendoLogger.e(e2, e2.getMessage(), new Object[0]);
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            PendoLogger.e(e3, e3.getMessage(), "file: " + str);
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e4) {
                    PendoLogger.e(e4, e4.getMessage(), new Object[0]);
                }
            }
        }
    }

    public static long a(File file, byte[] bArr, long j) {
        if (file == null || bArr == null || bArr.length == 0 || j < 0) {
            return -1L;
        }
        RandomAccessFile randomAccessFileA = null;
        try {
            try {
                randomAccessFileA = a(file, "r");
                if (randomAccessFileA != null) {
                    if (j < randomAccessFileA.length()) {
                        randomAccessFileA.seek(j);
                        byte[] bArr2 = new byte[bArr.length + 65535];
                        int i = 0;
                        while (true) {
                            int i2 = randomAccessFileA.read(bArr2, i, 65536);
                            if (i2 == -1) {
                                break;
                            }
                            int i3 = i + i2;
                            int length = (i3 - bArr.length) + 1;
                            int i4 = 0;
                            while (i4 < length) {
                                if (a(bArr2, i4, bArr)) {
                                    return j + ((long) i4);
                                }
                                i4++;
                            }
                            i = i3 - i4;
                            j += (long) i4;
                            if (i > 0) {
                                System.arraycopy(bArr2, i4, bArr2, 0, i);
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            } catch (Exception e) {
                PendoLogger.e(e, e.getMessage(), new Object[0]);
            }
            return -1L;
        } finally {
            a(randomAccessFileA);
        }
    }

    public static boolean a(byte[] bArr, int i, int i2, byte[] bArr2) {
        return bArr2.length + i <= i2 && a(bArr, i, bArr2);
    }

    private static boolean a(byte[] bArr, int i, byte[] bArr2) {
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static RandomAccessFile a(File file, String str) {
        if (file != null) {
            return new RandomAccessFile(file.getPath(), str);
        }
        return null;
    }

    public static String a(File file, long j, a aVar) {
        String strB = "";
        try {
            try {
                RandomAccessFile randomAccessFileA = a(file, "r");
                if (randomAccessFileA == null || j < 0) {
                    PendoLogger.d("Could not read from file because buffer file is null due to an IOException.", new Object[0]);
                } else {
                    byte[] bArr = new byte[(int) (randomAccessFileA.length() - j)];
                    randomAccessFileA.seek(j);
                    randomAccessFileA.readFully(bArr);
                    strB = a1.b(bArr);
                    if (j == 0 && aVar != null) {
                        aVar.a(randomAccessFileA.getFilePointer());
                    }
                }
                a(randomAccessFileA);
                return strB;
            } catch (Exception e) {
                PendoLogger.e(e, e.getMessage(), new Object[0]);
                a((Closeable) null);
                return "";
            }
        } catch (Throwable th) {
            a((Closeable) null);
            throw th;
        }
    }

    public static boolean a(File file, File file2) {
        if (file != null && file2 != null && file.exists()) {
            if (file.renameTo(file2)) {
                return true;
            }
            PendoLogger.w("FileUils->", "renameFile failed: " + file.getName() + " -> " + file2.getName());
        }
        return false;
    }

    public static boolean a(Context context, String str, String str2) {
        return a(context, str, str2, context.getCacheDir());
    }

    private static boolean a(Context context, String str, String str2, File file) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        File file2 = new File(file, str2);
        if (file2.exists() && file2.delete()) {
            PendoLogger.i("Logger", "file is removed");
        }
        try {
            File file3 = new File(file, str2);
            if (!file3.createNewFile()) {
                return true;
            }
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file3), Charset.forName(Key.STRING_CHARSET_NAME));
            outputStreamWriter.write(str);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            return true;
        } catch (IOException unused) {
            PendoLogger.e("Logger", "Error occurred while saveString2File log file");
            return true;
        }
    }
}
