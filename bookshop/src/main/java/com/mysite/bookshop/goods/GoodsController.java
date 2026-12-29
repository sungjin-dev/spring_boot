package com.mysite.bookshop.goods;

import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mysite.bookshop.member.SiteUser;
import com.mysite.bookshop.member.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/goods")
@RequiredArgsConstructor
@Controller
public class GoodsController {
    private final GoodsService goodsService;
    private final UserService userService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/create")
    public String goodsCreate(Goods goods) {
        return "goods/goods_form";
    }

    @GetMapping("list")
    public String goods_list(Model model,
        @RequestParam(value = "page", defaultValue = "0") int page,
        @RequestParam(value = "kw", defaultValue = "") String kw){
        
        Page<Goods> paging = this.goodsService.getList(page, kw);
        model.addAttribute("paging", paging);
        model.addAttribute("kw", kw);

        return  "goods/goods_list";

    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public String createGoods(@Valid GoodsForm goodsForm, BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return "goods/goods_form";
        }
        
        this.goodsService.create(goodsForm.getGoods_sort(), goodsForm.getGoods_title(), goodsForm.getGoods_writer(),
        goodsForm.getGoods_publisher(), goodsForm.getGoods_price(), goodsForm.getGoods_sales_price(), goodsForm.getGoods_point(),
        goodsForm.getPublishedDate(), goodsForm.getGoods_total_page(), goodsForm.getGoods_isbn(), goodsForm.getGoods_delivery_price(),
        goodsForm.getGoods_delivery_date(), goodsForm.getGoods_status(), goodsForm.getGoods_intro(), goodsForm.getGoods_writer_intro(),
        goodsForm.getGoods_publisher_comment(), goodsForm.getGoods_recommendation(), goodsForm.getGoods_contents_order(), goodsForm.getGoods_entered_date());
        return String.format("redirect:/goods/list");
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/vote/{id}")
    public String voteProduct(Principal principal, @PathVariable("id") Integer id) {
        Goods goods = this.goodsService.getGoods(id);
        SiteUser siteUser = this.userService.getUser(principal.getName());
        this.goodsService.vote(goods, siteUser);
        return String.format("redirect:/goods/detail/%s", id);
    } 

    
        
}
    

