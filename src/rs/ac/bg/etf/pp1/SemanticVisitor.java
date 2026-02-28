package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Stack;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class SemanticVisitor extends VisitorAdaptor {
	
private boolean errorDetected = false;
	
	Logger log = Logger.getLogger(getClass());

	private Obj currentProgram;
	private Struct currentType;
	private int constant;
	private Struct constantType;
	private Struct boolType = Tab.find("bool").getType();
	private Obj mainMethod = null;
	private Obj currentMethod = null;
	private Struct currentMethodReturnType;
	private HashSet<Integer> currentEnumVals = null;
	private int currentEnumVal = 0;
	private Struct currentEnumStruct;
	private boolean returnExists = false;
	private int loopCounter = 0;
	private int switchCaseCounter = 0;
	private Stack<HashSet<Integer>> currentSwitchCaseValues = new Stack<>();
	private boolean showAccessMessages = false;
	private Obj currentDesignator;
	int nVars;
	
	@Override
	public void visit(ProgramName programName) {
		currentProgram = Tab.insert(Obj.Prog, programName.getI1(), Tab.noType);
		Tab.openScope();
	}
	
	@Override
	public void visit(Program program) {
		nVars = Tab.currentScope().getnVars();
		Tab.chainLocalSymbols(currentProgram);
		Tab.closeScope();
		currentProgram = null;
		
		if (mainMethod == null || mainMethod.getLevel() > 0)
			report_error("U programu ne postoji main metoda", program);
	}
	
	@Override
	public void visit(Type type) {
		Obj typeObj = Tab.find(type.getI1());
		
		if (typeObj == Tab.noObj) {
			report_error("Nepostojeci tip podatka - " + type.getI1(), type);
			type.struct = currentType = Tab.noType;
		}
		else if (typeObj.getKind() != Obj.Type) {
			report_error("Neadekvatan tip podatka - " + type.getI1(), type);
			type.struct = currentType = Tab.noType;
		}
		else
			type.struct = currentType = typeObj.getType();
	}
	
	@Override
	public void visit(ContantNumber constantNumber) {
		constant = constantNumber.getN1();
		constantType = Tab.intType;
	}
	
	@Override
	public void visit(ConstantCharacter constantCharacter) {
		constant = constantCharacter.getC1();
		constantType = Tab.charType;
	}
	
	@Override
	public void visit(ConstantBool constantBool) {
		constant = constantBool.getB1();
		constantType = boolType;
	}
	
	@Override
	public void visit(ConstDec constDec) {
		Obj constObj = Tab.find(constDec.getI1());
		
		if (constObj != Tab.noObj)
			report_error("Dvostruka deklaracija konstante - " + constDec.getI1(), constDec);
		else {
			if (assignableTo(constantType, currentType)) {
				constObj = Tab.insert(Obj.Con, constDec.getI1(), currentType);
				constObj.setAdr(constant);
			}
			else
				report_error("Neadekvatan tip pri dodeli vrednosti konstante - " + constDec.getI1(), constDec);
		}
	}
	
	@Override
	public void visit(VarDecDefault varDecDefault) {
		Obj varObj;
		if (currentMethod != null)
			varObj = Tab.currentScope().findSymbol(varDecDefault.getI1());
		else
			varObj = Tab.find(varDecDefault.getI1());
		
		
		if (varObj == Tab.noObj || varObj == null)
			Tab.insert(Obj.Var, varDecDefault.getI1(), currentType);
		else
			report_error("Dvostruka deklaracija promenljive - " + varDecDefault.getI1(), varDecDefault);
	}
	
	@Override
	public void visit(VarDecArray varDecArray) {
		Obj varObj;
		if (currentMethod != null)
			varObj = Tab.currentScope().findSymbol(varDecArray.getI1());
		else
			varObj = Tab.find(varDecArray.getI1());
		
		
		if (varObj == Tab.noObj || varObj == null)
			Tab.insert(Obj.Var, varDecArray.getI1(), new Struct(Struct.Array, currentType));
		else
			report_error("Dvostruka deklaracija niza - " + varDecArray.getI1(), varDecArray);
	}
	
	@Override
	public void visit(ReturnTypeNoVoid returnType) {
		currentMethodReturnType = currentType;
	}
	
	@Override
	public void visit(ReturnTypeVoid returnType) {
		currentMethodReturnType = Tab.noType;
	}
	
	@Override
	public void visit(MethodName methodName) {
		if (Tab.find(methodName.getI1()) != Tab.noObj) {
			report_error("Dvostruka definicija metode - " + methodName.getI1(), methodName);
			currentMethod = null;
		}
		else {
			methodName.obj = currentMethod = Tab.insert(Obj.Meth, methodName.getI1(), currentMethodReturnType);
			
			if (currentMethodReturnType == Tab.noType && methodName.getI1().equalsIgnoreCase("main"))
				mainMethod = currentMethod;
			
			Tab.openScope();
		}
	}
	
	@Override
	public void visit(MethodDecl methodDecl) {
		if (currentMethod != null) {
			Tab.chainLocalSymbols(currentMethod);
			Tab.closeScope();
			
			if (currentMethod.getType() != Tab.noType && !returnExists)
				report_error("Metoda " + currentMethod.getName() + " ne sadrzi return", methodDecl);
				
			currentMethod = null;
			returnExists = false;
		}
	}
	
	@Override
	public void visit(FormParDefault formPar) {
		Obj formParObj = null;
		
		if (currentMethod == null)
			report_error("Semanticka greska", formPar);
		else
			formParObj = Tab.currentScope().findSymbol(formPar.getI2());
		
		if (formParObj == null || formParObj == Tab.noObj) {
			formParObj = Tab.insert(Obj.Var, formPar.getI2(), currentType);
			formParObj.setFpPos(1);
			currentMethod.setLevel(currentMethod.getLevel() + 1);
		}
		else
			report_error("Dvostruka deklaracija formalnog parametra - " + formPar.getI2(), formPar);
	}
	
	@Override
	public void visit(FormParArray formPar) {
		Obj formParObj = null;
		
		if (currentMethod == null)
			report_error("Semanticka greska", formPar);
		else
			formParObj = Tab.currentScope().findSymbol(formPar.getI2());
		
		if (formParObj == null || formParObj == Tab.noObj) {
			formParObj = Tab.insert(Obj.Var, formPar.getI2(), new Struct(Struct.Array, currentType));
			formParObj.setFpPos(1);
			currentMethod.setLevel(currentMethod.getLevel() + 1);
		}
		else
			report_error("Dvostruka deklaracija formalnog parametra - " + formPar.getI2(), formPar);
	}
	
	@Override
	public void visit(EnumName enumName) {
		if (Tab.find(enumName.getI1()) != Tab.noObj)
			report_error("Dvostruka deklaracija enum-a - " + enumName.getI1(), enumName);
		else {
			currentEnumStruct = new Struct(Struct.Enum);
			Tab.insert(Obj.Type, enumName.getI1(), currentEnumStruct);
			currentEnumVals = new HashSet<>();
			Tab.openScope();
		}
	}
	
	@Override
	public void visit(EnumDecDefault enumDec) {
		if (Tab.find(enumDec.getI1()) != Tab.noObj)
			report_error("Dvostruka definicija enum polja - " + enumDec.getI1(), enumDec);
		else if (currentEnumVals.contains(currentEnumVal))
			report_error("Data vrednost vec postoji u okviru enum-a - " + enumDec.getI1(), enumDec);
		else {
			Obj enumValObj = Tab.insert(Obj.Con, enumDec.getI1(), currentEnumStruct);
			enumValObj.setAdr(currentEnumVal);
			currentEnumVals.add(currentEnumVal);
			currentEnumVal++;
		}
	}
	
	@Override
	public void visit(EnumDecAssign enumDecAssign) {
		int con = enumDecAssign.getN2();
		
		if (Tab.find(enumDecAssign.getI1()) != Tab.noObj)
			report_error("Dvostruka definicija enum polja - " + enumDecAssign.getI1(), enumDecAssign);
		else if (currentEnumVals.contains(con))
			report_error("Data vrednost vec postoji u okviru enum-a - " + enumDecAssign.getI1(), enumDecAssign);
		else {
			Obj enumValObj = Tab.insert(Obj.Con, enumDecAssign.getI1(), currentEnumStruct);
			enumValObj.setAdr(con);
			currentEnumVal = con + 1;
			currentEnumVals.add(con);
		}
	}
	
	@Override
	public void visit(EnumDecl enumDecl) {
		currentEnumVal = 0;
		currentEnumVals = null;
		Tab.chainLocalSymbols(currentEnumStruct);
		Tab.closeScope();
	}
	
	@Override
	public void visit(FactorNumber factor) {
		factor.struct = Tab.intType;
	}
	
	@Override
	public void visit(FactorCharacter factor) {
		factor.struct = Tab.charType;
	}
	
	@Override
	public void visit(FactorBool factor) {
		factor.struct = boolType;
	}
	
	@Override
	public void visit(FactorDesignator factor) {
		factor.struct = factor.getDesignator().obj.getType();
		
		if (showAccessMessages) {
			StringBuilder message = new StringBuilder();
			message.append("Pristup ");
			if (factor.getDesignator().obj.getType().getKind() == Obj.Con)
				message.append("simbolickoj konstanti ").append(factor.getDesignator().obj.getName());
			else if (factor.getDesignator().obj.getFpPos() == 1)
				message.append("lokalnoj promenljivi ").append(factor.getDesignator().obj.getName());
			else if (factor.getDesignator().obj.getFpPos() == 0)
				message.append("globalnoj promenljivi ").append(factor.getDesignator().obj.getName());
		}
	}
	
	@Override
	public void visit(FactorNew factor) {
		if (!factor.getExpr().struct.equals(Tab.intType)) {
			report_error("Velicina niza mora da bude ceo broj", factor);
			factor.struct = Tab.noType;
		}
		else
			factor.struct = new Struct(Struct.Array, currentType);
	}
	
	@Override
	public void visit(FactorExpr factor) {
		factor.struct = factor.getExpr().struct;
	}
	
	@Override
	public void visit(FactorMeth factor) {
		factor.struct = factor.getDesignator().obj.getType();
		
		if (factor.getDesignator().obj.getKind() != Obj.Meth)
			report_error("Poziv neadekvatne funkcije " + factor.getDesignator().obj.getName(), factor);
		else {
			List<Struct> parameters = new ArrayList<>();
			for (Obj param : factor.getDesignator().obj.getLocalSymbols()) {
				if ((param.getKind() == Obj.Var && param.getFpPos() == 1) 
						|| factor.getDesignator().obj.getName().equals("ord") 
						|| factor.getDesignator().obj.getName().equals("chr")
						|| factor.getDesignator().obj.getName().equals("len"))
					parameters.add(param.getType());
			}
			
			ParamVisitor paramVisitor = new ParamVisitor();
			factor.getActParsOpt().traverseBottomUp(paramVisitor);
			
			List<Struct> paramList = paramVisitor.finalParamList;
			
			if (parameters.size() != paramList.size())
				report_error("Neadekvatan broj argumenata u pozivu funkcije " + factor.getDesignator().obj.getName(), factor);
			else {
				for (int i = 0; i < paramList.size(); i++) {
					Struct param = parameters.get(i);
					Struct actParam = paramList.get(i);
					
					if (!assignableTo(actParam, param))
						report_error("Neadekvatan tip parametra", factor);
				}
			}
			
			if (showAccessMessages)
				report_info("Poziv funkcije " 
						+ factor.getDesignator().obj.getName() 
						+ " -" 
						+ " Kind: " + factor.getDesignator().obj.getKind()
						+ " Type: " + factor.getDesignator().obj.getType().getKind()
						+ " Adr: " + factor.getDesignator().obj.getAdr()
						+ " Level: " + factor.getDesignator().obj.getLevel()
						+ " fpPos: " + factor.getDesignator().obj.getFpPos()
						, factor.getDesignator());
		}
	}
	
	@Override
	public void visit(DesignatorDefault designator) {
		Obj varObj = Tab.find(designator.getI1());
		if (varObj == Tab.noObj) {
			report_error("Promenljiva " + designator.getI1() + " nije definisana", designator);
			designator.obj = Tab.noObj;
		}
		else if (varObj.getKind() != Obj.Var && varObj.getKind() != Obj.Con && varObj.getKind() != Obj.Meth) {
			report_error("Promenljiva " + designator.getI1() + " nije adekvatna", designator);
			designator.obj = Tab.noObj;
		}
		else {
			designator.obj = varObj;
			
			StringBuilder message = new StringBuilder();
			message.append("");
			if (designator.obj.getKind() == Obj.Con)
				message.append("Pristup simbolickoj konstanti ");
			else {
				Obj temp = Tab.currentScope().findSymbol(designator.obj.getName());
				
				if (temp != null) {
					if (temp.getFpPos() == 1)
						message.append("Pristup formalnom parametru ");
					else
						message.append("Pristup lokalnoj promenljivi " );
				}
				else if (Tab.find(designator.obj.getName()) != Tab.noObj && designator.obj.getKind() != Obj.Meth)
					message.append("Pristup globalnoj promenljivi ");
			}
			
			if (showAccessMessages && !message.toString().equals(""))
				report_info(message.toString()
						+ designator.obj.getName()
						+ " - Kind: " + designator.obj.getKind()
						+ " Adr: " + designator.obj.getAdr()
						+ " Level: " + designator.obj.getLevel()
						+ " Type: " + designator.obj.getType().getKind(), 
						designator);
		}
	}
	
	@Override
	public void visit(DesignatorOther designatorOther) {
		designatorOther.obj = designatorOther.getDesignatorMore().obj;
	}
	
	@Override
	public void visit(Name name) {
		Obj desObj = Tab.find(name.getI1());
		
		if (desObj == Tab.noObj) {
			report_error("Promenljiva " + name.getI1() + " nije definisana", name);
			currentDesignator = name.obj = Tab.noObj;
		}
		else
			currentDesignator = name.obj = desObj;
	}
	
	@Override
	public void visit(DesignatorArray designator) {
		Obj arrObj = currentDesignator;
		
		if (arrObj.getKind() != Obj.Var || arrObj.getType().getKind() != Struct.Array) {
			report_error("Promenljiva " + arrObj.getName() + " nije adekvatna", designator);
			designator.obj = Tab.noObj;
		}
		else if (designator.getExpr().struct != Tab.intType && designator.getExpr().struct.getKind() != Struct.Enum) {
            report_error("Indeksiranje vrednoscu koja nije int", designator);
            designator.obj = Tab.noObj;
        }
		else {
			designator.obj = new Obj(Obj.Elem, arrObj.getName(), arrObj.getType().getElemType());
			if (showAccessMessages)
				report_info("Pristup elementu niza " 
						+ designator.obj.getName() 
						+ " -" 
						+ " Kind: " + designator.obj.getKind()
						+ " Type: " + designator.obj.getType().getKind()
						+ " Adr: " + designator.obj.getAdr()
						+ " Level: " + designator.obj.getLevel()
						+ " fpPos: " + designator.obj.getFpPos()
						, designator);
		}
	}
	
	
	@Override
	public void visit(DesignatorEnum designator) {
		Obj enumObj = currentDesignator;
		
		if (enumObj == Tab.noObj) {
			report_error("Promenljiva " + designator.getI1() + " ne postoji", designator);
			designator.obj = Tab.noObj;
		}
		else if (enumObj.getType().getKind() != Struct.Enum) {
			report_error("Promenljiva " + designator.getI1() + " nije enum", designator);
			designator.obj = Tab.noObj;
		}
		else {
			String fieldName = designator.getI1();
			for (Obj field : enumObj.getType().getMembers()) {
				if (field.getName().equals(fieldName)) {
					designator.obj = field;
					return;
				}
			}
			
			report_error("Polje " + designator.getI1() + " ne postoji u enumu " + currentDesignator.getName(), designator);
			designator.obj = Tab.noObj;
		}
	}
	
	@Override
	public void visit(DesignatorLength designator) {
		Obj arrayObj = currentDesignator;
		
		if (arrayObj == Tab.noObj) {
			report_error("Promenljiva " + currentDesignator.getName() + " ne postoji", designator);
			designator.obj = Tab.noObj;
		}
		else if (arrayObj.getKind() != Obj.Var || arrayObj.getType().getKind() != Struct.Array) {
			report_error("Promenljiva " + currentDesignator.getName() + " nije tipa niz", designator);
			designator.obj = Tab.noObj;
		}
		else {
			designator.obj = new Obj(Obj.Con, currentDesignator.getName() + ".length", Tab.intType);
		}
	}
	
	@Override
	public void visit(FactorListFactor factor) {
		factor.struct = factor.getFactor().struct;
	}
	
	@Override
	public void visit(FactorListMul factor) {
	    Struct left = factor.getFactorList().struct;
	    Struct right = factor.getFactor().struct;

	    boolean leftIntLike  = left == Tab.intType || left.getKind() == Struct.Enum;
	    boolean rightIntLike = right == Tab.intType || right.getKind() == Struct.Enum;

	    if (!leftIntLike || !rightIntLike) {
	        report_error("Mnozenje vrednosti koje nisu int", factor);
	        factor.struct = Tab.noType;
	    }
	    else
	        factor.struct = Tab.intType;
	}

	
	@Override
	public void visit(Term term) {
		term.struct = term.getFactorList().struct;
	}
	
	@Override
	public void visit(TermListTerm term) {
		term.struct = term.getTerm().struct;
	}
	
	@Override
	public void visit(TermListAdd term) {
	    Struct left = term.getTermList().struct;
	    Struct right = term.getTerm().struct;

	    boolean leftIntLike  = left == Tab.intType || left.getKind() == Struct.Enum;
	    boolean rightIntLike = right == Tab.intType || right.getKind() == Struct.Enum;

	    if (!leftIntLike || !rightIntLike) {
	        report_error("Sabiranje vrednosti koje nisu int", term);
	        term.struct = Tab.noType;
	    }
	    else
	        term.struct = Tab.intType;
	}

	
	@Override
	public void visit(SimpleExprNonMinus expr) {
		expr.struct = expr.getTermList().struct;
	}
	
	@Override
	public void visit(TermListMinus termListMinus) {
		termListMinus.struct = termListMinus.getTerm().struct;
		
		if (termListMinus.getTerm().struct != Tab.intType)
			report_error("Operand mora biti tipa int", termListMinus);
	}
	
	@Override
	public void visit(ExprDefault expr) {
		expr.struct = expr.getSimpleExpr().struct;
	}
	
	@Override
	public void visit(ExprTermary expr) {
		Struct firstExpr = expr.getExpr().struct;
		Struct secondExpr = expr.getExpr1().struct;
		
		if (!firstExpr.equals(secondExpr)) {
			report_error("Izrazi moraju biti istog tipa u ternarnom operatoru", expr);
			expr.struct = Tab.noType;
		}
		else
			expr.struct = firstExpr;
	}
	
	@Override
	public void visit(DesignatorStatementAssign designatorStatement) {
		int kind = designatorStatement.getDesignator().obj.getKind();
		if (designatorStatement.getDesignator().obj == Tab.noObj) {
			report_error("Neadekvatna promenljiva", designatorStatement);
			return;
		}
		else if (kind != Obj.Var && kind != Obj.Elem) {
			report_error("Dodela vrednosti u neadekvatnu promenljivu " + designatorStatement.getDesignator().obj.getName(), designatorStatement);
			return;
		}
		
		if (!assignableTo(designatorStatement.getExpr().struct, designatorStatement.getDesignator().obj.getType())) {
			report_error("Rezultat izraza nije kompatibilan sa promenljivom " + designatorStatement.getDesignator().obj.getName(), designatorStatement);
		}
	}
	
	@Override
	public void visit(DesignatorStatementInc designatorStatement) {
		int kind = designatorStatement.getDesignator().obj.getKind();
		if (designatorStatement.getDesignator().obj == Tab.noObj)
			report_error("Neadekvatna promenljiva", designatorStatement);
		else if (kind != Obj.Var && kind != Obj.Elem)
			report_error("Inkrement neadekvatne promenljive - " + designatorStatement.getDesignator().obj.getName(), designatorStatement);
		else if (!designatorStatement.getDesignator().obj.getType().equals(Tab.intType))
			report_error("Promenljiva " + designatorStatement.getDesignator().obj.getName() + " mora biti tipa int da bi se mogla inkrementirati", designatorStatement);
	}
	
	@Override
	public void visit(DesignatorStatementDec designatorStatement) {
		int kind = designatorStatement.getDesignator().obj.getKind();
		if (designatorStatement.getDesignator().obj == Tab.noObj)
			report_error("Neadekvatna promenljiva", designatorStatement);
		else if (kind != Obj.Var && kind != Obj.Elem)
			report_error("Dekrement neadekvatne promenljive - " + designatorStatement.getDesignator().obj.getName(), designatorStatement);
		else if (!designatorStatement.getDesignator().obj.getType().equals(Tab.intType))
			report_error("Promenljiva " + designatorStatement.getDesignator().obj.getName() + " mora biti tipa int da bi se mogla dekrementirati", designatorStatement);
	}
	
	@Override
	public void visit(DesignatorStatementFun designatorStatement) {
		int kind = designatorStatement.getDesignator().obj.getKind();
		
		if (designatorStatement.getDesignator().obj == Tab.noObj)
			report_error("Neadekvatna promenljiva", designatorStatement);
		else if (kind != Obj.Meth)
			report_error("Poziv neadekvatne funkcije " + designatorStatement.getDesignator().obj.getName(), designatorStatement);
		else {
			List<Struct> parameters = new ArrayList<>();
			for (Obj param : designatorStatement.getDesignator().obj.getLocalSymbols()) {
				if (param.getKind() == Obj.Var && param.getFpPos() == 1
						|| designatorStatement.getDesignator().obj.getName().equals("ord") 
						|| designatorStatement.getDesignator().obj.getName().equals("chr")
						|| designatorStatement.getDesignator().obj.getName().equals("len"))
					parameters.add(param.getType());
			}
			
			ParamVisitor paramVisitor = new ParamVisitor();
			designatorStatement.getActParsOpt().traverseBottomUp(paramVisitor);
			
			List<Struct> paramList = paramVisitor.finalParamList;
			
			if (parameters.size() != paramList.size())
				report_error("Neadekvatan broj argumenata u pozivu funkcije " + designatorStatement.getDesignator().obj.getName(), designatorStatement);
			else {
				for (int i = 0; i < paramList.size(); i++) {
					Struct param = parameters.get(i);
					Struct actParam = paramList.get(i);
					
					if (!assignableTo(actParam, param))
						report_error("Neadekvatan tip parametra", designatorStatement);
				}
			}
			
			if (showAccessMessages)
				report_info("Poziv funkcije " 
						+ designatorStatement.getDesignator().obj.getName() 
						+ " -" 
						+ " Kind: " + designatorStatement.getDesignator().obj.getKind()
						+ " Type: " + designatorStatement.getDesignator().obj.getType().getKind()
						+ " Adr: " + designatorStatement.getDesignator().obj.getAdr()
						+ " Level: " + designatorStatement.getDesignator().obj.getLevel()
						+ " fpPos: " + designatorStatement.getDesignator().obj.getFpPos()
						, designatorStatement.getDesignator());
		}
	}
	
	@Override
	public void visit(CondFactRelop condFact) {
		Struct exprLeft = condFact.getSimpleExpr().struct;
		Struct exprRight = condFact.getSimpleExpr1().struct;
		
		if (!compatibleWith(exprLeft, exprRight)) {
			report_error("Izrazi nisu uporedivi", condFact);
			condFact.struct = Tab.noType;
		}
		else if ((exprLeft.isRefType() || exprRight.isRefType()) &&
				(!(condFact.getRelop() instanceof RelopEqual) && !(condFact.getRelop() instanceof RelopNotEqual))) {
			report_error("Kod poredjenja nizovskih promenljivih dozvoljeno je samo == i !=", condFact);
			condFact.struct = Tab.noType;
		}
		else
			condFact.struct = boolType;
	}
	
	@Override
	public void visit(ConditionWithTernaryTernary condition) {
		Struct exprFirst = condition.getExpr().struct;
		Struct exprSecond = condition.getExpr1().struct;
		
		if (!exprFirst.equals(exprSecond))
			report_error("Izrazi u ternarnom operatoru moraju biti istog tipa", condition);
	}
	
	@Override
	public void visit(StatementRead statement) {
		int kind = statement.getDesignator().obj.getKind();
		Struct type = statement.getDesignator().obj.getType();
		
		if (statement.getDesignator().obj == Tab.noObj)
			report_error("Neadekvatna promenljiva", statement);
		else if (kind != Obj.Var && kind != Obj.Elem)
			report_error("Citanje u neadekvatnu promenljivu " + statement.getDesignator().obj.getName(), statement);
		else if (!type.equals(Tab.intType) && !type.equals(Tab.charType) && !type.equals(boolType))
			report_error("Promenljiva " + statement.getDesignator().obj.getName() + " neadekvatnog tipa", statement);
	}
	
	@Override
	public void visit(StatementPrint statement) {
		Struct type = statement.getExpr().struct;
		if (!type.equals(Tab.intType) && !type.equals(Tab.charType) && !type.equals(boolType) && type.getKind() != Struct.Enum) {
			report_error("Izraz neadekvatnog tipa", statement);
		}
	}
	
	@Override
	public void visit(StatementReturn statement) {
		if (!currentMethodReturnType.equals(Tab.noType))
			report_error("Return mora da sadrzi izraz odgovarajuceg tipa podatka", statement);
		
		returnExists = true;
	}
	
	@Override
	public void visit(StatementReturnWithExpr statement) {
		if (currentMethodReturnType.equals(Tab.noType))
			report_error("Return ne sme da sadrzi izraz u void funkciji", statement);
		else if (!currentMethodReturnType.equals(statement.getExpr().struct))
			report_error("Return mora da sadrzi izraz odgovarajuceg tipa podatka", statement);
		
		returnExists = true;
	}
	
	@Override
	public void visit(ForNonTerminal forNonTerminal) {
		loopCounter++;
	}
	
	@Override
	public void visit(StatementFor statement) {
		loopCounter--;
	}
	
	@Override
	public void visit(StatementBreak statement) {
		if (loopCounter == 0 && switchCaseCounter == 0)
			report_error("Break se ne nalazi unutar tela for ili switch", statement);
	}
	
	@Override
	public void visit(StatementContinue statement) {
		if (loopCounter == 0)
			report_error("Continue se ne nalazi unutar tela for", statement);
	}
	
	@Override
	public void visit(SwitchNonTerminal switchNonTerminal) {
		currentSwitchCaseValues.push(new HashSet<>());
	}
	
	@Override
	public void visit(CaseNonTerminal caseNonTerminal) {
		switchCaseCounter++;
	}
	
	@Override
	public void visit(Case _case) {
		switchCaseCounter--;
		
		int value = _case.getNumberNonTerminal().getN1();
		if (currentSwitchCaseValues != null && currentSwitchCaseValues.peek().contains(value))
			report_error("Grana sa vrednoscu " + value + " vec postoji", _case);
		else {
			currentSwitchCaseValues.peek().add(value);
		}
	}
	
	@Override
	public void visit(StatementSwitch statement) {
		if (statement.getExpr().struct != Tab.intType)
			report_error("Izraz u switch naredbi nije tipa int", statement);
		
		currentSwitchCaseValues.pop();
	}
	
	@Override
	public void visit(CondFactSimple condFact) {
		if (!condFact.getSimpleExpr().struct.equals(boolType)) {
			report_error("Operand nije tipa bool", condFact);
			condFact.struct = Tab.noType;
		}
		else
			condFact.struct = boolType;
	}
	
	@Override
	public void visit(CondTermList condTermList) {
		if (condTermList.getCondTermMore() instanceof CondTermMoreEpsilon) {
			condTermList.struct = condTermList.getCondFact().struct;
		}
		else {
			CondTermMoreExists condTermMore = (CondTermMoreExists)condTermList.getCondTermMore();
			Struct condFactLeft = condTermList.getCondFact().struct;
			Struct condFactRight = condTermMore.getCondFact().struct;
			
			if (!compatibleWith(condFactLeft, condFactRight)) {
				report_error("AND operacija sa vrednostima koje nisu tipa bool", condTermList);
				condTermList.struct = Tab.noType;
			}
			else
				condTermList.struct = boolType;
		}
	}
	
	
	@Override
	public void visit(ConditionList conditionList) {
		if (conditionList.getConditionMore() instanceof ConditionMoreEpsilon) {
			conditionList.struct = conditionList.getCondTerm().struct;
		}
		else {
			ConditionMoreExists conditionMore = (ConditionMoreExists)conditionList.getConditionMore();
			Struct conditionLeft = conditionList.getCondTerm().struct;
			Struct conditionRight = conditionMore.getCondTerm().struct;
			
			if (!compatibleWith(conditionLeft, conditionRight)) {
				report_error("OR operacija sa vrednostima koje nisu tipa bool", conditionList);
				conditionList.struct = Tab.noType;
			}
			else
				conditionList.struct = boolType;
		}
	}
	
	private boolean assignableTo(Struct src, Struct dst) {
		return src.assignableTo(dst) || (src.getKind() == Struct.Enum && dst.getKind() == Tab.intType.getKind()); 
	}
	
	public boolean compatibleWith(Struct first, Struct second) {
		return first.compatibleWith(second) 
				||
				(first.getKind() == Struct.Enum && second.getKind() == Tab.intType.getKind())
				||
				(first.getKind() == Tab.intType.getKind() && second.getKind() == Struct.Enum);
	}
	
	public void report_error(String message, SyntaxNode info) {
		errorDetected = true;
		
		StringBuilder msg = new StringBuilder(message);
		
		int line = (info == null) ? 0 : info.getLine();
		if (line != 0)
			msg.append(" na liniji ").append(line);
		
		log.error(msg.toString());
	}
	
	public void report_info(String message, SyntaxNode info) {
		StringBuilder msg = new StringBuilder(message);
		
		int line = (info == null) ? 0 : info.getLine();
		if (line != 0)
			msg.append(" na liniji ").append(line);
		
		log.info(msg.toString());
	}
	
	public boolean error_detected( ) {
		return errorDetected;
	}
	
}
