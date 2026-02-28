// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class EnumDeclsList extends EnumDecls {

    private EnumDec EnumDec;
    private EnumDecls EnumDecls;

    public EnumDeclsList (EnumDec EnumDec, EnumDecls EnumDecls) {
        this.EnumDec=EnumDec;
        if(EnumDec!=null) EnumDec.setParent(this);
        this.EnumDecls=EnumDecls;
        if(EnumDecls!=null) EnumDecls.setParent(this);
    }

    public EnumDec getEnumDec() {
        return EnumDec;
    }

    public void setEnumDec(EnumDec EnumDec) {
        this.EnumDec=EnumDec;
    }

    public EnumDecls getEnumDecls() {
        return EnumDecls;
    }

    public void setEnumDecls(EnumDecls EnumDecls) {
        this.EnumDecls=EnumDecls;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(EnumDec!=null) EnumDec.accept(visitor);
        if(EnumDecls!=null) EnumDecls.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumDec!=null) EnumDec.traverseTopDown(visitor);
        if(EnumDecls!=null) EnumDecls.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumDec!=null) EnumDec.traverseBottomUp(visitor);
        if(EnumDecls!=null) EnumDecls.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDeclsList(\n");

        if(EnumDec!=null)
            buffer.append(EnumDec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumDecls!=null)
            buffer.append(EnumDecls.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumDeclsList]");
        return buffer.toString();
    }
}
