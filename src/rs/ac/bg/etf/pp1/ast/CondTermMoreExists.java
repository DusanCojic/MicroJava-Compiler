// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class CondTermMoreExists extends CondTermMore {

    private AndNonTerminal AndNonTerminal;
    private CondFact CondFact;
    private CondTermMore CondTermMore;

    public CondTermMoreExists (AndNonTerminal AndNonTerminal, CondFact CondFact, CondTermMore CondTermMore) {
        this.AndNonTerminal=AndNonTerminal;
        if(AndNonTerminal!=null) AndNonTerminal.setParent(this);
        this.CondFact=CondFact;
        if(CondFact!=null) CondFact.setParent(this);
        this.CondTermMore=CondTermMore;
        if(CondTermMore!=null) CondTermMore.setParent(this);
    }

    public AndNonTerminal getAndNonTerminal() {
        return AndNonTerminal;
    }

    public void setAndNonTerminal(AndNonTerminal AndNonTerminal) {
        this.AndNonTerminal=AndNonTerminal;
    }

    public CondFact getCondFact() {
        return CondFact;
    }

    public void setCondFact(CondFact CondFact) {
        this.CondFact=CondFact;
    }

    public CondTermMore getCondTermMore() {
        return CondTermMore;
    }

    public void setCondTermMore(CondTermMore CondTermMore) {
        this.CondTermMore=CondTermMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(AndNonTerminal!=null) AndNonTerminal.accept(visitor);
        if(CondFact!=null) CondFact.accept(visitor);
        if(CondTermMore!=null) CondTermMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(AndNonTerminal!=null) AndNonTerminal.traverseTopDown(visitor);
        if(CondFact!=null) CondFact.traverseTopDown(visitor);
        if(CondTermMore!=null) CondTermMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(AndNonTerminal!=null) AndNonTerminal.traverseBottomUp(visitor);
        if(CondFact!=null) CondFact.traverseBottomUp(visitor);
        if(CondTermMore!=null) CondTermMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CondTermMoreExists(\n");

        if(AndNonTerminal!=null)
            buffer.append(AndNonTerminal.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondFact!=null)
            buffer.append(CondFact.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondTermMore!=null)
            buffer.append(CondTermMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CondTermMoreExists]");
        return buffer.toString();
    }
}
