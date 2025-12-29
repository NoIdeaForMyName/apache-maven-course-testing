class GroovyHello {

    String hello() {
        return "Hello World!"
    }

    static void main(String[] args) {
        JavaHelloWorld javaHelloWorld = new JavaHelloWorld()

        println javaHelloWorld.hello
    }
}
