package external.sdk.pendo.io.mozilla.javascript;

/* JADX INFO: loaded from: classes9.dex */
public class AccessorSlot extends Slot {
    private static final long serialVersionUID = 1677840254177335827L;
    transient Getter getter;
    transient Setter setter;

    static final class FunctionGetter implements Getter {
        final Object target;

        FunctionGetter(Object obj) {
            this.target = obj;
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.AccessorSlot.Getter
        public Function asGetterFunction(String str, Scriptable scriptable) {
            Object obj = this.target;
            if (obj instanceof Function) {
                return (Function) obj;
            }
            return null;
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.AccessorSlot.Getter
        public Object getValue(Scriptable scriptable) {
            Object obj = this.target;
            if (!(obj instanceof Function)) {
                return Undefined.instance;
            }
            Function function = (Function) obj;
            return function.call(Context.getContext(), function.getParentScope(), scriptable, ScriptRuntime.emptyArgs);
        }
    }

    static final class FunctionSetter implements Setter {
        final Object target;

        FunctionSetter(Object obj) {
            this.target = obj;
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.AccessorSlot.Setter
        public Function asSetterFunction(String str, Scriptable scriptable) {
            Object obj = this.target;
            if (obj instanceof Function) {
                return (Function) obj;
            }
            return null;
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.AccessorSlot.Setter
        public boolean setValue(Object obj, Scriptable scriptable, Scriptable scriptable2) {
            Object obj2 = this.target;
            if (!(obj2 instanceof Function)) {
                return true;
            }
            Function function = (Function) obj2;
            function.call(Context.getContext(), function.getParentScope(), scriptable2, new Object[]{obj});
            return true;
        }
    }

    interface Getter {
        Function asGetterFunction(String str, Scriptable scriptable);

        Object getValue(Scriptable scriptable);
    }

    static final class MemberBoxGetter implements Getter {
        final MemberBox member;

        MemberBoxGetter(MemberBox memberBox) {
            this.member = memberBox;
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.AccessorSlot.Getter
        public Function asGetterFunction(String str, Scriptable scriptable) {
            return this.member.asGetterFunction(str, scriptable);
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.AccessorSlot.Getter
        public Object getValue(Scriptable scriptable) {
            MemberBox memberBox = this.member;
            Object obj = memberBox.delegateTo;
            return obj == null ? memberBox.invoke(scriptable, ScriptRuntime.emptyArgs) : memberBox.invoke(obj, new Object[]{scriptable});
        }
    }

    static final class MemberBoxSetter implements Setter {
        final MemberBox member;

        MemberBoxSetter(MemberBox memberBox) {
            this.member = memberBox;
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.AccessorSlot.Setter
        public Function asSetterFunction(String str, Scriptable scriptable) {
            return this.member.asSetterFunction(str, scriptable);
        }

        @Override // external.sdk.pendo.io.mozilla.javascript.AccessorSlot.Setter
        public boolean setValue(Object obj, Scriptable scriptable, Scriptable scriptable2) {
            Context context = Context.getContext();
            Class<?>[] clsArr = this.member.argTypes;
            Object objConvertArg = FunctionObject.convertArg(context, scriptable2, obj, FunctionObject.getTypeTag(clsArr[clsArr.length - 1]));
            MemberBox memberBox = this.member;
            Object obj2 = memberBox.delegateTo;
            if (obj2 == null) {
                memberBox.invoke(scriptable2, new Object[]{objConvertArg});
            } else {
                memberBox.invoke(obj2, new Object[]{scriptable2, objConvertArg});
            }
            return true;
        }
    }

    interface Setter {
        Function asSetterFunction(String str, Scriptable scriptable);

        boolean setValue(Object obj, Scriptable scriptable, Scriptable scriptable2);
    }

    AccessorSlot(Slot slot) {
        super(slot);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    Function getGetterFunction(String str, Scriptable scriptable) {
        Getter getter = this.getter;
        if (getter == null) {
            return null;
        }
        return getter.asGetterFunction(str, scriptable);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0067, code lost:
    
        if (r8 != false) goto L38;
     */
    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    external.sdk.pendo.io.mozilla.javascript.ScriptableObject getPropertyDescriptor(external.sdk.pendo.io.mozilla.javascript.Context r8, external.sdk.pendo.io.mozilla.javascript.Scriptable r9) {
        /*
            r7 = this;
            external.sdk.pendo.io.mozilla.javascript.Scriptable r0 = r8.newObject(r9)
            external.sdk.pendo.io.mozilla.javascript.ScriptableObject r0 = (external.sdk.pendo.io.mozilla.javascript.ScriptableObject) r0
            int r1 = r7.getAttributes()
            int r8 = r8.getLanguageVersion()
            r2 = 200(0xc8, float:2.8E-43)
            r3 = 1
            r4 = 0
            if (r8 < r2) goto L16
            r8 = r3
            goto L17
        L16:
            r8 = r4
        L17:
            external.sdk.pendo.io.mozilla.javascript.AccessorSlot$Getter r2 = r7.getter
            if (r8 == 0) goto L32
            if (r2 != 0) goto L3e
            external.sdk.pendo.io.mozilla.javascript.AccessorSlot$Setter r2 = r7.setter
            if (r2 != 0) goto L3e
            r2 = r1 & 1
            if (r2 != 0) goto L27
            r2 = r3
            goto L28
        L27:
            r2 = r4
        L28:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r5 = "writable"
            r0.defineProperty(r5, r2, r4)
            goto L3e
        L32:
            if (r2 != 0) goto L3a
            external.sdk.pendo.io.mozilla.javascript.AccessorSlot$Setter r2 = r7.setter
            if (r2 != 0) goto L3a
            r2 = r3
            goto L3b
        L3a:
            r2 = r4
        L3b:
            r0.setCommonDescriptorProperties(r1, r2)
        L3e:
            java.lang.Object r2 = r7.name
            if (r2 != 0) goto L45
            java.lang.String r2 = "f"
            goto L49
        L45:
            java.lang.String r2 = r2.toString()
        L49:
            external.sdk.pendo.io.mozilla.javascript.AccessorSlot$Getter r5 = r7.getter
            if (r5 == 0) goto L5a
            external.sdk.pendo.io.mozilla.javascript.Function r5 = r5.asGetterFunction(r2, r9)
            if (r5 != 0) goto L55
            java.lang.Object r5 = external.sdk.pendo.io.mozilla.javascript.Undefined.instance
        L55:
            java.lang.String r6 = "get"
            r0.defineProperty(r6, r5, r4)
        L5a:
            external.sdk.pendo.io.mozilla.javascript.AccessorSlot$Setter r7 = r7.setter
            java.lang.String r5 = "set"
            if (r7 == 0) goto L67
            external.sdk.pendo.io.mozilla.javascript.Function r7 = r7.asSetterFunction(r2, r9)
            if (r7 != 0) goto L6b
            goto L69
        L67:
            if (r8 == 0) goto L6e
        L69:
            java.lang.Object r7 = external.sdk.pendo.io.mozilla.javascript.Undefined.instance
        L6b:
            r0.defineProperty(r5, r7, r4)
        L6e:
            if (r8 == 0) goto L8f
            r7 = r1 & 2
            if (r7 != 0) goto L76
            r7 = r3
            goto L77
        L76:
            r7 = r4
        L77:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "enumerable"
            r0.defineProperty(r8, r7, r4)
            r7 = r1 & 4
            if (r7 != 0) goto L85
            goto L86
        L85:
            r3 = r4
        L86:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            java.lang.String r8 = "configurable"
            r0.defineProperty(r8, r7, r4)
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: external.sdk.pendo.io.mozilla.javascript.AccessorSlot.getPropertyDescriptor(external.sdk.pendo.io.mozilla.javascript.Context, external.sdk.pendo.io.mozilla.javascript.Scriptable):external.sdk.pendo.io.mozilla.javascript.ScriptableObject");
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    Function getSetterFunction(String str, Scriptable scriptable) {
        Setter setter = this.setter;
        if (setter == null) {
            return null;
        }
        return setter.asSetterFunction(str, scriptable);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    public Object getValue(Scriptable scriptable) {
        Getter getter = this.getter;
        return getter != null ? getter.getValue(scriptable) : super.getValue(scriptable);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    boolean isSetterSlot() {
        return true;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    boolean isValueSlot() {
        return false;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.Slot
    public boolean setValue(Object obj, Scriptable scriptable, Scriptable scriptable2, boolean z) {
        Setter setter = this.setter;
        if (setter != null) {
            return setter.setValue(obj, scriptable, scriptable2);
        }
        if (this.getter == null) {
            return super.setValue(obj, scriptable, scriptable2, z);
        }
        throwNoSetterException(scriptable2, obj);
        return true;
    }
}
