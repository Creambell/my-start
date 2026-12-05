package com.kh.example.chap01_poly.test.model.vo;

public class Child9 extends Parent{
	private int z;
	
	public Child9() {}
	public Child9(int x, int y, int z) {
		super(x, y);
		this.z = z;
	}
	public int getZ() {
		return z;
	}
	public void setZ(int z) {
		this.z = z;
	}

	public void printChild1() {
		System.out.println("나 첫 번째 자식이야");
	}
}
