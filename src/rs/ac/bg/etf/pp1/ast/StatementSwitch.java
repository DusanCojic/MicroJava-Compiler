// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class StatementSwitch extends Statement {

    private SwitchNonTerminal SwitchNonTerminal;
    private Expr Expr;
    private Cases Cases;

    public StatementSwitch (SwitchNonTerminal SwitchNonTerminal, Expr Expr, Cases Cases) {
        this.SwitchNonTerminal=SwitchNonTerminal;
        if(SwitchNonTerminal!=null) SwitchNonTerminal.setParent(this);
        this.Expr=Expr;
        if(Expr!=null) Expr.setParent(this);
        this.Cases=Cases;
        if(Cases!=null) Cases.setParent(this);
    }

    public SwitchNonTerminal getSwitchNonTerminal() {
        return SwitchNonTerminal;
    }

    public void setSwitchNonTerminal(SwitchNonTerminal SwitchNonTerminal) {
        this.SwitchNonTerminal=SwitchNonTerminal;
    }

    public Expr getExpr() {
        return Expr;
    }

    public void setExpr(Expr Expr) {
        this.Expr=Expr;
    }

    public Cases getCases() {
        return Cases;
    }

    public void setCases(Cases Cases) {
        this.Cases=Cases;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(SwitchNonTerminal!=null) SwitchNonTerminal.accept(visitor);
        if(Expr!=null) Expr.accept(visitor);
        if(Cases!=null) Cases.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(SwitchNonTerminal!=null) SwitchNonTerminal.traverseTopDown(visitor);
        if(Expr!=null) Expr.traverseTopDown(visitor);
        if(Cases!=null) Cases.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(SwitchNonTerminal!=null) SwitchNonTerminal.traverseBottomUp(visitor);
        if(Expr!=null) Expr.traverseBottomUp(visitor);
        if(Cases!=null) Cases.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementSwitch(\n");

        if(SwitchNonTerminal!=null)
            buffer.append(SwitchNonTerminal.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expr!=null)
            buffer.append(Expr.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Cases!=null)
            buffer.append(Cases.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [StatementSwitch]");
        return buffer.toString();
    }
}
