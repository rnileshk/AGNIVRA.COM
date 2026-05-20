package com.agnivra.backend.common;

import java.time.Year;

public final class IdGeneratorUtil {

    private IdGeneratorUtil() {
    }

    public static String generateRequestId(long nextNumber) {
        return String.format("REQ-%d-%04d", Year.now().getValue(), nextNumber);
    }

    public static String generateEmployeeId(long nextNumber) {
        return String.format("AGN-EMP-%d-%04d", Year.now().getValue(), nextNumber);
    }

    public static String generateProjectId(long nextNumber) {
        return String.format("AGN-PRJ-%d-%04d", Year.now().getValue(), nextNumber);
    }

    public static String generateInvoiceId(long nextNumber) {
        return String.format("AGN-INV-%d-%04d", Year.now().getValue(), nextNumber);
    }

    public static String generatePaymentId(long nextNumber) {
        return String.format("AGN-PAY-%d-%04d", Year.now().getValue(), nextNumber);
    }
}