package com.jwsamuels.DataItem;

public interface DataItem {
	public String provideLabel();
	public String provideClass();
	public Object provideValue();
	public Object provideComposition();
	public void validateSelf();
	
}
