package com.jwsamuels.Self_EvaluatingRule;

import com.jwsamuels.DataItem.DataItem;
import com.jwsamuels.DataItem.DataItemBuilder;
import com.jwsamuels.DataItem.Operators.*;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Unit test for simple App.
 */
public class RuleTest 
    extends TestCase
{
    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    public RuleTest( String testName )
    {
        super( testName );
    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite()
    {
        return new TestSuite( RuleTest.class );
    }

    
    public void testEqualsTerm() {
    	DataItemBuilder builder = new DataItemBuilder();
    	builder.addPrimitiveObject(3);
    	DataItem item1 = builder.getDataItem();
    	builder.addPrimitiveObject(3);
    	DataItem item2 = builder.getDataItem();
    	Rule testRule = new Rule();
    	testRule.Add(new Equals(item1, item2));
    	assertTrue( testRule.Evaluate());
    }
    
    public void testEqualsTermWithVariableAndConstant() {
    	DataItemBuilder builder = new DataItemBuilder();
    	builder.addPrimitiveObject("Billy.");
    	DataItem item1 = builder.getDataItem();
    	builder.addReferenceObject(new TestPerson("Billy."), "getName");
    	DataItem item2 = builder.getDataItem();
    	Rule testRule = new Rule();
    	testRule.Add(new Equals(item1, item2));
    	assertTrue( testRule.Evaluate());
    }
}
