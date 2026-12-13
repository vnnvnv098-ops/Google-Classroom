
package com.spring.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "roles")
public class RoleEntity {

    @Id
    @Column(name = "role_id", length = 36, nullable = false)
    private String roleId;

    @Column(name = "role_name", length = 30, nullable = false, unique = true)
    private String roleName;
}
