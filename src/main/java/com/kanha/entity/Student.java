package com.kanha.entity;

import jakarta.persistence.*;
import lombok.*;
@Data
@Entity
@Table(name = "STUDENT_MGMT")
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id
    @SequenceGenerator(name = "gen1",sequenceName = "SID_SEQ",allocationSize =1)
    @GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
    private Long sid;

    @Column(length = 100,name = "SNAME")
    private String name;

    @Column(length = 100,name = "EMAIL")
    private String email;

    @Column(length = 100,name = "COURSE")
    private String course;

    @Column(name = "AGE")
    private Integer age;
}
