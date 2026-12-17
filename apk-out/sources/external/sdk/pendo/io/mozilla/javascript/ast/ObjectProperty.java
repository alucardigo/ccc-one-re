package external.sdk.pendo.io.mozilla.javascript.ast;

import external.sdk.pendo.io.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes9.dex */
public class ObjectProperty extends InfixExpression {
    public ObjectProperty() {
        this.type = 107;
    }

    public boolean isGetterMethod() {
        return this.type == 155;
    }

    public boolean isMethod() {
        return isGetterMethod() || isSetterMethod() || isNormalMethod();
    }

    public boolean isNormalMethod() {
        return this.type == 167;
    }

    public boolean isSetterMethod() {
        return this.type == 156;
    }

    public void setIsGetterMethod() {
        this.type = 155;
    }

    public void setIsNormalMethod() {
        this.type = Token.METHOD;
    }

    public void setIsSetterMethod() {
        this.type = 156;
    }

    public void setNodeType(int i) {
        if (i == 107 || i == 155 || i == 156 || i == 167) {
            setType(i);
        } else {
            throw new IllegalArgumentException("invalid node type: " + i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    @Override // external.sdk.pendo.io.mozilla.javascript.ast.InfixExpression, external.sdk.pendo.io.mozilla.javascript.ast.AstNode
    public String toSource(int i) {
        String str;
        StringBuilder sb = new StringBuilder("\n");
        int i2 = i + 1;
        sb.append(makeIndent(i2));
        if (!isGetterMethod()) {
            str = isSetterMethod() ? "set " : "get ";
            AstNode astNode = this.left;
            if (getType() == 107) {
                i = 0;
            }
            sb.append(astNode.toSource(i));
            if (this.type == 107) {
                sb.append(": ");
            }
            AstNode astNode2 = this.right;
            if (getType() == 107) {
                i2 = 0;
            }
            sb.append(astNode2.toSource(i2));
            return sb.toString();
        }
        sb.append(str);
        AstNode astNode3 = this.left;
        if (getType() == 107) {
            i = 0;
        }
        sb.append(astNode3.toSource(i));
        if (this.type == 107) {
            sb.append(": ");
        }
        AstNode astNode4 = this.right;
        if (getType() == 107) {
            i2 = 0;
        }
        sb.append(astNode4.toSource(i2));
        return sb.toString();
    }

    public ObjectProperty(int i) {
        super(i);
        this.type = 107;
    }

    public ObjectProperty(int i, int i2) {
        super(i, i2);
        this.type = 107;
    }
}
