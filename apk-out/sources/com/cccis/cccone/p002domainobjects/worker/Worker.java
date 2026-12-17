package com.cccis.cccone.p002domainobjects.worker;

import androidx.autofill.HintConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\bN\u0018\u00002\u00020\u0001BÑ\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010)\"\u0004\b3\u0010+R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010)\"\u0004\b5\u0010+R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010)\"\u0004\b9\u0010+R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010)\"\u0004\b;\u0010+R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010)\"\u0004\b=\u0010+R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010)\"\u0004\b?\u0010+R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010)\"\u0004\bA\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010)\"\u0004\bC\u0010+R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010)\"\u0004\bE\u0010+R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010J\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010)\"\u0004\bL\u0010+R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010J\u001a\u0004\bM\u0010G\"\u0004\bN\u0010IR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010)\"\u0004\bP\u0010+R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010)\"\u0004\bR\u0010+R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010J\u001a\u0004\bS\u0010G\"\u0004\bT\u0010IR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010)\"\u0004\bV\u0010+R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010J\u001a\u0004\bW\u0010G\"\u0004\bX\u0010IR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010)\"\u0004\bZ\u0010+R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010J\u001a\u0004\b[\u0010G\"\u0004\b\\\u0010IR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010)\"\u0004\b^\u0010+R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010)\"\u0004\b`\u0010+R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010)\"\u0004\bb\u0010+R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010)\"\u0004\bd\u0010+R\u001c\u0010 \u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010)\"\u0004\bf\u0010+R\u001c\u0010!\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010)\"\u0004\bh\u0010+R\u001e\u0010\"\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010J\u001a\u0004\bi\u0010G\"\u0004\bj\u0010IR\u001e\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u0010\n\u0002\u0010o\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001e\u0010%\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u0010\n\u0002\u0010o\u001a\u0004\bp\u0010l\"\u0004\bq\u0010n¨\u0006r"}, d2 = {"Lcom/cccis/cccone/domainobjects/worker/Worker;", "", "firstName", "", "middleInitial", "lastName", "displayName", "repairFacilityName", "jobTitle", "attachmentGuid", "birthDate", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_STREET_ADDRESS, "streetAddress2", "city", "stateCode", "zip", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "phoneType", "", "alternativePhoneNumber", "alternativePhoneType", "email", "emergencyContactName", "emergencyContactRelationship", "emergencyContactPrimaryPhone", "emergencyContactPrimaryPhoneType", "emergencyContactSecondaryPhone", "emergencyContactSecondaryPhoneType", "repairFacilityStreetAddress", "repairFacilityStreetAddress2", "repairFacilityCity", "repairFacilityStateCode", "repairFacilityZip", "repairFacilityPhoneNumber", "repairFacilityPhoneType", "repairFacilityLongitude", "", "repairFacilityLatitude", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;)V", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getMiddleInitial", "setMiddleInitial", "getLastName", "setLastName", "getDisplayName", "setDisplayName", "getRepairFacilityName", "setRepairFacilityName", "getJobTitle", "setJobTitle", "getAttachmentGuid", "setAttachmentGuid", "getBirthDate", "setBirthDate", "getStreetAddress", "setStreetAddress", "getStreetAddress2", "setStreetAddress2", "getCity", "setCity", "getStateCode", "setStateCode", "getZip", "setZip", "getPhoneNumber", "setPhoneNumber", "getPhoneType", "()Ljava/lang/Integer;", "setPhoneType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAlternativePhoneNumber", "setAlternativePhoneNumber", "getAlternativePhoneType", "setAlternativePhoneType", "getEmail", "setEmail", "getEmergencyContactName", "setEmergencyContactName", "getEmergencyContactRelationship", "setEmergencyContactRelationship", "getEmergencyContactPrimaryPhone", "setEmergencyContactPrimaryPhone", "getEmergencyContactPrimaryPhoneType", "setEmergencyContactPrimaryPhoneType", "getEmergencyContactSecondaryPhone", "setEmergencyContactSecondaryPhone", "getEmergencyContactSecondaryPhoneType", "setEmergencyContactSecondaryPhoneType", "getRepairFacilityStreetAddress", "setRepairFacilityStreetAddress", "getRepairFacilityStreetAddress2", "setRepairFacilityStreetAddress2", "getRepairFacilityCity", "setRepairFacilityCity", "getRepairFacilityStateCode", "setRepairFacilityStateCode", "getRepairFacilityZip", "setRepairFacilityZip", "getRepairFacilityPhoneNumber", "setRepairFacilityPhoneNumber", "getRepairFacilityPhoneType", "setRepairFacilityPhoneType", "getRepairFacilityLongitude", "()Ljava/lang/Float;", "setRepairFacilityLongitude", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getRepairFacilityLatitude", "setRepairFacilityLatitude", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Worker {
    private String alternativePhoneNumber;
    private Integer alternativePhoneType;
    private String attachmentGuid;
    private String birthDate;
    private String city;
    private String displayName;
    private String email;
    private String emergencyContactName;
    private String emergencyContactPrimaryPhone;
    private Integer emergencyContactPrimaryPhoneType;
    private Integer emergencyContactRelationship;
    private String emergencyContactSecondaryPhone;
    private Integer emergencyContactSecondaryPhoneType;
    private String firstName;
    private String jobTitle;
    private String lastName;
    private String middleInitial;
    private String phoneNumber;
    private Integer phoneType;
    private String repairFacilityCity;
    private Float repairFacilityLatitude;
    private Float repairFacilityLongitude;
    private String repairFacilityName;
    private String repairFacilityPhoneNumber;
    private Integer repairFacilityPhoneType;
    private String repairFacilityStateCode;
    private String repairFacilityStreetAddress;
    private String repairFacilityStreetAddress2;
    private String repairFacilityZip;
    private String stateCode;
    private String streetAddress;
    private String streetAddress2;
    private String zip;

    public Worker(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, Integer num2, String str16, String str17, Integer num3, String str18, Integer num4, String str19, Integer num5, String str20, String str21, String str22, String str23, String str24, String str25, Integer num6, Float f, Float f2) {
        this.firstName = str;
        this.middleInitial = str2;
        this.lastName = str3;
        this.displayName = str4;
        this.repairFacilityName = str5;
        this.jobTitle = str6;
        this.attachmentGuid = str7;
        this.birthDate = str8;
        this.streetAddress = str9;
        this.streetAddress2 = str10;
        this.city = str11;
        this.stateCode = str12;
        this.zip = str13;
        this.phoneNumber = str14;
        this.phoneType = num;
        this.alternativePhoneNumber = str15;
        this.alternativePhoneType = num2;
        this.email = str16;
        this.emergencyContactName = str17;
        this.emergencyContactRelationship = num3;
        this.emergencyContactPrimaryPhone = str18;
        this.emergencyContactPrimaryPhoneType = num4;
        this.emergencyContactSecondaryPhone = str19;
        this.emergencyContactSecondaryPhoneType = num5;
        this.repairFacilityStreetAddress = str20;
        this.repairFacilityStreetAddress2 = str21;
        this.repairFacilityCity = str22;
        this.repairFacilityStateCode = str23;
        this.repairFacilityZip = str24;
        this.repairFacilityPhoneNumber = str25;
        this.repairFacilityPhoneType = num6;
        this.repairFacilityLongitude = f;
        this.repairFacilityLatitude = f2;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(String str) {
        this.firstName = str;
    }

    public final String getMiddleInitial() {
        return this.middleInitial;
    }

    public final void setMiddleInitial(String str) {
        this.middleInitial = str;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final String getRepairFacilityName() {
        return this.repairFacilityName;
    }

    public final void setRepairFacilityName(String str) {
        this.repairFacilityName = str;
    }

    public final String getJobTitle() {
        return this.jobTitle;
    }

    public final void setJobTitle(String str) {
        this.jobTitle = str;
    }

    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    public final void setAttachmentGuid(String str) {
        this.attachmentGuid = str;
    }

    public final String getBirthDate() {
        return this.birthDate;
    }

    public final void setBirthDate(String str) {
        this.birthDate = str;
    }

    public final String getStreetAddress() {
        return this.streetAddress;
    }

    public final void setStreetAddress(String str) {
        this.streetAddress = str;
    }

    public final String getStreetAddress2() {
        return this.streetAddress2;
    }

    public final void setStreetAddress2(String str) {
        this.streetAddress2 = str;
    }

    public final String getCity() {
        return this.city;
    }

    public final void setCity(String str) {
        this.city = str;
    }

    public final String getStateCode() {
        return this.stateCode;
    }

    public final void setStateCode(String str) {
        this.stateCode = str;
    }

    public final String getZip() {
        return this.zip;
    }

    public final void setZip(String str) {
        this.zip = str;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final Integer getPhoneType() {
        return this.phoneType;
    }

    public final void setPhoneType(Integer num) {
        this.phoneType = num;
    }

    public final String getAlternativePhoneNumber() {
        return this.alternativePhoneNumber;
    }

    public final void setAlternativePhoneNumber(String str) {
        this.alternativePhoneNumber = str;
    }

    public final Integer getAlternativePhoneType() {
        return this.alternativePhoneType;
    }

    public final void setAlternativePhoneType(Integer num) {
        this.alternativePhoneType = num;
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final String getEmergencyContactName() {
        return this.emergencyContactName;
    }

    public final void setEmergencyContactName(String str) {
        this.emergencyContactName = str;
    }

    public final Integer getEmergencyContactRelationship() {
        return this.emergencyContactRelationship;
    }

    public final void setEmergencyContactRelationship(Integer num) {
        this.emergencyContactRelationship = num;
    }

    public final String getEmergencyContactPrimaryPhone() {
        return this.emergencyContactPrimaryPhone;
    }

    public final void setEmergencyContactPrimaryPhone(String str) {
        this.emergencyContactPrimaryPhone = str;
    }

    public final Integer getEmergencyContactPrimaryPhoneType() {
        return this.emergencyContactPrimaryPhoneType;
    }

    public final void setEmergencyContactPrimaryPhoneType(Integer num) {
        this.emergencyContactPrimaryPhoneType = num;
    }

    public final String getEmergencyContactSecondaryPhone() {
        return this.emergencyContactSecondaryPhone;
    }

    public final void setEmergencyContactSecondaryPhone(String str) {
        this.emergencyContactSecondaryPhone = str;
    }

    public final Integer getEmergencyContactSecondaryPhoneType() {
        return this.emergencyContactSecondaryPhoneType;
    }

    public final void setEmergencyContactSecondaryPhoneType(Integer num) {
        this.emergencyContactSecondaryPhoneType = num;
    }

    public final String getRepairFacilityStreetAddress() {
        return this.repairFacilityStreetAddress;
    }

    public final void setRepairFacilityStreetAddress(String str) {
        this.repairFacilityStreetAddress = str;
    }

    public final String getRepairFacilityStreetAddress2() {
        return this.repairFacilityStreetAddress2;
    }

    public final void setRepairFacilityStreetAddress2(String str) {
        this.repairFacilityStreetAddress2 = str;
    }

    public final String getRepairFacilityCity() {
        return this.repairFacilityCity;
    }

    public final void setRepairFacilityCity(String str) {
        this.repairFacilityCity = str;
    }

    public final String getRepairFacilityStateCode() {
        return this.repairFacilityStateCode;
    }

    public final void setRepairFacilityStateCode(String str) {
        this.repairFacilityStateCode = str;
    }

    public final String getRepairFacilityZip() {
        return this.repairFacilityZip;
    }

    public final void setRepairFacilityZip(String str) {
        this.repairFacilityZip = str;
    }

    public final String getRepairFacilityPhoneNumber() {
        return this.repairFacilityPhoneNumber;
    }

    public final void setRepairFacilityPhoneNumber(String str) {
        this.repairFacilityPhoneNumber = str;
    }

    public final Integer getRepairFacilityPhoneType() {
        return this.repairFacilityPhoneType;
    }

    public final void setRepairFacilityPhoneType(Integer num) {
        this.repairFacilityPhoneType = num;
    }

    public final Float getRepairFacilityLongitude() {
        return this.repairFacilityLongitude;
    }

    public final void setRepairFacilityLongitude(Float f) {
        this.repairFacilityLongitude = f;
    }

    public final Float getRepairFacilityLatitude() {
        return this.repairFacilityLatitude;
    }

    public final void setRepairFacilityLatitude(Float f) {
        this.repairFacilityLatitude = f;
    }
}
