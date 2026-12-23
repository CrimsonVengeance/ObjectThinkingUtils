package com.jwsamuels.DataItem;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReferenceDataItem implements DataItem {
	private String label;
	private String className;
	private Object referenceObject;
	private Method methodToBeCalled;
	private Object value;
	
	public ReferenceDataItem(String itemLabel, Object item, String methodName) throws IllegalArgumentException, NoSuchMethodException, SecurityException {
		if (item == null) {
			throw new IllegalArgumentException("A ReferenceDataItems object reference cannot be null.");
		}
		referenceObject = item;
		label = itemLabel;
		Class<?> classRef = referenceObject.getClass();
		try {
		methodToBeCalled = classRef.getDeclaredMethod(methodName);
		}catch(NoSuchMethodException | NullPointerException e){
			throw new NoSuchMethodException("Invalid Method Name for ReferenceDataItem.");
		}
		className = methodToBeCalled.getReturnType().toString();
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
		methodToBeCalled.setAccessible(true);
		try {
			value = methodToBeCalled.invoke(referenceObject);
		} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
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
