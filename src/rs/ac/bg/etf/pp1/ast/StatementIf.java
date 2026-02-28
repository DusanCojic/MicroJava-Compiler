// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class StatementIf extends Statement {

    private ConditionWithTernary ConditionWithTernary;
    private Then Then;
    private Statement Statement;
    private ElseOpt ElseOpt;

    public StatementIf (ConditionWithTernary ConditionWithTernary, Then Then, Statement Statement, ElseOpt ElseOpt) {
        this.ConditionWithTernary=ConditionWithTernary;
        if(ConditionWithTernary!=null) ConditionWithTernary.setParent(this);
        this.Then=Then;
        if(Then!=null) Then.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
        this.ElseOpt=ElseOpt;
        if(ElseOpt!=null) ElseOpt.setParent(this);
    }

    public ConditionWithTernary getConditionWithTernary() {
        return ConditionWithTernary;
    }

    public void setConditionWithTernary(ConditionWithTernary ConditionWithTernary) {
        this.ConditionWithTernary=ConditionWithTernary;
    }

    public Then getThen() {
        return Then;
    }

    public void setThen(Then Then) {
        this.Then=Then;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public ElseOpt getElseOpt() {
        return ElseOpt;
    }

    public void setElseOpt(ElseOpt ElseOpt) {
        this.ElseOpt=ElseOpt;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConditionWithTernary!=null) ConditionWithTernary.accept(visitor);
        if(Then!=null) Then.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
        if(ElseOpt!=null) ElseOpt.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConditionWithTernary!=null) ConditionWithTernary.traverseTopDown(visitor);
        if(Then!=null) Then.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
        if(ElseOpt!=null) ElseOpt.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConditionWithTernary!=null) ConditionWithTernary.traverseBottomUp(visitor);
        if(Then!=null) Then.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        if(ElseOpt!=null) ElseOpt.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementIf(\n");

        if(ConditionWithTernary!=null)
            buffer.append(ConditionWithTernary.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Then!=null)
            buffer.append(Then.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ElseOpt!=null)
            buffer.append(ElseOpt.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [StatementIf]");
        return buffer.toString();
    }
}
