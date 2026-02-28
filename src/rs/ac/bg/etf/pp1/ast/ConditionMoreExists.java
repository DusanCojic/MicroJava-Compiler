// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class ConditionMoreExists extends ConditionMore {

    private OrNonTerminal OrNonTerminal;
    private CondTerm CondTerm;
    private ConditionMore ConditionMore;

    public ConditionMoreExists (OrNonTerminal OrNonTerminal, CondTerm CondTerm, ConditionMore ConditionMore) {
        this.OrNonTerminal=OrNonTerminal;
        if(OrNonTerminal!=null) OrNonTerminal.setParent(this);
        this.CondTerm=CondTerm;
        if(CondTerm!=null) CondTerm.setParent(this);
        this.ConditionMore=ConditionMore;
        if(ConditionMore!=null) ConditionMore.setParent(this);
    }

    public OrNonTerminal getOrNonTerminal() {
        return OrNonTerminal;
    }

    public void setOrNonTerminal(OrNonTerminal OrNonTerminal) {
        this.OrNonTerminal=OrNonTerminal;
    }

    public CondTerm getCondTerm() {
        return CondTerm;
    }

    public void setCondTerm(CondTerm CondTerm) {
        this.CondTerm=CondTerm;
    }

    public ConditionMore getConditionMore() {
        return ConditionMore;
    }

    public void setConditionMore(ConditionMore ConditionMore) {
        this.ConditionMore=ConditionMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(OrNonTerminal!=null) OrNonTerminal.accept(visitor);
        if(CondTerm!=null) CondTerm.accept(visitor);
        if(ConditionMore!=null) ConditionMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(OrNonTerminal!=null) OrNonTerminal.traverseTopDown(visitor);
        if(CondTerm!=null) CondTerm.traverseTopDown(visitor);
        if(ConditionMore!=null) ConditionMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(OrNonTerminal!=null) OrNonTerminal.traverseBottomUp(visitor);
        if(CondTerm!=null) CondTerm.traverseBottomUp(visitor);
        if(ConditionMore!=null) ConditionMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConditionMoreExists(\n");

        if(OrNonTerminal!=null)
            buffer.append(OrNonTerminal.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondTerm!=null)
            buffer.append(CondTerm.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConditionMore!=null)
            buffer.append(ConditionMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConditionMoreExists]");
        return buffer.toString();
    }
}
