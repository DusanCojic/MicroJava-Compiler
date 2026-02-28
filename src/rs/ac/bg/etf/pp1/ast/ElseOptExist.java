// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class ElseOptExist extends ElseOpt {

    private ElseNonTerminal ElseNonTerminal;
    private Statement Statement;

    public ElseOptExist (ElseNonTerminal ElseNonTerminal, Statement Statement) {
        this.ElseNonTerminal=ElseNonTerminal;
        if(ElseNonTerminal!=null) ElseNonTerminal.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ElseNonTerminal getElseNonTerminal() {
        return ElseNonTerminal;
    }

    public void setElseNonTerminal(ElseNonTerminal ElseNonTerminal) {
        this.ElseNonTerminal=ElseNonTerminal;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ElseNonTerminal!=null) ElseNonTerminal.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ElseNonTerminal!=null) ElseNonTerminal.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ElseNonTerminal!=null) ElseNonTerminal.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ElseOptExist(\n");

        if(ElseNonTerminal!=null)
            buffer.append(ElseNonTerminal.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ElseOptExist]");
        return buffer.toString();
    }
}
