package com.msb.common.enums;

import lombok.Getter;

/**
 * @author Haoran Ke -- Ryan
 */
@Getter
public enum CMPP2DeliverEnums {


    DELIVERED("DELIVERED","Message is delivered to destination"),
    EXPIRED("EXPIRED","Message validity period has expired"),
    DELETED("DELETED","Message has been deleted."),
    UNDELIVERABLE("UNDELIVERABLE","Message is undeliverable"),
    ACCEPTED("ACCEPTED","Message is in accepted state"),
    UNKNOWN("UNKNOWN","Message is in invalid state"),
    REJECTED("REJECTED","Message is in a rejected state")
    ;


    private String stat;

    private String description;


    CMPP2DeliverEnums(String stat, String description) {
        this.stat = stat;
        this.description = description;
    }
}
