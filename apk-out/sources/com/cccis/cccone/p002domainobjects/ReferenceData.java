package com.cccis.cccone.p002domainobjects;

import com.cccis.cccone.p002domainobjects.diagnostics.liveScan.DiagnosticScanProvider;
import com.cccis.cccone.p002domainobjects.referenceData.VendorReferenceData;
import com.cccis.cccone.p002domainobjects.repairMethods.RepairMethodsMakeData;
import com.cccis.cccone.p002domainobjects.repairer.RFAppPartAccount;
import com.cccis.cccone.p002domainobjects.requiredField.InputFieldCategory;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class ReferenceData implements Serializable {
    private static final long serialVersionUID = 1935739738639739128L;
    public ReferenceDataEntry<ClientFeature> clientFeatures;
    public ReferenceDataEntry<ClientUrl> clientUrls;

    @Deprecated
    public transient ReferenceDataEntry<DiagnosticScanProvider> diagnosticScanProviders;
    public ReferenceDataEntry<InputFieldCategory> inputFieldCategories;
    public ReferenceDataEntry<RepairMethodsMakeData> makeData;
    public ReferenceDataEntry<NoteType> noteTypes;
    public ReferenceDataEntry<RFAppPartAccount> partAccounts;
    public ReferenceDataEntry<RepairFacilityReferenceData> repairFacilities;
    public ReferenceDataEntry<VendorReferenceData> vendors;
    public ReferenceDataEntry<WorkerHeader> workerHeaders;
    public ReferenceDataEntry<WorkerTaskType> workerTaskTypes;
}
