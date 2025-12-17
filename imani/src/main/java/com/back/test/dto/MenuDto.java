package com.back.test.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.Data;

@Data
public class MenuDto {
    private Long id;
    private String name;

    @JsonInclude(value = Include.NON_NULL)
    private Long parentMenuId;
    
    @JsonInclude(value = Include.NON_EMPTY)
    private List<MenuDto>childMenus;
}
