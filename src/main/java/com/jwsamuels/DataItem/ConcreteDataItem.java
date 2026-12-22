package com.jwsamuels.DataItem;


import java.lang.reflect.Method;

public class ConcreteDataItem implements DataItem{

	private String label;
	private String className;
	private Object objectReference;
	private String getterMethodName;
	private Object value;
	private boolean referenceValueChanged;
	private boolean dirtyState;
	
	public ConcreteDataItem(String label2, String className2, Object objectReference2, String methodName, Object value2) {
		label = label2;
		className = className2;
		objectReference = objectReference2;
		getterMethodName = methodName;
		value = value2;
		referenceValueChanged = false;
		dirtyState = false;
	}
	
	private void Instantiate() {
		if(objectReference == null || getterMethodName == null) {
			return;
		}
		try {
			Class<?> classRef = objectReference.getClass();
			Method method = classRef.getDeclaredMethod(getterMethodName);
			className = method.getReturnType().toString();
			method.setAccessible(true);
			value = method.invoke(objectReference);
		} catch (Exception e) {
			PrintLog("DataItem Instantiation failed.");
			e.printStackTrace();
		}

	}
	
	public String provideLabel() {
		return label;
	}
	
	public Object provideValue() {
		if(value == null || referenceValueChanged == true) {
			Instantiate();
		}
		return value;
	}
	
	private void PrintLog(String message) {
		System.out.println(message);
	}

	@Override
	public String provideClass() {
		return className;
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
