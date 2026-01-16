package org.codeberg.computerhuis.portaal.cdm.enumeration;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TicketStatusType {
    OPEN("Open"),
    IN_PROGRESS("Wordt aan gewerkt"),
    READY("Klaar"),
    CUSTOMER_INFORMED("Klant geïnformeerd"),
    CLOSED("Gesloten");

    private final String label;

    public String getSeverity() {
        switch (this) {
            case OPEN -> {
                return "success";
            }
            case IN_PROGRESS -> {
                return "danger";
            }
            case READY -> {
                return "";
            }
            case CUSTOMER_INFORMED -> {
                return "warning";
            }
            case CLOSED -> {
                return "info";
            }
        }
        return null;
    }
}
