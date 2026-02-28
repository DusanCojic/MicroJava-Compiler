package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import rs.etf.pp1.symboltable.concepts.Struct;
import rs.ac.bg.etf.pp1.ast.*;

public class ParamVisitor extends VisitorAdaptor {
	
	public List<Struct> finalParamList;
	public Stack<List<Struct>> paramLists = new Stack<>();
	
	@Override
	public void visit(ActParsNonterminal actPar) {
		paramLists.push(new ArrayList<>());
	}
	
	@Override
	public void visit(ActPar actPar) {
		paramLists.peek().add(actPar.getExpr().struct);
	}
	
	@Override
	public void visit(ActParsOptExists actPars) {
		finalParamList = paramLists.pop();
	}
	
	@Override
	public void visit(ActParsOptEpsilon actPars) {
		finalParamList = paramLists.pop();
	}
	
}
