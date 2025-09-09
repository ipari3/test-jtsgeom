package com.example.jtsgeom.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bbox {
    private double left;
    private double top;
    private double width;
    private double height;
}
