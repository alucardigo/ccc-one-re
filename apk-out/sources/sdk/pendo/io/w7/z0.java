package sdk.pendo.io.w7;

import sdk.pendo.io.events.ConditionData;

/* JADX INFO: loaded from: classes10.dex */
public final class z0 {
    public static boolean a(ConditionData conditionData) {
        ConditionData.Operator operator;
        return (conditionData == null || (operator = ConditionData.Operator.get(conditionData.getOperator())) == null || operator.equals(ConditionData.Operator.EXISTS) || operator.equals(ConditionData.Operator.NOT_EXISTS)) ? false : true;
    }
}
