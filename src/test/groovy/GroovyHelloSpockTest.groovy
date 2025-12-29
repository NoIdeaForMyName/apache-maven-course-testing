import spock.lang.Specification

class GroovyHelloSpockTest extends Specification {
    def "Hello"() {
        when:
        def foo = "123"

        then:
        true
    }
}
