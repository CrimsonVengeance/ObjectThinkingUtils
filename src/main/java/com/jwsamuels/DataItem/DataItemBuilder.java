package com.jwsamuels.DataItem;

public class DataItemBuilder {
	//DataItem variables
	private String label;
	private String className;
	private Object objectReference;
	private String getterMethodName;
	private Object value;
	
	public DataItem getDataItem() {
		DataItem item = new DataItem(label, className, objectReference, getterMethodName, value);
		Clear();
		return item;
	}
	
	public DataItemBuilder AddLabel(String newLabel) {
		label = newLabel;
		return this;
	}
	
	public DataItemBuilder addPrimitiveObject(Object primitiveObject) {
		value = primitiveObject;
		className = primitiveObject.getClass().toString();
		return this;
	}
	
	public DataItemBuilder addReferenceObject(Object getterObject, String methodName) {
		objectReference = getterObject;
		getterMethodName = methodName;
		className = getterObject.getClass().toString();
		return this;
	}
	
	private void Clear() {
		label = null;
		className = null;
		objectReference = null;
		getterMethodName = null;
		value = null;
	}
}
