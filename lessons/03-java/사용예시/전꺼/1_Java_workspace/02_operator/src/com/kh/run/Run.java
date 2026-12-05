package com.kh.run;

import com.kh.operator.A_LogicalNegation;
import com.kh.operator.B_InDecrease;
import com.kh.operator.C_Arithmetic;
import com.kh.operator.D_Comparison;
import com.kh.operator.E_Logical;
import com.kh.operator.F_Compound;
import com.kh.operator.G_Triple;
import com.kh.practice.func.OperatorPractice;


public class Run {
	public static void main(String [] args) {
		A_LogicalNegation aln = new A_LogicalNegation();
		B_InDecrease bid = new B_InDecrease();
		C_Arithmetic ca = new C_Arithmetic();
		D_Comparison dc = new D_Comparison();
		E_Logical el = new E_Logical();
		F_Compound fc = new F_Compound();
		G_Triple gc = new G_Triple();
		OperatorPractice op = new OperatorPractice();
		
		
//		aln.method();
//		bid.method1();
//		bid.method2();
//		bid.method3();
//		ca.method();
//		dc.method();
//		el.method();
//	    el.method1();
//		fc.method();
//		gc.method();
//		gc.method1();
//		op.practice1();
//		op.practice2();
//		op.practice3();
//		op.practice4();
//		op.practice6();
		op.practice7();
	}

}
