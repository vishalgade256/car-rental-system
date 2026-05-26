package com.rental.common.entity;

import com.rental.common.config.JpaConfig;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedBy;

public class BaseEntity extends JpaConfig {

    @CreatedBy
    String createdBy;

    @CreationTimestamp
    String createdDttm;
}
