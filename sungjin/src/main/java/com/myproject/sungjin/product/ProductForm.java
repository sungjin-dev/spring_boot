package com.myproject.sungjin.product;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductForm {
    @NotEmpty(message = "상품명은 반드시 입력해주세요.")
    @Size(max=200)
    private String productName;

    @NotNull(message = "가격은 반드시 입력해주세요.")
    private Integer price;

    @NotEmpty(message = "설명은 반드시 입력해주세요.")
    @Size(max=200)
    private String description;
}
