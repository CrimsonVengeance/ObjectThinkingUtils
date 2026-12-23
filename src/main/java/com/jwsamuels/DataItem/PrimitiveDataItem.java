package com.jwsamuels.DataItem;

public class PrimitiveDataItem implements DataItem{
	private String label;
	private String className;
	private Object value;
	
	public PrimitiveDataItem(String itemLabel, Object item) throws IllegalArgumentException{
		label = itemLabel;
		if(item == null) {
			throw new IllegalArgumentException("DataItem's value cannot be null.");
		}
		className = item.getClass().toString();
		value = item;
	}
	
	@Override
	public String provideLabel() {
		return label.toString();
	}

	@Override
	public String provideClass() {
		return className.toString();
	}

	@Override
	public Object provideValue() {
		return value;
	}

	@Override
	public Object provideComposition() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void validateSelf() {
		// TODO Auto-generated method stub
		
	}

}
