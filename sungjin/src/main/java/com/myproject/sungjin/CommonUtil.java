package com.myproject.sungjin;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;
import org.springframework.stereotype.Component;

// CommonUtil 클래스는 스프링 부트가 관리하는 빈으로 등록

@Component  
public class CommonUtil {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    // 날짜 · 시간 출력 (타임리프의 #temporals.format 대신)
    public String format(LocalDateTime dateTime) {
        return dateTime == null ? "" : dateTime.format(FMT);
    }

    // 마크다운 텍스트를 HTML로 변환
    public String markdown(String markdown) {
        Parser parser = Parser.builder().build();
        Node document = parser.parse(markdown);
        HtmlRenderer renderer = HtmlRenderer.builder().build();
        return renderer.render(document);
    }
}
