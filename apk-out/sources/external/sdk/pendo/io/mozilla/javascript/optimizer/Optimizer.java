package external.sdk.pendo.io.mozilla.javascript.optimizer;

import external.sdk.pendo.io.mozilla.javascript.Node;
import external.sdk.pendo.io.mozilla.javascript.ObjArray;
import external.sdk.pendo.io.mozilla.javascript.ast.ScriptNode;

/* JADX INFO: loaded from: classes9.dex */
class Optimizer {
    static final int AnyType = 3;
    static final int NoType = 0;
    static final int NumberType = 1;
    private boolean inDirectCallFunction;
    private boolean parameterUsedInNumberContext;
    OptFunctionNode theFunction;

    Optimizer() {
    }

    private static void buildStatementList_r(Node node, ObjArray objArray) {
        int type = node.getType();
        if (type != 133 && type != 145 && type != 136 && type != 113) {
            objArray.add(node);
            return;
        }
        for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            buildStatementList_r(firstChild, objArray);
        }
    }

    private boolean convertParameter(Node node) {
        if (!this.inDirectCallFunction || node.getType() != 55) {
            return false;
        }
        if (!this.theFunction.isParameter(this.theFunction.getVarIndex(node))) {
            return false;
        }
        node.removeProp(8);
        return true;
    }

    private void markDCPNumberContext(Node node) {
        if (this.inDirectCallFunction && node.getType() == 55) {
            if (this.theFunction.isParameter(this.theFunction.getVarIndex(node))) {
                this.parameterUsedInNumberContext = true;
            }
        }
    }

    private void optimizeFunction(OptFunctionNode optFunctionNode) {
        if (optFunctionNode.fnode.requiresActivation()) {
            return;
        }
        this.inDirectCallFunction = optFunctionNode.isTargetOfDirectCall();
        this.theFunction = optFunctionNode;
        ObjArray objArray = new ObjArray();
        buildStatementList_r(optFunctionNode.fnode, objArray);
        int size = objArray.size();
        Node[] nodeArr = new Node[size];
        objArray.toArray(nodeArr);
        Block.runFlowAnalyzes(optFunctionNode, nodeArr);
        if (optFunctionNode.fnode.requiresActivation()) {
            return;
        }
        this.parameterUsedInNumberContext = false;
        for (int i = 0; i < size; i++) {
            rewriteForNumberVariables(nodeArr[i], 1);
        }
        optFunctionNode.setParameterNumberContext(this.parameterUsedInNumberContext);
    }

    private void rewriteAsObjectChildren(Node node, Node node2) {
        while (node2 != null) {
            Node next = node2.getNext();
            if (rewriteForNumberVariables(node2, 0) == 1 && !convertParameter(node2)) {
                node.removeChild(node2);
                Node node3 = new Node(153, node2);
                if (next == null) {
                    node.addChildToBack(node3);
                } else {
                    node.addChildBefore(node3, next);
                }
            }
            node2 = next;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0181  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:155:0x0233 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:157:0x024b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x024d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0251  */
    /* JADX WARN: Code duplicated, block: B:162:0x0257  */
    /* JADX WARN: Code duplicated, block: B:164:0x0266 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x0268  */
    /* JADX WARN: Code duplicated, block: B:167:0x026e  */
    /* JADX WARN: Code duplicated, block: B:169:0x027d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x0126  */
    /* JADX WARN: Code duplicated, block: B:86:0x012c  */
    private int rewriteForNumberVariables(Node node, int i) {
        Node firstChild;
        Node next;
        int iRewriteForNumberVariables;
        int iRewriteForNumberVariables2;
        Node next2;
        int iRewriteForNumberVariables3;
        int varIndex;
        int type = node.getType();
        if (type == 40) {
            node.putIntProp(8, 0);
            return 1;
        }
        if (type != 75) {
            if (type == 137) {
                if (rewriteForNumberVariables(node.getFirstChild(), 1) == 1) {
                    node.putIntProp(8, 0);
                }
                return 0;
            }
            if (type != 144) {
                if (type == 160) {
                    next2 = node.getFirstChild().getNext();
                    iRewriteForNumberVariables3 = rewriteForNumberVariables(next2, 1);
                    varIndex = this.theFunction.getVarIndex(node);
                    if (!this.inDirectCallFunction && this.theFunction.isParameter(varIndex)) {
                        if (iRewriteForNumberVariables3 != 1) {
                            return iRewriteForNumberVariables3;
                        }
                        if (convertParameter(next2)) {
                            markDCPNumberContext(next2);
                            return 0;
                        }
                        node.putIntProp(8, 0);
                        return 1;
                    }
                    if (this.theFunction.isNumberVar(varIndex)) {
                        if (iRewriteForNumberVariables3 == 1 && !convertParameter(next2)) {
                            node.removeChild(next2);
                            node.addChildToBack(new Node(153, next2));
                        }
                        return 0;
                    }
                    if (iRewriteForNumberVariables3 != 1) {
                        node.removeChild(next2);
                        node.addChildToBack(new Node(154, next2));
                    }
                } else {
                    if (type == 55) {
                        int varIndex2 = this.theFunction.getVarIndex(node);
                        if (this.inDirectCallFunction && this.theFunction.isParameter(varIndex2) && i == 1) {
                            node.putIntProp(8, 0);
                            return 1;
                        }
                        if (!this.theFunction.isNumberVar(varIndex2)) {
                            return 0;
                        }
                        node.putIntProp(8, 0);
                        return 1;
                    }
                    if (type == 56) {
                        next2 = node.getFirstChild().getNext();
                        iRewriteForNumberVariables3 = rewriteForNumberVariables(next2, 1);
                        varIndex = this.theFunction.getVarIndex(node);
                        if (!this.inDirectCallFunction) {
                        }
                        if (this.theFunction.isNumberVar(varIndex)) {
                            if (iRewriteForNumberVariables3 == 1) {
                                node.removeChild(next2);
                                node.addChildToBack(new Node(153, next2));
                            }
                            return 0;
                        }
                        if (iRewriteForNumberVariables3 != 1) {
                            node.removeChild(next2);
                            node.addChildToBack(new Node(154, next2));
                        }
                    } else if (type == 110 || type == 111) {
                        next2 = node.getFirstChild();
                        int iRewriteForNumberVariables4 = rewriteForNumberVariables(next2, 1);
                        if (next2.getType() != 55) {
                            if (next2.getType() == 36 || next2.getType() == 33) {
                                return iRewriteForNumberVariables4;
                            }
                            return 0;
                        }
                        if (iRewriteForNumberVariables4 != 1 || convertParameter(next2)) {
                            return 0;
                        }
                    } else {
                        switch (type) {
                            default:
                                switch (type) {
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        Node firstChild2 = node.getFirstChild();
                                        Node next3 = firstChild2.getNext();
                                        int iRewriteForNumberVariables5 = rewriteForNumberVariables(firstChild2, 1);
                                        int iRewriteForNumberVariables6 = rewriteForNumberVariables(next3, 1);
                                        markDCPNumberContext(firstChild2);
                                        markDCPNumberContext(next3);
                                        boolean zConvertParameter = convertParameter(firstChild2);
                                        boolean zConvertParameter2 = convertParameter(next3);
                                        if (zConvertParameter) {
                                            if (!zConvertParameter2 && iRewriteForNumberVariables6 == 1) {
                                                node.putIntProp(8, 2);
                                            }
                                        } else if (zConvertParameter2) {
                                            if (iRewriteForNumberVariables5 == 1) {
                                                node.putIntProp(8, 1);
                                            }
                                        } else if (iRewriteForNumberVariables5 == 1) {
                                            if (iRewriteForNumberVariables6 == 1) {
                                                node.putIntProp(8, 0);
                                            } else {
                                                node.putIntProp(8, 1);
                                            }
                                        } else if (iRewriteForNumberVariables6 == 1) {
                                            node.putIntProp(8, 2);
                                        }
                                        return 0;
                                    default:
                                        switch (type) {
                                            case 21:
                                                Node firstChild3 = node.getFirstChild();
                                                Node next4 = firstChild3.getNext();
                                                int iRewriteForNumberVariables7 = rewriteForNumberVariables(firstChild3, 1);
                                                int iRewriteForNumberVariables8 = rewriteForNumberVariables(next4, 1);
                                                boolean zConvertParameter3 = convertParameter(firstChild3);
                                                boolean zConvertParameter4 = convertParameter(next4);
                                                if (zConvertParameter3) {
                                                    if (!zConvertParameter4 && iRewriteForNumberVariables8 == 1) {
                                                        node.putIntProp(8, 2);
                                                    }
                                                } else if (zConvertParameter4) {
                                                    if (iRewriteForNumberVariables7 == 1) {
                                                        node.putIntProp(8, 1);
                                                    }
                                                } else if (iRewriteForNumberVariables7 == 1) {
                                                    if (iRewriteForNumberVariables8 == 1) {
                                                        node.putIntProp(8, 0);
                                                        return 1;
                                                    }
                                                    node.putIntProp(8, 1);
                                                } else if (iRewriteForNumberVariables8 == 1) {
                                                    node.putIntProp(8, 2);
                                                }
                                                return 0;
                                            case 22:
                                            case 23:
                                            case 24:
                                            case 25:
                                                break;
                                            default:
                                                switch (type) {
                                                    case 27:
                                                    case 28:
                                                    case 29:
                                                        next2 = node.getFirstChild();
                                                        if (rewriteForNumberVariables(next2, 1) != 1 || convertParameter(next2)) {
                                                            return 0;
                                                        }
                                                        break;
                                                    default:
                                                        switch (type) {
                                                            case 36:
                                                                Node firstChild4 = node.getFirstChild();
                                                                Node next5 = firstChild4.getNext();
                                                                if (rewriteForNumberVariables(firstChild4, 1) == 1 && !convertParameter(firstChild4)) {
                                                                    node.removeChild(firstChild4);
                                                                    node.addChildToFront(new Node(153, firstChild4));
                                                                }
                                                                if (rewriteForNumberVariables(next5, 1) == 1 && !convertParameter(next5)) {
                                                                    node.putIntProp(8, 2);
                                                                }
                                                                return 0;
                                                            case 37:
                                                                break;
                                                            case 38:
                                                                Node firstChild5 = node.getFirstChild();
                                                                rewriteAsObjectChildren(firstChild5, firstChild5.getFirstChild());
                                                                Node next6 = firstChild5.getNext();
                                                                if (((OptFunctionNode) node.getProp(9)) != null) {
                                                                    while (next6 != null) {
                                                                        if (rewriteForNumberVariables(next6, 1) == 1) {
                                                                            markDCPNumberContext(next6);
                                                                        }
                                                                        next6 = next6.getNext();
                                                                    }
                                                                } else {
                                                                    rewriteAsObjectChildren(node, next6);
                                                                }
                                                                return 0;
                                                            default:
                                                                rewriteAsObjectChildren(node, node.getFirstChild());
                                                                return 0;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    case 18:
                                    case 19:
                                        firstChild = node.getFirstChild();
                                        next = firstChild.getNext();
                                        iRewriteForNumberVariables = rewriteForNumberVariables(firstChild, 1);
                                        iRewriteForNumberVariables2 = rewriteForNumberVariables(next, 1);
                                        markDCPNumberContext(firstChild);
                                        markDCPNumberContext(next);
                                        if (iRewriteForNumberVariables != 1) {
                                            if (iRewriteForNumberVariables2 != 1) {
                                                return 3;
                                            }
                                            if (!convertParameter(firstChild)) {
                                                node.removeChild(firstChild);
                                                node.addChildToFront(new Node(154, firstChild));
                                                node.putIntProp(8, 0);
                                            }
                                            return 1;
                                        }
                                        if (iRewriteForNumberVariables2 == 1) {
                                            node.putIntProp(8, 0);
                                            return 1;
                                        }
                                        if (!convertParameter(next)) {
                                            node.removeChild(next);
                                            node.addChildToBack(new Node(154, next));
                                            node.putIntProp(8, 0);
                                        }
                                        return 1;
                                }
                            case 9:
                            case 10:
                            case 11:
                                firstChild = node.getFirstChild();
                                next = firstChild.getNext();
                                iRewriteForNumberVariables = rewriteForNumberVariables(firstChild, 1);
                                iRewriteForNumberVariables2 = rewriteForNumberVariables(next, 1);
                                markDCPNumberContext(firstChild);
                                markDCPNumberContext(next);
                                if (iRewriteForNumberVariables != 1) {
                                    if (iRewriteForNumberVariables2 != 1) {
                                        return 3;
                                    }
                                    if (!convertParameter(firstChild)) {
                                        node.removeChild(firstChild);
                                        node.addChildToFront(new Node(154, firstChild));
                                        node.putIntProp(8, 0);
                                    }
                                    return 1;
                                }
                                if (iRewriteForNumberVariables2 == 1) {
                                    node.putIntProp(8, 0);
                                    return 1;
                                }
                                if (!convertParameter(next)) {
                                    node.removeChild(next);
                                    node.addChildToBack(new Node(154, next));
                                    node.putIntProp(8, 0);
                                }
                                return 1;
                        }
                    }
                }
                node.putIntProp(8, 0);
                markDCPNumberContext(next2);
                return 1;
            }
            Node firstChild6 = node.getFirstChild();
            Node next7 = firstChild6.getNext();
            Node next8 = next7.getNext();
            if (rewriteForNumberVariables(firstChild6, 1) == 1 && !convertParameter(firstChild6)) {
                node.removeChild(firstChild6);
                node.addChildToFront(new Node(153, firstChild6));
            }
            if (rewriteForNumberVariables(next7, 1) == 1 && !convertParameter(next7)) {
                node.putIntProp(8, 1);
            }
            if (rewriteForNumberVariables(next8, 1) == 1 && !convertParameter(next8)) {
                node.removeChild(next8);
                node.addChildToBack(new Node(153, next8));
            }
            return 0;
        }
        firstChild = node.getFirstChild();
        next = firstChild.getNext();
        iRewriteForNumberVariables = rewriteForNumberVariables(firstChild, 1);
        iRewriteForNumberVariables2 = rewriteForNumberVariables(next, 1);
        markDCPNumberContext(firstChild);
        markDCPNumberContext(next);
        if (iRewriteForNumberVariables != 1) {
            if (iRewriteForNumberVariables2 != 1) {
                return 3;
            }
            if (!convertParameter(firstChild)) {
                node.removeChild(firstChild);
                node.addChildToFront(new Node(154, firstChild));
                node.putIntProp(8, 0);
            }
            return 1;
        }
        if (iRewriteForNumberVariables2 == 1) {
            node.putIntProp(8, 0);
            return 1;
        }
        if (!convertParameter(next)) {
            node.removeChild(next);
            node.addChildToBack(new Node(154, next));
            node.putIntProp(8, 0);
        }
        return 1;
    }

    void optimize(ScriptNode scriptNode) {
        int functionCount = scriptNode.getFunctionCount();
        for (int i = 0; i != functionCount; i++) {
            optimizeFunction(OptFunctionNode.get(scriptNode, i));
        }
    }
}
