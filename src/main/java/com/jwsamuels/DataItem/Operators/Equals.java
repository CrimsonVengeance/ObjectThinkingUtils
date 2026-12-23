package com.jwsamuels.DataItem.Operators;

import com.jwsamuels.DataItem.DataItem;

public class Equals implements AbstractTerm {
	private DataItem operand1;
	private DataItem operand2;
	private Object result;
	
	public Equals(DataItem operand1Reference, DataItem operand2Reference) {
		operand1 = operand1Reference;
		operand2 = operand2Reference;
	}
	
	//This is the Equals Operator, so the return object will be a boolean after comparing the values of the two DataItems.
	@Override
	public Object Resolve() {
		
		result = (operand1.provideValue() == operand2.provideValue());
		return result;
	}

}
