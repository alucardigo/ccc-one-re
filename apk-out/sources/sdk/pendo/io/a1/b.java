package sdk.pendo.io.a1;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public static String a(Throwable th) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            sb.append(th);
            if (th.getCause() == null) {
                return sb.toString();
            }
            th = th.getCause();
            sb.append("; caused by: ");
        }
    }

    public static String a(Throwable th, Class cls) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        while (th != null) {
            if (!z) {
                sb.append("; caused by: ");
            }
            sb.append(th);
            sb.append(" at ");
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(cls.getName())) {
                    sb.append("...omitted...");
                    break;
                }
                sb.append(stackTraceElement);
                sb.append("; ");
            }
            th = th.getCause();
            z = false;
        }
        return sb.toString();
    }
}
