public class TerminalExpression implements IExpression {
    private String data;

    public TerminalExpression(String data) {
        this.data = data;
    }

    @Override
    public boolean interpret(String context) {
        // TODO: Implement terminal expression logic
        return context.contains(data);
    }
}
