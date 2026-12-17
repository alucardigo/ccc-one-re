package sdk.pendo.io.p0;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    public int a;
    public Object b;

    public e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        switch (this.a) {
            case -1:
                str = "END OF FILE";
                break;
            case 0:
                sb.append("VALUE(");
                sb.append(this.b);
                str = ")";
                break;
            case 1:
                str = "LEFT BRACE({)";
                break;
            case 2:
                str = "RIGHT BRACE(})";
                break;
            case 3:
                str = "LEFT SQUARE([)";
                break;
            case 4:
                str = "RIGHT SQUARE(])";
                break;
            case 5:
                str = "COMMA(,)";
                break;
            case 6:
                str = "COLON(:)";
                break;
            default:
                return sb.toString();
        }
        sb.append(str);
        return sb.toString();
    }
}
