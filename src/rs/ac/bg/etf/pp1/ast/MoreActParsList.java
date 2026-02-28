// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class MoreActParsList extends MoreActPars {

    private ActPar ActPar;
    private MoreActPars MoreActPars;

    public MoreActParsList (ActPar ActPar, MoreActPars MoreActPars) {
        this.ActPar=ActPar;
        if(ActPar!=null) ActPar.setParent(this);
        this.MoreActPars=MoreActPars;
        if(MoreActPars!=null) MoreActPars.setParent(this);
    }

    public ActPar getActPar() {
        return ActPar;
    }

    public void setActPar(ActPar ActPar) {
        this.ActPar=ActPar;
    }

    public MoreActPars getMoreActPars() {
        return MoreActPars;
    }

    public void setMoreActPars(MoreActPars MoreActPars) {
        this.MoreActPars=MoreActPars;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ActPar!=null) ActPar.accept(visitor);
        if(MoreActPars!=null) MoreActPars.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ActPar!=null) ActPar.traverseTopDown(visitor);
        if(MoreActPars!=null) MoreActPars.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ActPar!=null) ActPar.traverseBottomUp(visitor);
        if(MoreActPars!=null) MoreActPars.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MoreActParsList(\n");

        if(ActPar!=null)
            buffer.append(ActPar.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(MoreActPars!=null)
            buffer.append(MoreActPars.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MoreActParsList]");
        return buffer.toString();
    }
}
