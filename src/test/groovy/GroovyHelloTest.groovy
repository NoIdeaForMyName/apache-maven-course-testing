import org.junit.Test

class GroovyHelloTest {

    @Test
    void hello() {
        GroovyHello groovyHello = new GroovyHello()

        assert "Hello World!" == groovyHello.hello()
    }
}
