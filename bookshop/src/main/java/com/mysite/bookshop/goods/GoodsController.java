package com.mysite.bookshop.goods;

import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.mysite.bookshop.member.SiteUser;
import com.mysite.bookshop.member.UserService;
import com.mysite.bookshop.review.ReviewForm;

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

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public String createGoods(@Valid GoodsForm goodsForm, BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return "goods/goods_form";
        }
        
        this.goodsService.create(goodsForm);
        return String.format("redirect:/goods/list");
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
    @GetMapping("modify/{id}")
    public String goodsModify(GoodsForm goodsForm, @PathVariable("id") Integer id, Principal principal){
        
        Goods goods = this.goodsService.getGoods(id);

        if (!goods.getAuthor().getMemberId().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }

        goodsForm.setGoods_sort(goods.getGoods_sort());
        goodsForm.setGoods_title(goods.getGoods_title());
        goodsForm.setGoods_writer(goods.getGoods_writer());
        goodsForm.setGoods_publisher(goods.getGoods_publisher());
        goodsForm.setGoods_price(goods.getGoods_price());
        goodsForm.setGoods_sales_price(goods.getGoods_sales_price());
        goodsForm.setGoods_point(goods.getGoods_point());
        goodsForm.setPublishedDate(goods.getPublishedDate());
        goodsForm.setGoods_total_page(goods.getGoods_total_page());
        goodsForm.setGoods_isbn(goods.getGoods_isbn());
        goodsForm.setGoods_delivery_price(goods.getGoods_delivery_price());
        goodsForm.setGoods_delivery_date(goods.getGoods_delivery_date());
        goodsForm.setGoods_status(goods.getGoods_status());
        goodsForm.setGoods_writer_intro(goods.getGoods_writer_intro());
        goodsForm.setGoods_publisher_comment(goods.getGoods_publisher_comment());
        goodsForm.setGoods_recommendation(goods.getGoods_recommendation());
        goodsForm.setGoods_contents_order(goods.getGoods_contents_order());
        goodsForm.setGoods_entered_date(goods.getGoods_entered_date());

        return "goods/goods_form";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("modify/{id}")
    public String goodsModify(@PathVariable("id") Integer id, 
                          @Valid GoodsForm goodsForm, BindingResult bindingResult, Principal principal){

        if(bindingResult.hasErrors()) {
            return "product_form";
        }
        Goods goods = this.goodsService.getGoods(id);
        if (!goods.getAuthor().getMemberId().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }

        this.goodsService.modify(goods, goodsForm);
        return String.format("redirect:goods/goods/detail/%s", id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/vote/{id}")
    public String voteProduct(Principal principal, @PathVariable("id") Integer id) {
        Goods goods = this.goodsService.getGoods(id);
        SiteUser siteUser = this.userService.getUser(principal.getName());
        this.goodsService.vote(goods, siteUser);
        return String.format("redirect:/goods/detail/%s", id);
    } 

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id, ReviewForm reviewForm) {
        Goods goods = this.goodsService.getGoods(id);
        model.addAttribute("goods", goods);
        return "goods/goods_detail";
    }
        
}
    

