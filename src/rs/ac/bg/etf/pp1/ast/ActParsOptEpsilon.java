// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class ActParsOptEpsilon extends ActParsOpt {

    private ActParsNonterminal ActParsNonterminal;

    public ActParsOptEpsilon (ActParsNonterminal ActParsNonterminal) {
        this.ActParsNonterminal=ActParsNonterminal;
        if(ActParsNonterminal!=null) ActParsNonterminal.setParent(this);
    }

    public ActParsNonterminal getActParsNonterminal() {
        return ActParsNonterminal;
    }

    public void setActParsNonterminal(ActParsNonterminal ActParsNonterminal) {
        this.ActParsNonterminal=ActParsNonterminal;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ActParsNonterminal!=null) ActParsNonterminal.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ActParsNonterminal!=null) ActParsNonterminal.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ActParsNonterminal!=null) ActParsNonterminal.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ActParsOptEpsilon(\n");

        if(ActParsNonterminal!=null)
            buffer.append(ActParsNonterminal.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ActParsOptEpsilon]");
        return buffer.toString();
    }
}
