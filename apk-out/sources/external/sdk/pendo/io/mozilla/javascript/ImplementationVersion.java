package external.sdk.pendo.io.mozilla.javascript;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

/* JADX INFO: loaded from: classes9.dex */
public class ImplementationVersion {
    private static final ImplementationVersion version = new ImplementationVersion();
    private String versionString;

    private ImplementationVersion() {
        try {
            Enumeration<URL> resources = ImplementationVersion.class.getClassLoader().getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                try {
                    InputStream inputStreamOpenStream = FirebasePerfUrlConnection.openStream(resources.nextElement());
                    try {
                        Attributes mainAttributes = new Manifest(inputStreamOpenStream).getMainAttributes();
                        if ("Mozilla Rhino".equals(mainAttributes.getValue("Implementation-Title"))) {
                            StringBuilder sb = new StringBuilder(23);
                            sb.append("Rhino ");
                            sb.append(mainAttributes.getValue("Implementation-Version"));
                            String value = mainAttributes.getValue("Built-Date");
                            if (value != null) {
                                String strReplaceAll = value.replaceAll("-", ServerSentEventKt.SPACE);
                                sb.append(' ');
                                sb.append(strReplaceAll);
                            }
                            this.versionString = sb.toString();
                            if (inputStreamOpenStream != null) {
                                inputStreamOpenStream.close();
                                return;
                            }
                            return;
                        }
                        if (inputStreamOpenStream != null) {
                            inputStreamOpenStream.close();
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            if (inputStreamOpenStream != null) {
                                try {
                                    inputStreamOpenStream.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (IOException unused) {
                    continue;
                }
                continue;
            }
            this.versionString = "Rhino Snapshot";
        } catch (IOException unused2) {
        }
    }

    public static String get() {
        return version.versionString;
    }
}
