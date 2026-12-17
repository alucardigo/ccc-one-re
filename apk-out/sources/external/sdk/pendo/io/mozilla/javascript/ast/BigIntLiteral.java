package external.sdk.pendo.io.mozilla.javascript.ast;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes9.dex */
public class BigIntLiteral extends AstNode {
    private BigInteger bigInt;
    private String value;

    public BigIntLiteral() {
        this.type = 83;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Node
    public BigInteger getBigInt() {
        return this.bigInt;
    }

    public String getValue() {
        return this.value;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Node
    public void setBigInt(BigInteger bigInteger) {
        this.bigInt = bigInteger;
    }

    public void setValue(String str) {
        assertNotNull(str);
        this.value = str;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ast.AstNode
    public String toSource(int i) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(makeIndent(i));
        if (this.bigInt == null) {
            str = "<null>";
        } else {
            str = this.bigInt.toString() + "n";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ast.AstNode
    public void visit(NodeVisitor nodeVisitor) {
        nodeVisitor.visit(this);
    }

    public BigIntLiteral(int i) {
        super(i);
        this.type = 83;
    }

    public BigIntLiteral(int i, int i2) {
        super(i, i2);
        this.type = 83;
    }

    public BigIntLiteral(int i, String str) {
        super(i);
        this.type = 83;
        setValue(str);
        setLength(str.length());
    }

    public BigIntLiteral(int i, String str, BigInteger bigInteger) {
        this(i, str);
        setBigInt(bigInteger);
    }
}
