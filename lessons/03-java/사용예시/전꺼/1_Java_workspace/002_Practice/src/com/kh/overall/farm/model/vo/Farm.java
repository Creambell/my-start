package com.kh.overall.farm.model.vo;

public class Farm {
    private String kind;
    private int price;
    private int num;

    // 기본 생성자
    public Farm() {
        // 농장 정보를 초기화하는 기본 생성자
    }

    // 매개변수를 받는 생성자
    public Farm(String kind, int price, int num) {
        // 농장 정보를 초기화하는 생성자
        this.kind = kind;
        this.price = price;
        this.num = num;
    }

    // Setter 메서드
    public void setKind(String kind) {
        this.kind = kind;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setNum(int num) {
        this.num = num;
    }

    // Getter 메서드
    public String getKind() {
        return kind;
    }

    public int getPrice() {
        return price;
    }

    public int getNum() {
        return num;
    }

    // 객체를 문자열로 표현하는 toString 메서드
    @Override
    public String toString() {
        return "Farm{" +
                "kind='" + kind + '\'' +
                ", price=" + price +
                ", num=" + num +
                '}';
    }
}
