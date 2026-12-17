package sdk.pendo.io.p0;

/* JADX INFO: loaded from: classes10.dex */
public class c extends Exception {
    private int a;
    private Object b;
    private int c;

    public c(int i, int i2, Object obj) {
        this.c = i;
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = this.a;
        if (i == 0) {
            sb.append("Unexpected character (");
            sb.append(this.b);
            str = ") at position ";
        } else {
            if (i != 1) {
                if (i != 2) {
                    str = "Unknown error at position ";
                } else {
                    sb.append("Unexpected exception at position ");
                    sb.append(this.c);
                    sb.append(": ");
                    sb.append(this.b);
                }
                return sb.toString();
            }
            sb.append("Unexpected token ");
            sb.append(this.b);
            str = " at position ";
        }
        sb.append(str);
        sb.append(this.c);
        sb.append(".");
        return sb.toString();
    }
}
