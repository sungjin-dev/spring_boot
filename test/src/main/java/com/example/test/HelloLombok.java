package com.example.test;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor  // 필수 매개변수 생성자
@Getter
@Setter
public class HelloLombok {
    private final String hello;
    private final int lombok;

    // public String getHello() {
    //     return hello;
    // }
    // public void setHello(String hello) {
    //     this.hello = hello;
    // }

    // public int getLombok() {
    //     return lombok;
    // }

    // public void setLombok(int lombok) {
    //     this.lombok = lombok;
    // }

    public static void main(String[] args) {  /* init */
        HelloLombok helloLombok = new HelloLombok("헬로키티", 5);
        // helloLombok.setHello("헬로");
        // helloLombok.setLombok(5);

        System.out.println(helloLombok.getHello());
        System.out.println(helloLombok.getLombok());
    }
}
