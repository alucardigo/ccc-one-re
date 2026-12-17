package external.sdk.pendo.io.mozilla.javascript.ast;

/* JADX INFO: loaded from: classes9.dex */
public class EmptyStatement extends AstNode {
    public EmptyStatement() {
        this.type = 132;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ast.AstNode
    public String toSource(int i) {
        return makeIndent(i) + ";\n";
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ast.AstNode
    public void visit(NodeVisitor nodeVisitor) {
        nodeVisitor.visit(this);
    }

    public EmptyStatement(int i) {
        super(i);
        this.type = 132;
    }

    public EmptyStatement(int i, int i2) {
        super(i, i2);
        this.type = 132;
    }
}
