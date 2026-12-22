package com.jwsamuels.DataItem;


import java.lang.reflect.Method;

public class DataItem {

	private String label;
	private String className;
	private Object objectReference;
	private String getterMethodName;
	private Object value;
	private boolean changedState;
	private boolean dirtyState;
	
	public DataItem(String label2, String className2, Object objectReference2, String methodName, Object value2) {
		label = label2;
		className = className2;
		objectReference = objectReference2;
		getterMethodName = methodName;
		value = value2;
		changedState = false;
		dirtyState = false;
	}
	
	public void Instantiate() {
		if(objectReference == null || getterMethodName == null) {
			return;
		}
		try {
			Class<?> classRef = objectReference.getClass();
			Method method = classRef.getDeclaredMethod(getterMethodName);
			method.setAccessible(true);
			value = method.invoke(objectReference);
		} catch (Exception e) {
			PrintLog("DataItem Instantiation failed.");
			e.printStackTrace();
		}
	}
	
	public String GetLabel() {
		return label;
	}
	
	public Object GetValue() {
		return value;
	}
	
	private void PrintLog(String message) {
		System.out.println(message);
	}
}
