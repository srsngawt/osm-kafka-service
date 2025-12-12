package com.springboot.osm.Constants;

public final class CommonConstants {

    private CommonConstants(){ }


    public static final String USER = "USER";
    public static final String ORDER = "ORDER";
    public static final String PRODUCT = "PRODUCT";

    public static final String ORDER_STATUS_CREATED = "CREATED";
    public static final String ORDER_STATUS_CONFIRMED = "CONFIRMED";
    public static final String ORDER_STATUS_CANCELLED= "CANCELLED";

    public static final String NOT_FOUND = "Not Found";
    public static final String INSUFFICIENT_STOCK = "Insufficient Stock";

    public static final String ORDER_EVENT_TOPIC_NAME = "order-events";
    public static final String USER_EVENT_TOPIC_NAME = "user-events";
    public static final String ORDER_EVENT_GROUP = "orders-group";
    public static final String USER_EVENT_GROUP = "users-group";

    public static final String EVENT_CREATED = "CREATED";
    public static final String EVENT_UPDATED = "UPDATED";
    public static final String EVENT_CANCELLED = "CANCELLED";





}
