package com.mysite.bookshop.goods_detail;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoodsDetailForm {
    @NotEmpty(message = "파일명은 반드시 입력해주세요.")
    @Size(max=200)
    private String fileName;

    @NotEmpty(message = "등록자 ID는 반드시 입력해주세요.")
    @Size(max=200)
    private String reg_id;

    @NotEmpty(message = "등록자 ID는 반드시 입력해주세요.")
    @Size(max=200)
    private String fileType;
}
