package com.jwsamuels.Self_EvaluatingRule;

import java.util.List;
import java.util.Vector;

public abstract class AbstractRuleContainer {
	private List<Rule> rules = new Vector<Rule>();
	
	public void addRule(Rule newRule) {
		rules.add(newRule);
	}
	
	public List<Rule> getRules() {
		return rules;
	}
	
	public void deleteRule(int index) {
		rules.remove(index);
	}
	
	protected boolean validateSelf() {
		for(Rule rule : rules) {
			if(rule.Evaluate() == false) {
				return false;
			}
		}
		return true;
	}
	
}
