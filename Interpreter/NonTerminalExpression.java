public class NonTerminalExpression implements IExpression {
    private IExpression left;
    private IExpression right;

    public NonTerminalExpression(IExpression left, IExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(String context) {
        // TODO: Implement composite expression logic (e.g., AND, OR operations)
        return left.interpret(context) && right.interpret(context);
    }
}
