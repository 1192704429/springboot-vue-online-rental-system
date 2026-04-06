package com.house.api.entity;

import lombok.Data;

import java.util.List;

/**
 * @description: SelectVO
 * @author: azhou
 * @Create: 2023-03-28 20:42
 */
@Data
public class SelectVO {

    private Long value;

    private String label;

    private List<SelectVO> children;

}
