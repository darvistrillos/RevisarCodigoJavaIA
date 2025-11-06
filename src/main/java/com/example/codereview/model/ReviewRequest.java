package com.example.codereview.model;

import java.io.Serializable;

import lombok.Data;

@Data
public class ReviewRequest implements Serializable {
    private String code;

}