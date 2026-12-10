package com.shop.trace;

import com.shop.auth.AuditTrail;

/** TC-MRKG-204: touched by TEXTIQ-2381 commits; calls auth-lib AuditTrail through a field. */
public class TraceAuditClient {

    private final AuditTrail auditTrail = new AuditTrail();

    public int recordShipment(String shipmentId) {
        return auditTrail.recordEntry("shipment:" + shipmentId);
    }

    public int recordReturn(String shipmentId) {
        AuditTrail trail = new AuditTrail();
        return trail.recordEntry("return:" + shipmentId);
    }
}
