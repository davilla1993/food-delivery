package com.follysitou.food_delivery.model;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Setter
@Getter
@ToString
public class BaseEntity {

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_at", insertable = true, updatable = false)
    private Date createdAt;

    @Column(name = "update_by")
    private String updateBy;

    @Column(name = "updated_at", insertable = false, updatable = true)
    private Date updatedAt;
}
