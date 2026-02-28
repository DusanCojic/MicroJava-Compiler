// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class EnumDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private EnumName EnumName;
    private EnumDec EnumDec;
    private EnumDecls EnumDecls;

    public EnumDecl (EnumName EnumName, EnumDec EnumDec, EnumDecls EnumDecls) {
        this.EnumName=EnumName;
        if(EnumName!=null) EnumName.setParent(this);
        this.EnumDec=EnumDec;
        if(EnumDec!=null) EnumDec.setParent(this);
        this.EnumDecls=EnumDecls;
        if(EnumDecls!=null) EnumDecls.setParent(this);
    }

    public EnumName getEnumName() {
        return EnumName;
    }

    public void setEnumName(EnumName EnumName) {
        this.EnumName=EnumName;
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
        if(EnumName!=null) EnumName.accept(visitor);
        if(EnumDec!=null) EnumDec.accept(visitor);
        if(EnumDecls!=null) EnumDecls.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumName!=null) EnumName.traverseTopDown(visitor);
        if(EnumDec!=null) EnumDec.traverseTopDown(visitor);
        if(EnumDecls!=null) EnumDecls.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumName!=null) EnumName.traverseBottomUp(visitor);
        if(EnumDec!=null) EnumDec.traverseBottomUp(visitor);
        if(EnumDecls!=null) EnumDecls.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDecl(\n");

        if(EnumName!=null)
            buffer.append(EnumName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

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
        buffer.append(") [EnumDecl]");
        return buffer.toString();
    }
}
