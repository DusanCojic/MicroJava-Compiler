// generated with ast extension for cup
// version 0.8
// 18/1/2026 22:13:8


package rs.ac.bg.etf.pp1.ast;

public class StatementFor extends Statement {

    private ForNonTerminal ForNonTerminal;
    private DesignatorStatementOpt DesignatorStatementOpt;
    private SemicolonCond SemicolonCond;
    private ConditionWithTernaryOpt ConditionWithTernaryOpt;
    private SemicolonStat SemicolonStat;
    private DesignatorStatementOpt DesignatorStatementOpt1;
    private ForAfterStatement ForAfterStatement;
    private ForStart ForStart;
    private Statement Statement;
    private ForEnd ForEnd;

    public StatementFor (ForNonTerminal ForNonTerminal, DesignatorStatementOpt DesignatorStatementOpt, SemicolonCond SemicolonCond, ConditionWithTernaryOpt ConditionWithTernaryOpt, SemicolonStat SemicolonStat, DesignatorStatementOpt DesignatorStatementOpt1, ForAfterStatement ForAfterStatement, ForStart ForStart, Statement Statement, ForEnd ForEnd) {
        this.ForNonTerminal=ForNonTerminal;
        if(ForNonTerminal!=null) ForNonTerminal.setParent(this);
        this.DesignatorStatementOpt=DesignatorStatementOpt;
        if(DesignatorStatementOpt!=null) DesignatorStatementOpt.setParent(this);
        this.SemicolonCond=SemicolonCond;
        if(SemicolonCond!=null) SemicolonCond.setParent(this);
        this.ConditionWithTernaryOpt=ConditionWithTernaryOpt;
        if(ConditionWithTernaryOpt!=null) ConditionWithTernaryOpt.setParent(this);
        this.SemicolonStat=SemicolonStat;
        if(SemicolonStat!=null) SemicolonStat.setParent(this);
        this.DesignatorStatementOpt1=DesignatorStatementOpt1;
        if(DesignatorStatementOpt1!=null) DesignatorStatementOpt1.setParent(this);
        this.ForAfterStatement=ForAfterStatement;
        if(ForAfterStatement!=null) ForAfterStatement.setParent(this);
        this.ForStart=ForStart;
        if(ForStart!=null) ForStart.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
        this.ForEnd=ForEnd;
        if(ForEnd!=null) ForEnd.setParent(this);
    }

    public ForNonTerminal getForNonTerminal() {
        return ForNonTerminal;
    }

    public void setForNonTerminal(ForNonTerminal ForNonTerminal) {
        this.ForNonTerminal=ForNonTerminal;
    }

    public DesignatorStatementOpt getDesignatorStatementOpt() {
        return DesignatorStatementOpt;
    }

    public void setDesignatorStatementOpt(DesignatorStatementOpt DesignatorStatementOpt) {
        this.DesignatorStatementOpt=DesignatorStatementOpt;
    }

    public SemicolonCond getSemicolonCond() {
        return SemicolonCond;
    }

    public void setSemicolonCond(SemicolonCond SemicolonCond) {
        this.SemicolonCond=SemicolonCond;
    }

    public ConditionWithTernaryOpt getConditionWithTernaryOpt() {
        return ConditionWithTernaryOpt;
    }

    public void setConditionWithTernaryOpt(ConditionWithTernaryOpt ConditionWithTernaryOpt) {
        this.ConditionWithTernaryOpt=ConditionWithTernaryOpt;
    }

    public SemicolonStat getSemicolonStat() {
        return SemicolonStat;
    }

    public void setSemicolonStat(SemicolonStat SemicolonStat) {
        this.SemicolonStat=SemicolonStat;
    }

    public DesignatorStatementOpt getDesignatorStatementOpt1() {
        return DesignatorStatementOpt1;
    }

    public void setDesignatorStatementOpt1(DesignatorStatementOpt DesignatorStatementOpt1) {
        this.DesignatorStatementOpt1=DesignatorStatementOpt1;
    }

    public ForAfterStatement getForAfterStatement() {
        return ForAfterStatement;
    }

    public void setForAfterStatement(ForAfterStatement ForAfterStatement) {
        this.ForAfterStatement=ForAfterStatement;
    }

    public ForStart getForStart() {
        return ForStart;
    }

    public void setForStart(ForStart ForStart) {
        this.ForStart=ForStart;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public ForEnd getForEnd() {
        return ForEnd;
    }

    public void setForEnd(ForEnd ForEnd) {
        this.ForEnd=ForEnd;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ForNonTerminal!=null) ForNonTerminal.accept(visitor);
        if(DesignatorStatementOpt!=null) DesignatorStatementOpt.accept(visitor);
        if(SemicolonCond!=null) SemicolonCond.accept(visitor);
        if(ConditionWithTernaryOpt!=null) ConditionWithTernaryOpt.accept(visitor);
        if(SemicolonStat!=null) SemicolonStat.accept(visitor);
        if(DesignatorStatementOpt1!=null) DesignatorStatementOpt1.accept(visitor);
        if(ForAfterStatement!=null) ForAfterStatement.accept(visitor);
        if(ForStart!=null) ForStart.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
        if(ForEnd!=null) ForEnd.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForNonTerminal!=null) ForNonTerminal.traverseTopDown(visitor);
        if(DesignatorStatementOpt!=null) DesignatorStatementOpt.traverseTopDown(visitor);
        if(SemicolonCond!=null) SemicolonCond.traverseTopDown(visitor);
        if(ConditionWithTernaryOpt!=null) ConditionWithTernaryOpt.traverseTopDown(visitor);
        if(SemicolonStat!=null) SemicolonStat.traverseTopDown(visitor);
        if(DesignatorStatementOpt1!=null) DesignatorStatementOpt1.traverseTopDown(visitor);
        if(ForAfterStatement!=null) ForAfterStatement.traverseTopDown(visitor);
        if(ForStart!=null) ForStart.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
        if(ForEnd!=null) ForEnd.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForNonTerminal!=null) ForNonTerminal.traverseBottomUp(visitor);
        if(DesignatorStatementOpt!=null) DesignatorStatementOpt.traverseBottomUp(visitor);
        if(SemicolonCond!=null) SemicolonCond.traverseBottomUp(visitor);
        if(ConditionWithTernaryOpt!=null) ConditionWithTernaryOpt.traverseBottomUp(visitor);
        if(SemicolonStat!=null) SemicolonStat.traverseBottomUp(visitor);
        if(DesignatorStatementOpt1!=null) DesignatorStatementOpt1.traverseBottomUp(visitor);
        if(ForAfterStatement!=null) ForAfterStatement.traverseBottomUp(visitor);
        if(ForStart!=null) ForStart.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        if(ForEnd!=null) ForEnd.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("StatementFor(\n");

        if(ForNonTerminal!=null)
            buffer.append(ForNonTerminal.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorStatementOpt!=null)
            buffer.append(DesignatorStatementOpt.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(SemicolonCond!=null)
            buffer.append(SemicolonCond.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConditionWithTernaryOpt!=null)
            buffer.append(ConditionWithTernaryOpt.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(SemicolonStat!=null)
            buffer.append(SemicolonStat.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorStatementOpt1!=null)
            buffer.append(DesignatorStatementOpt1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForAfterStatement!=null)
            buffer.append(ForAfterStatement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForStart!=null)
            buffer.append(ForStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ForEnd!=null)
            buffer.append(ForEnd.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [StatementFor]");
        return buffer.toString();
    }
}
