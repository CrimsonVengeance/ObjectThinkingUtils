package com.jwsamuels.Self_EvaluatingRule;

import java.util.List;
import java.util.Vector;

import com.jwsamuels.DataItem.Operators.AbstractTerm;

/**
 * Hello world!
 *
 */
public class Rule 
{
	List<AbstractTerm> termCollection;
	private boolean result = false;
	
	public Rule() {
		termCollection = new Vector<AbstractTerm>();
	}
	public Rule(AbstractTerm term) {
		termCollection = new Vector<AbstractTerm>();
		termCollection.add(term);
	}
	public Rule(List<AbstractTerm> termsList) {
		termCollection = termsList;
	}
	
	
    public boolean Evaluate() {
    	Instantiate();
    	Resolve();
    	return result;
    }
    
    public void Add(AbstractTerm term) {
    	termCollection.add(term);
    }
    
    public void Remove(int index) {
    	termCollection.remove(index);
    }
    
    private void Instantiate() {
    	for(AbstractTerm term : termCollection) {
    		term.Instantiate();
    	}
    }
    
    private void Resolve() {
    	int count = termCollection.size();
    	for(AbstractTerm term : termCollection) {
    		if(term.Resolve().equals(false)) {
    			result = false;
    			return;
    		}
    		count++;
    	}
    	if(termCollection.size() == 0) {
    		result = false;
    		return;
    	}
    	result = true;
    }
}
