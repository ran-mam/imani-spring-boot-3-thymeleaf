package com.back.test.modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Theme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private String logo;

    private String title;

    private String backgroundImage;

    private String backgroundColor;

    private String textColor;

    private String buttonColor;

    private String textColorButton;

    private String backgroundImageHeader;

    private String textColorHeader;

    private String backgroundColorHome;

    private String backgroundImageHome;

    private String titleColorHome;

    private boolean active;
}
