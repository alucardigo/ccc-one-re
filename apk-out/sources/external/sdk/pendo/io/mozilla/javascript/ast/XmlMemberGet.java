package external.sdk.pendo.io.mozilla.javascript.ast;

/* JADX INFO: loaded from: classes9.dex */
public class XmlMemberGet extends InfixExpression {
    public XmlMemberGet() {
        this.type = 147;
    }

    private String dotsToString() {
        int type = getType();
        if (type == 112) {
            return ".";
        }
        if (type == 147) {
            return "..";
        }
        throw new IllegalArgumentException("Invalid type of XmlMemberGet: " + getType());
    }

    public XmlRef getMemberRef() {
        return (XmlRef) getRight();
    }

    public AstNode getTarget() {
        return getLeft();
    }

    public void setProperty(XmlRef xmlRef) {
        setRight(xmlRef);
    }

    public void setTarget(AstNode astNode) {
        setLeft(astNode);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ast.InfixExpression, external.sdk.pendo.io.mozilla.javascript.ast.AstNode
    public String toSource(int i) {
        return makeIndent(i) + getLeft().toSource(0) + dotsToString() + getRight().toSource(0);
    }

    public XmlMemberGet(int i) {
        super(i);
        this.type = 147;
    }

    public XmlMemberGet(int i, int i2) {
        super(i, i2);
        this.type = 147;
    }

    public XmlMemberGet(int i, int i2, AstNode astNode, XmlRef xmlRef) {
        super(i, i2, astNode, xmlRef);
        this.type = 147;
    }

    public XmlMemberGet(AstNode astNode, XmlRef xmlRef) {
        super(astNode, xmlRef);
        this.type = 147;
    }

    public XmlMemberGet(AstNode astNode, XmlRef xmlRef, int i) {
        super(147, astNode, xmlRef, i);
        this.type = 147;
    }
}
