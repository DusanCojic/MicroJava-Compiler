// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class ConditionWithTernaryOptExists extends ConditionWithTernaryOpt {

    private ConditionWithTernary ConditionWithTernary;

    public ConditionWithTernaryOptExists (ConditionWithTernary ConditionWithTernary) {
        this.ConditionWithTernary=ConditionWithTernary;
        if(ConditionWithTernary!=null) ConditionWithTernary.setParent(this);
    }

    public ConditionWithTernary getConditionWithTernary() {
        return ConditionWithTernary;
    }

    public void setConditionWithTernary(ConditionWithTernary ConditionWithTernary) {
        this.ConditionWithTernary=ConditionWithTernary;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConditionWithTernary!=null) ConditionWithTernary.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConditionWithTernary!=null) ConditionWithTernary.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConditionWithTernary!=null) ConditionWithTernary.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConditionWithTernaryOptExists(\n");

        if(ConditionWithTernary!=null)
            buffer.append(ConditionWithTernary.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConditionWithTernaryOptExists]");
        return buffer.toString();
    }
}
