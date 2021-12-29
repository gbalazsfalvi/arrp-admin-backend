package com.arenim.project.translator.domain.common;

public class SortOrderDO {
    private String orderBy;
    private String direction;

    public SortOrderDO(String orderBy, String direction) {
        this.orderBy = orderBy;
        this.direction = direction;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public String getDirection() {
        return direction;
    }
}
