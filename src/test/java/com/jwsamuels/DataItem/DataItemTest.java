package com.jwsamuels.DataItem;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.jwsamuels.Self_EvaluatingRule.TestPerson;
@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class DataItemTest{
	
	@ParameterizedTest(name= "For example, a primitive object with value {0}.")
	@ValueSource(ints= {1,2,3})
	@ValueSource(doubles = {1.0, 2.0, 3.0})
	void get_value_of_Primitive_Data_Item_Test(Object value) {
		DataItem primitiveItem = new PrimitiveDataItem("primItem", value);
		Assertions.assertEquals(value, primitiveItem.provideValue());
	}
	@Test
	void get_Primitive_Data_Item_Strings_Test() {
		DataItem primitiveItem = new PrimitiveDataItem("primItem", 1.0);
		Assertions.assertEquals("primItem", primitiveItem.provideLabel());
		Assertions.assertEquals("class java.lang.Double", primitiveItem.provideClass());
	}
	
	@ParameterizedTest(name="Comparing integer value of 1 with value {0}, which should fail.")
	@ValueSource(ints = {2,3,4})
	void compare_Wrong_Primitive_Value(Object value) {
		DataItem primitiveItem = new PrimitiveDataItem("primItem",value);
		Assertions.assertNotEquals(1, primitiveItem.provideValue());
	}
	
	@Test
	void get_Value_of_Reference_Object_Item_Test() throws NoSuchMethodException, SecurityException {
		TestPerson person = new TestPerson("Michael");
		DataItem refItem = new ReferenceDataItem("refItem", person, "getName");
		Assertions.assertEquals("Michael", refItem.provideValue());
	}
	
	@Test
	void makeInvalidPrimitiveDataItemTest() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> new PrimitiveDataItem(null, null));
	}
	
	@Test
	void makeInvalidReferenceDataItemTest() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> new ReferenceDataItem(null, null, null));
	}
	
	@Test
	void haveInvalidMethodCallTest() {
		TestPerson person = new TestPerson("Billy");
		Assertions.assertThrows(NoSuchMethodException.class, () -> new ReferenceDataItem(null, person, null));
	}
}
