// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class Case implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private CaseNonTerminal CaseNonTerminal;
    private NumberNonTerminal NumberNonTerminal;
    private CaseBegin CaseBegin;
    private StatementList StatementList;

    public Case (CaseNonTerminal CaseNonTerminal, NumberNonTerminal NumberNonTerminal, CaseBegin CaseBegin, StatementList StatementList) {
        this.CaseNonTerminal=CaseNonTerminal;
        if(CaseNonTerminal!=null) CaseNonTerminal.setParent(this);
        this.NumberNonTerminal=NumberNonTerminal;
        if(NumberNonTerminal!=null) NumberNonTerminal.setParent(this);
        this.CaseBegin=CaseBegin;
        if(CaseBegin!=null) CaseBegin.setParent(this);
        this.StatementList=StatementList;
        if(StatementList!=null) StatementList.setParent(this);
    }

    public CaseNonTerminal getCaseNonTerminal() {
        return CaseNonTerminal;
    }

    public void setCaseNonTerminal(CaseNonTerminal CaseNonTerminal) {
        this.CaseNonTerminal=CaseNonTerminal;
    }

    public NumberNonTerminal getNumberNonTerminal() {
        return NumberNonTerminal;
    }

    public void setNumberNonTerminal(NumberNonTerminal NumberNonTerminal) {
        this.NumberNonTerminal=NumberNonTerminal;
    }

    public CaseBegin getCaseBegin() {
        return CaseBegin;
    }

    public void setCaseBegin(CaseBegin CaseBegin) {
        this.CaseBegin=CaseBegin;
    }

    public StatementList getStatementList() {
        return StatementList;
    }

    public void setStatementList(StatementList StatementList) {
        this.StatementList=StatementList;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CaseNonTerminal!=null) CaseNonTerminal.accept(visitor);
        if(NumberNonTerminal!=null) NumberNonTerminal.accept(visitor);
        if(CaseBegin!=null) CaseBegin.accept(visitor);
        if(StatementList!=null) StatementList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseNonTerminal!=null) CaseNonTerminal.traverseTopDown(visitor);
        if(NumberNonTerminal!=null) NumberNonTerminal.traverseTopDown(visitor);
        if(CaseBegin!=null) CaseBegin.traverseTopDown(visitor);
        if(StatementList!=null) StatementList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseNonTerminal!=null) CaseNonTerminal.traverseBottomUp(visitor);
        if(NumberNonTerminal!=null) NumberNonTerminal.traverseBottomUp(visitor);
        if(CaseBegin!=null) CaseBegin.traverseBottomUp(visitor);
        if(StatementList!=null) StatementList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Case(\n");

        if(CaseNonTerminal!=null)
            buffer.append(CaseNonTerminal.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(NumberNonTerminal!=null)
            buffer.append(NumberNonTerminal.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CaseBegin!=null)
            buffer.append(CaseBegin.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementList!=null)
            buffer.append(StatementList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Case]");
        return buffer.toString();
    }
}
