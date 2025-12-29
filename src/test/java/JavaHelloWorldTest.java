import junit.framework.TestCase;

public class JavaHelloWorldTest extends TestCase {

    public void testGetHello() {
        JavaHelloWorld javaHelloWorld = new JavaHelloWorld();

        assert "Hello World".equals(javaHelloWorld.getHello());
    }
}