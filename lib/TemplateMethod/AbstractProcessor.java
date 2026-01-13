public abstract class AbstractProcessor {

    // The "Template Method" - usually final so subclasses can't change the workflow
    //If the Template method should not be overridden by a subclass, it should be declared final.
    public final void TemplateMethod() {
        step1();
        step2(); // The variable part
        step3();
    }

    private void step1() {
        System.out.println("Standard Step 1");
    }

    // Abstract method to be implemented by subclasses
    protected abstract void step2();

    private void step3() {
        System.out.println("Standard Step 3");
    }
}
