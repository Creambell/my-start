package com.kr.run;

import com.kr.operator.A_LogicalNegation;
import com.kr.operator.B_InDecrease;
import com.kr.operator.C_Arithmetic;
import com.kr.operator.D_Comparison;
import com.kr.operator.E_Logical;
import com.kr.operator.F_Compound;
import com.kr.operator.G_Triple;

public class Run {
	public static void main(String[] args) {
		A_LogicalNegation aln = new A_LogicalNegation();
//		aln.method();
		
		B_InDecrease bid = new B_InDecrease();
//		bid.method1();
//		bid.method2();
//		bid.method3();
		
		
		C_Arithmetic ca = new C_Arithmetic();
//		ca.method();
		
		
		D_Comparison dc = new D_Comparison();
//		dc.method();
		
		E_Logical el = new E_Logical();
		el.method1();
		el.method2();
		
		
		F_Compound fc = new F_Compound();
		fc.method();
		
		G_Triple gt = new G_Triple();
		gt.method1();
		gt.method2();
		
	}
}
